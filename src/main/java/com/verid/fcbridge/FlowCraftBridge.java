package com.verid.fcbridge;

@net.neoforged.fml.common.EventBusSubscriber
public final class FlowCraftBridge {
	private FlowCraftBridge() {
	}

	private static java.lang.reflect.Method fcbMethod(String type, String name) {
		try {
			Class<?> c = Class.forName("com.flowcraft.game." + type);
			if (type.equals("FluidView"))
				return c.getMethod(name);
			return c.getMethod(name, net.minecraft.server.level.ServerLevel.class, net.minecraft.core.BlockPos.class, net.minecraft.core.Direction.class, int.class, boolean.class);
		} catch (ReflectiveOperationException | LinkageError e) {
			return null; // FlowCraft absent or changed
		}
	}

	private static void fcbCall(java.lang.reflect.Method method, Object... args) {
		if (method == null)
			return;
		try {
			method.invoke(null, args);
		} catch (ReflectiveOperationException e) {
			throw new RuntimeException("FlowCraft bridge call failed", e);
		}
	}

	/* kind: 1 = spring, 2 = drain */
	private static boolean fcbPresent(net.minecraft.server.level.ServerLevel level, net.minecraft.core.BlockPos at, int kind) {
		return net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(level.getBlockState(at).getBlock()).toString().equals(kind == 2 ? "flowcraft:drain" : "flowcraft:spring");
	}

	private static void fcbSet(net.minecraft.server.level.ServerLevel level, net.minecraft.core.BlockPos pipe, net.minecraft.core.Direction face, int kind, boolean on) {
		net.minecraft.core.BlockPos at = pipe.relative(face);
		if (on != fcbPresent(level, at, kind))
			fcbCall(fcbMethod("Runtime", "onUsePlate"), level, on ? pipe : at, face, kind, true);
	}

	public static double head(net.minecraft.world.level.LevelAccessor world, double x, double y, double z, net.minecraft.core.Direction inlet) {
		net.minecraft.core.BlockPos pipe = net.minecraft.core.BlockPos.containing(x, y, z);
		if (inlet == null)
			return 0;
		net.minecraft.core.BlockPos at = pipe.relative(inlet);
		double top = pipe.getY();
		fcbCall(fcbMethod("FluidView", "enter"));
		try {
			// the inlet cell, the cell above it (the drain may occupy the inlet) and its four sides
			for (net.minecraft.core.BlockPos start : new net.minecraft.core.BlockPos[]{at, at.above(), at.north(), at.south(), at.east(), at.west()}) {
				if (start.equals(pipe))
					continue;
				net.minecraft.core.BlockPos.MutableBlockPos p = start.mutable();
				for (int i = 0; i < 64; i++, p.move(net.minecraft.core.Direction.UP)) {
					net.minecraft.world.level.material.FluidState f = world.getFluidState(p);
					if (!f.is(net.minecraft.tags.FluidTags.WATER))
						break;
					top = Math.max(top, p.getY() + f.getOwnHeight());
				}
			}
		} finally {
			fcbCall(fcbMethod("FluidView", "exit"));
		}
		return top - pipe.getY();
	}

	public static void flow(net.minecraft.world.level.LevelAccessor world, double x, double y, double z, net.minecraft.core.Direction inlet, net.minecraft.core.Direction outlet, double rate) {
		net.minecraft.core.BlockPos pipe = net.minecraft.core.BlockPos.containing(x, y, z);
		if (!(world instanceof net.minecraft.server.level.ServerLevel level) || inlet == null || outlet == null || inlet == outlet)
			return;
		// duty cycle over one second; rate is 0..1
		boolean window = level.getGameTime() % 20 < Math.round(Math.max(0, Math.min(1, rate)) * 20);
		fcbSet(level, pipe, inlet, 2, window && head(level, x, y, z, inlet) > 0);
		// the outlet only runs while the drain actually exists
		fcbSet(level, pipe, outlet, 1, fcbPresent(level, pipe.relative(inlet), 2));
	}

