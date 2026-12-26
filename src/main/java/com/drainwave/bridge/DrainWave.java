package com.drainwave.bridge;

import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.common.NeoForge;

import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.tags.FluidTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.*;

import com.mojang.logging.LogUtils;

/**
 * Diamond drain wave, a port of the working Blockly procedure:
 *
 *   every ring: each actor cell looks at its four same-layer neighbours; a neighbour
 *   that is water (with no water above it) is replaced by the ACTOR block, which
 *   reserves it; then the cell itself turns into the DRAIN block, which this class
 *   clears to air CLEAR_DELAY ticks later (with drops suppressed).
 *
 * Before a wave starts, the layer is measured. If it is bigger than the cap, or
 * touches unloaded chunks, nothing is touched: a half-drained layer would just
 * flow back in (vanilla water regenerates from any open edge).
 *
 * Pressure is the water depth above the inlet (hydrostatic head), capped at 15.
 * It keeps no state, so it can never "run out": refill the water and it comes back.
 * While a wave runs, the layer being removed is blended in as a fraction so the
 * value falls smoothly. The ring delay stretches as the head falls, like a
 * capacitor discharging. Server thread only.
 */
public final class DrainWave {
	// ---- tune these ----
	private static final double P_MAX = 15.0;
	private static final int MAX_DELAY = 200; // slowest ring delay
	private static final int CLEAR_DELAY = 5; // ticks a drain block stays before it turns to air
	private static final int FLAGS = Block.UPDATE_ALL | Block.UPDATE_SUPPRESS_DROPS;
	private static final List<Wave> WAVES = new ArrayList<>();
	private static final List<Pending> PENDING = new ArrayList<>();
	private static final Map<String, Double> FULL_HEAD = new HashMap<>(); // deepest head seen per column (delay reference only)
	private static boolean registered = false;
	private static boolean processing = false; // true while onLevelTick runs

	private DrainWave() {
	}

	/** A drain block waiting to be cleared to air. */
	private record Pending(ServerLevel level, BlockPos pos, long at, Block drain) {
	}

	private static class Wave {
		final ServerLevel level;
		final String key;
		final BlockPos inlet;
		final Block actor;
		final Block drain;
		final int cap;
		final double cellsPerLayer;
		final int vortexStep;
		final int baseDelay;
		final double fullHead;
		ArrayDeque<BlockPos> frontier = new ArrayDeque<>();
		BlockPos core;
		int removed = 0;
		int ring = 0; // rings spread so far
		int nextDown; // ring at which the next lower layer starts
		long nextRing;

		Wave(ServerLevel level, String key, BlockPos inlet, Block actor, Block drain, BlockPos seed, int cap, double cellsPerLayer, int vortexStep, int baseDelay, double fullHead) {
			this.level = level;
			this.key = key;
			this.inlet = inlet;
			this.actor = actor;
			this.drain = drain;
			this.cap = cap;
			this.cellsPerLayer = cellsPerLayer;
			this.vortexStep = vortexStep;
			this.baseDelay = baseDelay;
			this.fullHead = fullHead;
			this.core = seed;
			this.nextDown = vortexStep;
		}
	}