	public static void stop(net.minecraft.world.level.LevelAccessor world, double x, double y, double z, net.minecraft.core.Direction inlet, net.minecraft.core.Direction outlet) {
		net.minecraft.core.BlockPos pipe = net.minecraft.core.BlockPos.containing(x, y, z);
		if (!(world instanceof net.minecraft.server.level.ServerLevel level))
			return;
		if (inlet != null)
			fcbSet(level, pipe, inlet, 2, false);
		if (outlet != null) {
			fcbSet(level, pipe, outlet, 1, false);
			if (loaded())
				setJet(level, pipe, outlet, 0);
		}
	}

	public static boolean loaded() {
		return fcbMethod("Runtime", "onUsePlate") != null;
	}

	/* strength 1..5 = Water Tap rates 45, 90, 180, 400, 900; 0 = off */
	private static final java.util.Map<String, Integer> JETS = new java.util.HashMap<>();

	private static boolean jetPresent(net.minecraft.server.level.ServerLevel level, net.minecraft.core.BlockPos at) {
		try {
			return (boolean) Class.forName("com.flowcraft.game.Runtime").getMethod("isTapSpoutBlock", net.minecraft.world.level.Level.class, net.minecraft.core.BlockPos.class).invoke(null, level, at);
		} catch (ReflectiveOperationException e) {
			return false;
		}
	}

	/* places a tap when pos is the pipe; steps it up, then removes it, when pos is the tap */
	private static void useTap(net.minecraft.server.level.ServerLevel level, net.minecraft.core.BlockPos pos, net.minecraft.core.Direction face) {
		try {
			Class.forName("com.flowcraft.game.Runtime").getMethod("onUseItemOn", net.minecraft.server.level.ServerLevel.class, net.minecraft.core.BlockPos.class, net.minecraft.core.Direction.class).invoke(null, level, pos, face);
		} catch (ReflectiveOperationException e) {
			throw new RuntimeException("FlowCraft tap call failed", e);
		}
	}

	private static void setJet(net.minecraft.server.level.ServerLevel level, net.minecraft.core.BlockPos pipe, net.minecraft.core.Direction face, int strength) {
		net.minecraft.core.BlockPos at = pipe.relative(face);
		String key = level.dimension().location() + "@" + at.asLong();
		boolean present = jetPresent(level, at);
		int now = present ? JETS.getOrDefault(key, -1) : 0;
		if (now == strength)
			return;
		// turning down, or strength unknown after a restart: step past the top to remove
		if (present && (now < 0 || strength < now)) {
			for (int i = 0; i < 7 && jetPresent(level, at); i++)
				useTap(level, at, face);
			now = 0;
		}
		if (strength > 0 && now == 0) {
			useTap(level, pipe, face);
			now = jetPresent(level, at) ? 1 : 0;
		}
		while (now > 0 && now < strength) {
			useTap(level, at, face);
			now++;
		}
		JETS.put(key, now);
	}

	public static void hose(net.minecraft.world.level.LevelAccessor world, double x, double y, double z, net.minecraft.core.Direction inlet, net.minecraft.core.Direction outlet, double strength) {
		if (!(world instanceof net.minecraft.server.level.ServerLevel level) || inlet == null || outlet == null || inlet == outlet || !loaded())
			return;
		net.minecraft.core.BlockPos pipe = net.minecraft.core.BlockPos.containing(x, y, z);
		int s = (int) Math.max(0, Math.min(5, Math.round(strength)));
		boolean wet = s > 0 && head(level, x, y, z, inlet) > 0;
		// drain ticks per second roughly matched to the jet's rate (drain runs at 1000)
		int[] ticks = {0, 1, 2, 4, 8, 18};
		fcbSet(level, pipe, inlet, 2, wet && level.getGameTime() % 20 < ticks[s]);
		setJet(level, pipe, outlet, wet ? s : 0);
	}

	/* one scooped block is 0.9 m3 in FlowCraft, at 4096 droplets per m3 */
	private static final int DROPS_PER_BLOCK = 3686;
	private static final java.util.Map<String, Double> OWED = new java.util.HashMap<>();

	public static void nozzle(net.minecraft.world.level.LevelAccessor world, double x, double y, double z, net.minecraft.core.Direction inlet, net.minecraft.core.Direction outlet, double rate, double speed) {
		if (!(world instanceof net.minecraft.server.level.ServerLevel level) || inlet == null || outlet == null || inlet == outlet)
			return;
		net.minecraft.core.BlockPos pipe = net.minecraft.core.BlockPos.containing(x, y, z);
		if (rate <= 0 || !level.getBlockState(pipe.relative(outlet)).canBeReplaced())
			return;
		try {
			java.lang.reflect.Method scoop = Class.forName("com.flowcraft.game.Runtime").getMethod("onFillBucket", net.minecraft.server.level.ServerLevel.class, net.minecraft.world.item.ItemStack.class, net.minecraft.core.BlockPos.class);
			java.lang.reflect.Constructor<?> drop = Class.forName("com.flowcraft.liquid.Liquid$Droplet").getConstructor(double.class, double.class, double.class, float.class, float.class, float.class, float.class);
			java.lang.reflect.Method add = Class.forName("com.flowcraft.liquid.Liquid").getMethod("addDroplets", java.util.List.class);
			String key = level.dimension().location() + "@" + pipe.asLong();
			double perTick = Math.min(rate, 4) * DROPS_PER_BLOCK / 20.0;
			double owed = OWED.getOrDefault(key, 0.0);
			// only take water when the last scoop has been used up, so out matches in
			if (owed < perTick && head(level, x, y, z, inlet) > 0 && (int) scoop.invoke(null, level, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.BUCKET), pipe.relative(inlet)) != 0)
				owed += DROPS_PER_BLOCK;
			int count = (int) Math.min(owed, perTick);
			java.util.List<Object> drops = new java.util.ArrayList<>(count);
			float vx = (float) (outlet.getStepX() * speed), vy = (float) (outlet.getStepY() * speed), vz = (float) (outlet.getStepZ() * speed);
			for (int i = 0; i < count; i++) {
				double px = pipe.getX() + 0.5 + outlet.getStepX() * 0.55 + (Math.random() - 0.5) * 0.3;
				double py = pipe.getY() + 0.5 + outlet.getStepY() * 0.55 + (Math.random() - 0.5) * 0.3;
				double pz = pipe.getZ() + 0.5 + outlet.getStepZ() * 0.55 + (Math.random() - 0.5) * 0.3;
				drops.add(drop.newInstance(px, py, pz, vx, vy, vz, 0f));
			}
			if (count > 0)
				add.invoke(null, drops);
			OWED.put(key, owed - count);
		} catch (ReflectiveOperationException e) {
			// FlowCraft absent or changed
		}
	}

	/* takes water on one side; returns the blocks of water taken this tick */
	public static double intake(net.minecraft.world.level.LevelAccessor world, double x, double y, double z, net.minecraft.core.Direction side, double rate) {
		if (!(world instanceof net.minecraft.server.level.ServerLevel level) || side == null || rate <= 0)
			return 0;
		net.minecraft.core.BlockPos pipe = net.minecraft.core.BlockPos.containing(x, y, z);
		String key = level.dimension().location() + "@in@" + pipe.asLong();
		double want = Math.min(rate, 40) / 20.0;
		double held = OWED.getOrDefault(key, 0.0);
		try {
			java.lang.reflect.Method scoop = Class.forName("com.flowcraft.game.Runtime").getMethod("onFillBucket", net.minecraft.server.level.ServerLevel.class, net.minecraft.world.item.ItemStack.class, net.minecraft.core.BlockPos.class);
			while (held < want && head(level, x, y, z, side) > 0 && (int) scoop.invoke(null, level, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.BUCKET), pipe.relative(side)) != 0)
				held += 1;
		} catch (ReflectiveOperationException e) {
			return 0;
		}
		double out = Math.min(held, want);
		OWED.put(key, held - out);
		return out;
	}

	/* queues 'amount' blocks and sprays them from one side; what cannot leave yet stays queued */
	public static void outflow(net.minecraft.world.level.LevelAccessor world, double x, double y, double z, net.minecraft.core.Direction side, double amount, double speed, double rate) {
		if (!(world instanceof net.minecraft.server.level.ServerLevel level) || side == null)
			return;
		net.minecraft.core.BlockPos pipe = net.minecraft.core.BlockPos.containing(x, y, z);
		String key = level.dimension().location() + "@out@" + pipe.asLong();
		double held = OWED.getOrDefault(key, 0.0) + Math.max(0, amount);
		OWED.put(key, held);
		if (!level.getBlockState(pipe.relative(side)).canBeReplaced())
			return;
		int count = (int) Math.round(Math.min(held, Math.max(0, Math.min(rate, 40)) / 20.0) * DROPS_PER_BLOCK);
		try {
			java.lang.reflect.Constructor<?> drop = Class.forName("com.flowcraft.liquid.Liquid$Droplet").getConstructor(double.class, double.class, double.class, float.class, float.class, float.class, float.class);
			java.util.List<Object> drops = new java.util.ArrayList<>(count);
			float vx = (float) (side.getStepX() * speed), vy = (float) (side.getStepY() * speed), vz = (float) (side.getStepZ() * speed);
			// half-angle of the cone (as a slope) and mouth width both shrink as speed rises
			double spread = Math.max(0, Math.min(0.5, (16 - speed) / 32));
			double mouth = Math.min(0.3, 0.8 / Math.max(0.1, speed));
			// stretch each tick's water along the distance it covers, so it is not released as one dense clump
			double step = Math.max(0, Math.min(1.6, speed / 20));
			for (int i = 0; i < count; i++) {
				double angle = Math.random() * 2 * Math.PI, r = Math.sqrt(Math.random()) * spread * speed;
				float u = (float) (r * Math.cos(angle)), w = (float) (r * Math.sin(angle));
				boolean alongX = side.getStepX() != 0, alongY = side.getStepY() != 0;
				double along = step * (i + 0.5) / count;
				double px = pipe.getX() + 0.5 + side.getStepX() * (0.55 + along) + (Math.random() - 0.5) * mouth;
				double py = pipe.getY() + 0.5 + side.getStepY() * (0.55 + along) + (Math.random() - 0.5) * mouth;
				double pz = pipe.getZ() + 0.5 + side.getStepZ() * (0.55 + along) + (Math.random() - 0.5) * mouth;
				drops.add(drop.newInstance(px, py, pz, alongX ? vx : vx + u, alongX ? vy + u : alongY ? vy : vy + w, alongX || alongY ? vz + w : vz, 0f));
			}
			Class.forName("com.flowcraft.liquid.Liquid").getMethod("addDroplets", java.util.List.class).invoke(null, drops);
		} catch (ReflectiveOperationException e) {
			return;
		}
		OWED.put(key, Math.max(0, held - (double) count / DROPS_PER_BLOCK));
	}

	private static final java.util.Map<String, Object> STREAMS = new java.util.LinkedHashMap<>();

	/* same queue idea as outflow, fed to FlowCraft's Water Tap jets; width 3 runs a 3x3 face of them */
	public static void jet(net.minecraft.world.level.LevelAccessor world, double x, double y, double z, net.minecraft.core.Direction side, double amount, double speed, double rate, double width) {
		if (!(world instanceof net.minecraft.server.level.ServerLevel level) || side == null)
			return;
		net.minecraft.core.BlockPos pipe = net.minecraft.core.BlockPos.containing(x, y, z);
		String key = level.dimension().location() + "@jet@" + pipe.asLong() + side;
		double held = OWED.getOrDefault(key, 0.0) + Math.max(0, amount);
		int n = (int) Math.max(1, Math.min(4, Math.round(width)));
		// the two directions across the outlet face
		net.minecraft.core.Direction a = side.getStepX() != 0 ? net.minecraft.core.Direction.UP : net.minecraft.core.Direction.EAST;
		net.minecraft.core.Direction b = side.getStepZ() != 0 ? net.minecraft.core.Direction.UP : net.minecraft.core.Direction.SOUTH;
		java.util.List<net.minecraft.core.BlockPos> open = new java.util.ArrayList<>();
		for (int i = 0; i < n; i++)
			for (int k = 0; k < n; k++) {
				net.minecraft.core.BlockPos cell = pipe.relative(a, i - (n - 1) / 2).relative(b, k - (n - 1) / 2).relative(side);
				if (level.getBlockState(cell).canBeReplaced())
					open.add(cell);
			}
		double send = open.isEmpty() ? 0 : Math.min(held, Math.max(0, Math.min(rate, 40)) / 20.0);
		boolean had = STREAMS.keySet().removeIf(k -> k.startsWith(key + "#"));
		OWED.put(key, held - send);
		if (send <= 0 && !had)
			return;
		try {
			if (send > 0) {
				float[] dir = {side.getStepX(), side.getStepY(), side.getStepZ()};
				java.lang.reflect.Constructor<?> tap = Class.forName("com.flowcraft.liquid.Liquid$Tap").getConstructor(double[].class, float[].class, float.class, float.class, float.class);
				for (int i = 0; i < open.size(); i++) {
					net.minecraft.core.BlockPos cell = open.get(i);
					// half a block in from the cell centre, towards the pipe face
					double[] at = {cell.getX() + 0.5 - side.getStepX() * 0.45, cell.getY() + 0.5 - side.getStepY() * 0.45, cell.getZ() + 0.5 - side.getStepZ() * 0.45};
					SEEN.put(key + "#" + i, level.getServer().getTickCount());
					STREAMS.put(key + "#" + i, tap.newInstance(at, dir, (float) (send * 20 * 900 / open.size()), (float) speed, 16f));
				}
			}
			Class.forName("com.flowcraft.liquid.Liquid").getMethod("setTaps", java.util.List.class).invoke(null, new java.util.ArrayList<>(STREAMS.values()));
		} catch (ReflectiveOperationException e) {
			// FlowCraft absent or changed
		}
	}

	private static final java.util.Map<String, Integer> SEEN = new java.util.HashMap<>();

	/* a removed or unloaded pipe stops calling jet, so drop its stream after half a second */
	@net.neoforged.bus.api.SubscribeEvent
	public static void expireStreams(net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {
		if (STREAMS.isEmpty())
			return;
		int now = event.getServer().getTickCount();
		if (!STREAMS.keySet().removeIf(key -> now - SEEN.getOrDefault(key, 0) > 10))
			return;
		try {
			Class.forName("com.flowcraft.liquid.Liquid").getMethod("setTaps", java.util.List.class).invoke(null, new java.util.ArrayList<>(STREAMS.values()));
		} catch (ReflectiveOperationException e) {
			// FlowCraft absent or changed
		}
	}

	/* nothing carries over into the next world */
	@net.neoforged.bus.api.SubscribeEvent
	public static void clearOnStop(net.neoforged.neoforge.event.server.ServerStoppingEvent event) {
		if (!STREAMS.isEmpty()) {
			STREAMS.clear();
			try {
				Class.forName("com.flowcraft.liquid.Liquid").getMethod("setTaps", java.util.List.class).invoke(null, new java.util.ArrayList<>());
			} catch (ReflectiveOperationException e) {
				// FlowCraft absent or changed
			}
		}
		SEEN.clear();
		OWED.clear();
	}
}