	/**
	 * Start a wave. x, y, z can be the inlet block itself or any water cell in
	 * the column: the wave climbs to the surface first. One wave per column.
	 * cellsPerLayer = 0 means "measure the layer" (recommended).
	 * vortexStep = rings of lag between layers (0 = one layer at a time).
	 */
	public static void start(LevelAccessor world, double x, double y, double z, double cap, double cellsPerLayer, double vortexStep, double baseDelay, String actorId, String drainId) {
		if (processing)
			return; // called from a block event our own change fired: ignore it
		if (!(world instanceof ServerLevel level))
			return;
		Block actor = resolve(actorId);
		Block drain = resolve(drainId);
		if (actor == null || drain == null)
			return;
		BlockPos inlet = BlockPos.containing(x, y, z);
		BlockPos seed = inlet;
		if (!isWater(level.getBlockState(seed)))
			seed = seed.above();
		if (!isWater(level.getBlockState(seed)))
			return;
		for (int i = 0; i < 64 && isWater(level.getBlockState(seed.above())); i++)
			seed = seed.above();
		String key = columnKey(level, seed);
		for (Wave existing : WAVES) {
			if (existing.key.equals(key))
				return;
		}
		// a waterloggable actor or drain block fills with water and refills the cleared cells
		if (actor.defaultBlockState().hasProperty(BlockStateProperties.WATERLOGGED) || drain.defaultBlockState().hasProperty(BlockStateProperties.WATERLOGGED)) {
			warnNearby(level, seed, "Drain wave: turn off waterlogging on the actor block and the drain block, then try again.");
			return;
		}
		// water flows into any block that does not block motion (no or partial collision) and replaces it
		if (!actor.defaultBlockState().blocksMotion()) {
			warnNearby(level, seed, "Drain wave: the actor block needs a full solid collision box, or water flows into it and the ring reverts.");
			return;
		}
		// measure the layer first: never start a drain that cannot be finished
		int limit = Math.max(1, (int) cap);
		int measured = measureLayer(level, seed, limit);
		if (measured > limit) {
			warnNearby(level, seed, "Drain wave: this water is larger than the cap (" + limit + ") or open to unloaded chunks, so it was left alone.");
			return;
		}
		double cells = cellsPerLayer > 0 ? cellsPerLayer : measured;
		if (!registered) {
			NeoForge.EVENT_BUS.addListener(DrainWave::onLevelTick);
			registered = true;
		}
		int depth = 1;
		for (BlockPos below = seed.below(); depth < 64 && isWater(level.getBlockState(below)); below = below.below())
			depth++;
		int waveCap = vortexStep > 0 ? limit * depth : limit;
		double fullHead = FULL_HEAD.merge(key, (double) headAt(level, inlet), Math::max);
		Wave wave = new Wave(level, key, inlet, actor, drain, seed, waveCap, Math.max(1.0, cells), (int) vortexStep, Math.max(1, (int) baseDelay), fullHead);
		reserve(wave, seed);
		wave.frontier.add(seed);
		wave.nextRing = level.getGameTime() + delayFor(wave);
		WAVES.add(wave);
	}

	/**
	 * Pressure (0 to 15) at x, y, z: the water depth above that point, plus the part of
	 * the layer a running wave has not removed yet. Stateless, so it never runs out.
	 */
	public static double pressure(LevelAccessor world, double x, double y, double z) {
		if (!(world instanceof ServerLevel level))
			return 0;
		BlockPos pos = BlockPos.containing(x, y, z);
		double p = headAt(level, pos);
		String key = columnKey(level, pos);
		for (Wave wave : WAVES) {
			if (wave.key.equals(key)) {
				p += Math.max(0.0, 1.0 - wave.removed / wave.cellsPerLayer);
				break;
			}
		}
		return Math.min(P_MAX, p);
	}

	private static void onLevelTick(LevelTickEvent.Post event) {
		if ((WAVES.isEmpty() && PENDING.isEmpty()) || !(event.getLevel() instanceof ServerLevel level))
			return;
		long now = level.getGameTime();
		processing = true;
		try {
			// drain blocks whose time is up turn to air
			List<Pending> ready = new ArrayList<>();
			for (Pending p : PENDING) {
				if (p.level() == level && now >= p.at())
					ready.add(p);
			}
			PENDING.removeAll(ready);
			for (Pending p : ready) {
				if (level.getBlockState(p.pos()).is(p.drain()))
					level.setBlock(p.pos(), Blocks.AIR.defaultBlockState(), FLAGS);
			}
			// advance the waves (iterate a copy, so nothing can modify the list underneath us)
			for (Wave wave : new ArrayList<>(WAVES)) {
				if (wave.level == level && !wave.frontier.isEmpty() && now >= wave.nextRing)
					stepRing(wave, now);
			}
			WAVES.removeIf(w -> w.level == level && w.frontier.isEmpty());
		} finally {
			processing = false;
		}
	}

	private static void stepRing(Wave wave, long now) {
		wave.ring++;
		ArrayDeque<BlockPos> next = new ArrayDeque<>();
		ring : for (BlockPos pos : wave.frontier) {
			for (Direction dir : Direction.Plane.HORIZONTAL) {
				if (wave.removed >= wave.cap)
					break ring;
				BlockPos n = pos.relative(dir);
				if (!wave.level.hasChunkAt(n))
					continue;
				// same as the Blockly branches: water here AND not water above it
				if (isWater(wave.level.getBlockState(n)) && !isWater(wave.level.getBlockState(n.above()))) {
					reserve(wave, n);
					next.add(n);
				}
			}
		}
		// layer lag (off when 0): every vortexStep rings, start the next layer down the core column,
		// so each lower layer trails the one above by vortexStep rings (a gradual cone)
		if (wave.vortexStep > 0 && wave.removed < wave.cap && wave.ring >= wave.nextDown) {
			BlockPos below = wave.core.below();
			if (isWater(wave.level.getBlockState(below)) && !isWater(wave.level.getBlockState(wave.core))) {
				reserve(wave, below);
				next.add(below);
				wave.core = below;
				wave.nextDown += wave.vortexStep;
			}
		}
		// every cell that just spread turns into a drain block (cleared to air shortly after)
		for (BlockPos pos : wave.frontier)
			toDrain(wave, pos);
		wave.frontier = next;
		if (wave.removed >= wave.cap || next.isEmpty()) {
			finish(wave);
			return;
		}
		wave.nextRing = now + delayFor(wave);
	}

	/** End the wave: any cells still holding an actor become drain blocks too. */
	private static void finish(Wave wave) {
		for (BlockPos pos : wave.frontier)
			toDrain(wave, pos);
		wave.frontier = new ArrayDeque<>();
	}

	private static void toDrain(Wave wave, BlockPos pos) {
		if (wave.level.getBlockState(pos).is(wave.actor)) {
			wave.level.setBlock(pos, wave.drain.defaultBlockState(), FLAGS);
			PENDING.add(new Pending(wave.level, pos, wave.level.getGameTime() + CLEAR_DELAY, wave.drain));
		}
	}

	/**
	 * Take a water cell out of play. Plain water becomes the actor block; a waterlogged
	 * block just loses its water; plants such as seagrass (which hold a water source of
	 * their own) are replaced by the actor.
	 */
	private static void reserve(Wave wave, BlockPos pos) {
		BlockState st = wave.level.getBlockState(pos);
		if (!st.is(Blocks.WATER) && st.hasProperty(BlockStateProperties.WATERLOGGED)) {
			wave.level.setBlock(pos, st.setValue(BlockStateProperties.WATERLOGGED, false), FLAGS);
		} else {
			wave.level.setBlock(pos, wave.actor.defaultBlockState(), FLAGS);
		}
		wave.removed++;
	}

	/** Water cells stacked above (or at) a point: the depth of water over an inlet block. */
	private static int headAt(ServerLevel level, BlockPos pos) {
		BlockPos p = pos;
		if (!isWater(level.getBlockState(p)))
			p = p.above();
		int head = 0;
		while (head < 64 && isWater(level.getBlockState(p))) {
			head++;
			p = p.above();
		}
		return head;
	}

	/** Ring delay: the base delay at full head, stretching as the head falls. */
	private static int delayFor(Wave wave) {
		double head = headAt(wave.level, wave.inlet) + Math.max(0.0, 1.0 - wave.removed / wave.cellsPerLayer);
		double ratio = Math.min(1.0, Math.max(head / Math.max(wave.fullHead, 1.0), 1.0 / P_MAX));
		long d = Math.round(wave.baseDelay / ratio);
		return (int) Math.min(MAX_DELAY, Math.max(1, d));
	}

	/** Count the cells one wave would remove, stopping as soon as the count passes the limit. */
	private static int measureLayer(ServerLevel level, BlockPos seed, int limit) {
		Set<BlockPos> seen = new HashSet<>();
		ArrayDeque<BlockPos> queue = new ArrayDeque<>();
		seen.add(seed);
		queue.add(seed);
		while (!queue.isEmpty()) {
			BlockPos p = queue.poll();
			for (Direction dir : Direction.Plane.HORIZONTAL) {
				BlockPos n = p.relative(dir);
				if (seen.contains(n))
					continue;
				if (!level.hasChunkAt(n))
					return limit + 1; // open to unloaded terrain: treat as too big
				if (isWater(level.getBlockState(n)) && !isWater(level.getBlockState(n.above()))) {
					seen.add(n);
					if (seen.size() > limit)
						return seen.size();
					queue.add(n);
				}
			}
		}
		return seen.size();
	}

	private static void warnNearby(ServerLevel level, BlockPos pos, String message) {
		LogUtils.getLogger().warn(message);
		Player player = level.getNearestPlayer(pos.getX(), pos.getY(), pos.getZ(), 24, false);
		if (player != null)
			player.displayClientMessage(Component.literal(message), true);
	}

	/** Any block holding water: the water block itself, waterlogged blocks, seagrass, kelp. */
	private static boolean isWater(BlockState state) {
		return state.getFluidState().is(FluidTags.WATER);
	}

	private static Block resolve(String id) {
		ResourceLocation rl = ResourceLocation.tryParse(id.trim());
		if (rl == null || !BuiltInRegistries.BLOCK.containsKey(rl)) {
			LogUtils.getLogger().warn("DrainWave: block '{}' is not registered", id);
			return null;
		}
		return BuiltInRegistries.BLOCK.get(rl);
	}

	private static String columnKey(ServerLevel level, BlockPos pos) {
		return level.dimension().location() + "@" + pos.getX() + "," + pos.getZ();
	}
}