package net.mcreator.industry_cubed.procedures;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.util.Mth;
import net.minecraft.core.BlockPos;

import net.mcreator.industry_cubed.init.IndustryCubedModBlocks;
import net.mcreator.industry_cubed.IndustryCubedMod;

import javax.annotation.Nullable;

import com.xenrao.mcreate.events.KineticTickEvent;
import com.xenrao.mcreate.custom.CustomKineticBlockEntity;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;

@EventBusSubscriber
public class TickprocedureProcedure {
	@SubscribeEvent
	public static void onEventTriggered(KineticTickEvent event) {
		execute(event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ());
	}

	public static void execute(LevelAccessor world, double x, double y, double z) {
		execute(null, world, x, y, z);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == IndustryCubedModBlocks.CK_BHYDROELECTRICTURBINE.get()) {
			if (world.getBlockEntity(BlockPos.containing(x, y, z)) instanceof KineticBlockEntity kbe)
				kbe.attachKinetics();
			if (world.getBlockEntity(new BlockPos((int) x, (int) y, (int) z)) instanceof CustomKineticBlockEntity ckbe)
				ckbe.setLazyTickEvent(false);
			if (world.getBlockEntity(new BlockPos((int) x, (int) y, (int) z)) instanceof SmartBlockEntity ckbe)
				ckbe.setLazyTickRate(10);
			if (world.getBlockEntity(new BlockPos((int) x, (int) y, (int) z)) instanceof CustomKineticBlockEntity ckbe)
				ckbe.setImpactValue(0);// Turbine I/O shim. Declarations, raw reads and command dispatch only.
			// All decisions and numeric work (ramping, runaway, trip, pitch, intervals, pressure sums)
			// happen in outside procedures that read and write the NBT keys below.
			//
			// The one counter left is the chain walk (chain_length / chain_index).
			if (!world.isClientSide()) {
				BlockPos pos = BlockPos.containing(x, y, z);
				BlockEntity be = world.getBlockEntity(pos);
				if (be instanceof com.simibubi.create.content.kinetics.base.KineticBlockEntity kbe) {
					net.minecraft.nbt.CompoundTag pd = be.getPersistentData();
					// ================= 1. DECLARATIONS (defaults, written only if the key is absent) =================
					java.util.function.BiConsumer<String, Integer> defInt = (k, v) -> {
						if (!pd.contains(k))
							pd.putInt(k, v);
					};
					java.util.function.BiConsumer<String, Float> defFloat = (k, v) -> {
						if (!pd.contains(k))
							pd.putFloat(k, v);
					};
					java.util.function.BiConsumer<String, Boolean> defBool = (k, v) -> {
						if (!pd.contains(k))
							pd.putBoolean(k, v);
					};
					java.util.function.BiConsumer<String, String> defStr = (k, v) -> {
						if (!pd.contains(k))
							pd.putString(k, v);
					};
					// tuning constants
					defInt.accept("cfg_max_stack", 15);
					defInt.accept("cfg_true_pressure_mult", 147);
					defInt.accept("cfg_target_rpm", 256);
					defInt.accept("cfg_su_per_pressure", 1816); // per turbine, keep under the 4096 per-block cap
					defInt.accept("cfg_shaft_sync_deg", 120);
					defInt.accept("cfg_min_step_ticks", 10);
					defInt.accept("cfg_rpm_step_up", 4);
					defInt.accept("cfg_rpm_step_down", 6);
					defInt.accept("cfg_overspeed_rpm", 256);
					defInt.accept("cfg_load_peak_decay_pm", 25);
					defInt.accept("cfg_loss_peak_min_pm", 300);
					defInt.accept("cfg_loss_drop_pm", 400);
					defInt.accept("cfg_reload_pm", 150);
					defInt.accept("cfg_runaway_base_accel", 1);
					defInt.accept("cfg_runaway_max_rpm", 1024);
					defInt.accept("cfg_runaway_max_ticks", 200);
					defInt.accept("cfg_trip_ticks", 200);
					defInt.accept("cfg_trip_step_down", 8);
					defInt.accept("cfg_recover_step_down", 12);
					defInt.accept("cfg_sound_interval", 30);
					defInt.accept("cfg_fade_rpm", 48);
					defInt.accept("cfg_pitch_low_permille", 700);
					defInt.accept("cfg_pitch_span_permille", 700);
					defInt.accept("cfg_pitch_step_permille", 1);
					defInt.accept("cfg_rough_low_rpm", 120);
					defInt.accept("cfg_rough_high_rpm", 180);
					defInt.accept("cfg_shake_radius", 16);
					defInt.accept("cfg_glass_radius", 12);
					defBool.accept("cfg_stagger_layer", true);
					defStr.accept("cfg_sound_name", "the_mod_of_all_time:woo");
					defInt.accept("cfg_total_capacity", 14528); // SU per RPM for the whole chain
					defInt.accept("cfg_block_cap", 4096); // the per-block ceiling you found defInt.accept("applied_cap", -1);
					defInt.accept("applied_speed", -1);
					// drive state (the outside logic writes these; the plugin reads them)
					defInt.accept("next_rpm", 0);
					defInt.accept("target_rpm", 0);
					defInt.accept("target_capacity", 0);
					defInt.accept("ramp_dir", 0);
					defInt.accept("capacity", 0);
					defInt.accept("rot_deg", 0);
					defInt.accept("sound_timer", 0);
					defInt.accept("sound_timer2", 0);
					defInt.accept("load_peak", 0);
					defInt.accept("runaway_ticks", 0);
					defInt.accept("runaway_lost", 0);
					defInt.accept("trip_ticks", 0);
					defBool.accept("overspeed", false);
					defBool.accept("runaway", false);
					defBool.accept("tripped", false);
					defBool.accept("spin_active", false);
					defBool.accept("spin_hold", false);
					defBool.accept("rot_crossed", false);
					defBool.accept("hum_mute", false);
					// head-synced copies (every turbine in a chain gets the head's drive state)
					defInt.accept("head_next_rpm", 0);
					defInt.accept("head_target_rpm", 0);
					defInt.accept("head_capacity", 0);
					defBool.accept("head_connected", false);
					defBool.accept("head_overspeed", false);
					defBool.accept("head_runaway", false);
					defBool.accept("head_tripped", false);
					// command flags and their parameters (the outside logic sets the flag, this clears it)
					defBool.accept("cmd_sound", false);
					defStr.accept("snd_name", "the_mod_of_all_time:woo");
					defFloat.accept("snd_vol", 1.0f);
					defFloat.accept("snd_pitch", 1.0f);
					defBool.accept("cmd_explode", false);
					defFloat.accept("explode_power", 4.0f);
					defBool.accept("explode_block_damage", false);
					defBool.accept("cmd_seismic", false);
					defStr.accept("seismic_event", "minecraft:resonate_1");
					defBool.accept("cmd_shake", false);
					defInt.accept("shake_radius", 16);
					defFloat.accept("shake_angle", 0.0f);
					defBool.accept("cmd_glass", false);
					defInt.accept("glass_x", 0);
					defInt.accept("glass_y", 0);
					defInt.accept("glass_z", 0);
					defFloat.accept("glass_vol", 0.3f);
					defFloat.accept("glass_pitch", 1.6f);
					// one-time migration: turbines placed earlier still carry the old per-turbine capacity constant
					if (pd.getInt("cfg_version") < 2) {
						pd.putInt("cfg_su_per_pressure", 1816);
						pd.putInt("cfg_version", 2);
					}
					// ================= 2. RAW SENSORS (copied, never computed) =================
					pd.putLong("game_time", world.getLevelData().getGameTime());
					pd.putFloat("actual_speed", kbe.getSpeed());
					pd.putFloat("theoretical_speed", kbe.getTheoreticalSpeed());
					boolean netOverstressed = false;
					boolean netHas = false;
					float netStress = 0.0f;
					float netCapacity = 0.0f;
					try {
						netOverstressed = kbe.isOverStressed();
						netHas = kbe.hasNetwork();
						if (netHas) {
							com.simibubi.create.content.kinetics.KineticNetwork knet = kbe.getOrCreateNetwork();
							netStress = knet.calculateStress();
							netCapacity = knet.calculateCapacity();
						}
					} catch (Throwable t) {
						// network API mismatch: leave the zeroed defaults
					}
					pd.putBoolean("net_overstressed", netOverstressed);
					pd.putBoolean("net_has", netHas);
					pd.putFloat("net_stress", netStress);
					pd.putFloat("net_capacity", netCapacity);
					// ================= 3. GEOMETRY (lookups only) =================
					net.minecraft.world.level.block.state.BlockState state = world.getBlockState(pos);
					java.util.function.Function<net.minecraft.world.level.block.state.BlockState, net.minecraft.core.Direction> dirOf = s -> {
						if (s.hasProperty(net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING))
							return s.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING);
						if (s.hasProperty(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING))
							return s.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING);
						return null;
					};
					net.minecraft.core.Direction facingRaw = dirOf.apply(state);
					final net.minecraft.core.Direction facing = facingRaw == null ? net.minecraft.core.Direction.NORTH : facingRaw;
					java.util.function.BiConsumer<String, BlockPos> putPos = (prefix, bp) -> {
						pd.putInt(prefix + "_x", bp.getX());
						pd.putInt(prefix + "_y", bp.getY());
						pd.putInt(prefix + "_z", bp.getZ());
					};
					pd.putString("facing_name", facing.getName());
					BlockPos behindPos = pos.relative(facing.getOpposite());
					BlockPos aheadPos = pos.relative(facing);
					net.minecraft.world.level.block.state.BlockState behindState = world.getBlockState(behindPos);
					net.minecraft.world.level.block.state.BlockState aheadState = world.getBlockState(aheadPos);
					boolean behindIsTurbine = behindState.is(state.getBlock()) && dirOf.apply(behindState) == facing;
					boolean aheadIsTurbine = aheadState.is(state.getBlock()) && dirOf.apply(aheadState) == facing;
					boolean isChainHead = !behindIsTurbine;
					boolean wasHead = pd.getBoolean("chain_head");
					if (isChainHead && !wasHead)
						pd.putBoolean("handover", true);
					pd.putBoolean("chain_head", isChainHead);
					pd.putBoolean("behind_is_turbine", behindIsTurbine);
					pd.putBoolean("ahead_is_turbine", aheadIsTurbine);
					putPos.accept("behind", behindPos);
					putPos.accept("ahead", aheadPos);
					// chain walk
					BlockPos headPos = pos;
					while (true) {
						BlockPos prevPos = headPos.relative(facing.getOpposite());
						net.minecraft.world.level.block.state.BlockState prevState = world.getBlockState(prevPos);
						if (prevState.is(state.getBlock()) && dirOf.apply(prevState) == facing) {
							headPos = prevPos;
						} else {
							break;
						}
					}
					int chainLength = 0;
					int chainIndex = 0;
					BlockPos cursor = headPos;
					BlockPos tailPos = headPos;
					while (true) {
						net.minecraft.world.level.block.state.BlockState curState = world.getBlockState(cursor);
						if (curState.is(state.getBlock()) && dirOf.apply(curState) == facing) {
							if (cursor.equals(pos)) {
								chainIndex = chainLength;
							}
							chainLength++;
							tailPos = cursor;
							cursor = cursor.relative(facing);
						} else {
							break;
						}
					}
					pd.putInt("chain_length", chainLength);
					pd.putInt("chain_index", chainIndex);
					pd.putBoolean("chain_tail", pos.equals(tailPos));
					pd.putLong("chain_head_pos", headPos.asLong());
					pd.putLong("chain_tail_pos", tailPos.asLong());
					putPos.accept("head", headPos);
					putPos.accept("tail", tailPos);
					// buffer corner directions (top/right depend on facing)
					net.minecraft.core.Direction top;
					net.minecraft.core.Direction right;
					if (facing == net.minecraft.core.Direction.UP) {
						top = net.minecraft.core.Direction.NORTH;
						right = net.minecraft.core.Direction.EAST;
					} else if (facing == net.minecraft.core.Direction.DOWN) {
						top = net.minecraft.core.Direction.SOUTH;
						right = net.minecraft.core.Direction.EAST;
					} else {
						top = net.minecraft.core.Direction.UP;
						right = facing.getClockWise();
					}
					// UP-facing chains take input at the tail, so the head reads the tail's buffers
					BlockPos inOwner = (facing == net.minecraft.core.Direction.UP && isChainHead) ? tailPos : pos;
					BlockPos inA = inOwner.relative(top).relative(right.getOpposite());
					BlockPos inB = inOwner.relative(top.getOpposite()).relative(right.getOpposite());
					BlockPos outA = pos.relative(top).relative(right);
					BlockPos outB = pos.relative(top.getOpposite()).relative(right);
					putPos.accept("in_owner", inOwner);
					putPos.accept("in_a", inA);
					putPos.accept("in_b", inB);
					putPos.accept("out_a", outA);
					putPos.accept("out_b", outB);
					// ================= 4. BUFFER RAW READS =================
					java.util.function.BiConsumer<String, BlockPos> readBuf = (prefix, bp) -> {
						BlockEntity b = world.getBlockEntity(bp);
						net.minecraft.world.level.block.state.BlockState bs = world.getBlockState(bp);
						boolean inOut = false;
						for (net.minecraft.world.level.block.state.properties.Property<?> prop : bs.getProperties()) {
							if (prop.getName().equals("in_out") && prop instanceof net.minecraft.world.level.block.state.properties.BooleanProperty boolProp) {
								inOut = bs.getValue(boolProp);
								break;
							}
						}
						pd.putBoolean(prefix + "_present", b != null);
						pd.putBoolean(prefix + "_in_out", inOut);
						if (b != null) {
							net.minecraft.nbt.CompoundTag t = b.getPersistentData();
							pd.putInt(prefix + "_pressure_in", t.getInt("pressure_in"));
							pd.putInt(prefix + "_pressure_in_real", t.getInt("pressure_in_real"));
							pd.putBoolean(prefix + "_signal_active", t.getBoolean("signal_active"));
						} else {
							pd.putInt(prefix + "_pressure_in", 0);
							pd.putInt(prefix + "_pressure_in_real", 0);
							pd.putBoolean(prefix + "_signal_active", false);
						}
					};
					readBuf.accept("in_a", inA);
					readBuf.accept("in_b", inB);
					readBuf.accept("out_a", outA);
					readBuf.accept("out_b", outB);
					// ================= 4b. HEAD SYNC (raw copies of the head's drive state into this turbine) =================
					BlockEntity headBe = world.getBlockEntity(headPos);
					if (headBe != null) {
						net.minecraft.nbt.CompoundTag ht = headBe.getPersistentData();
						pd.putInt("head_next_rpm", ht.getInt("next_rpm"));
						pd.putInt("head_target_rpm", ht.getInt("target_rpm"));
						pd.putInt("head_capacity", ht.getInt("capacity"));
						pd.putBoolean("head_connected", ht.getBoolean("connected"));
						pd.putBoolean("head_overspeed", ht.getBoolean("overspeed"));
						pd.putBoolean("head_runaway", ht.getBoolean("runaway"));
						pd.putBoolean("head_tripped", ht.getBoolean("tripped"));
					}
					// ================= 5. COMMAND DISPATCH =================
					if (world instanceof net.minecraft.server.level.ServerLevel sl) {
						net.minecraft.world.phys.Vec3 center = pos.getCenter();
						if (pd.getBoolean("cmd_sound")) {
							net.minecraft.resources.ResourceLocation rl = net.minecraft.resources.ResourceLocation.parse(pd.getString("snd_name"));
							java.util.Optional<net.minecraft.sounds.SoundEvent> snd = net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getOptional(rl);
							snd.ifPresent(se -> sl.playSound(null, pos, se, net.minecraft.sounds.SoundSource.BLOCKS, pd.getFloat("snd_vol"), pd.getFloat("snd_pitch")));
							pd.putBoolean("cmd_sound", false);
						}
						if (pd.getBoolean("cmd_explode")) {
							net.minecraft.world.level.Level.ExplosionInteraction mode = pd.getBoolean("explode_block_damage") ? net.minecraft.world.level.Level.ExplosionInteraction.BLOCK : net.minecraft.world.level.Level.ExplosionInteraction.NONE;
							sl.explode(null, center.x, center.y, center.z, pd.getFloat("explode_power"), mode);
							pd.putBoolean("cmd_explode", false);
						}
						if (pd.getBoolean("cmd_seismic")) {
							net.minecraft.resources.ResourceLocation rl = net.minecraft.resources.ResourceLocation.parse(pd.getString("seismic_event"));
							net.minecraft.core.registries.BuiltInRegistries.GAME_EVENT.getHolder(rl).ifPresent(h -> sl.gameEvent((net.minecraft.world.entity.Entity) null, h, pos));
							pd.putBoolean("cmd_seismic", false);
						}
						if (pd.getBoolean("cmd_shake")) {
							double shakeRadius = pd.getInt("shake_radius");
							float shakeAngle = pd.getFloat("shake_angle");
							for (net.minecraft.server.level.ServerPlayer p : sl.getPlayers(pl -> pl.position().closerThan(center, shakeRadius))) {
								p.connection.send(new net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket(p.getId(), shakeAngle));
							}
							pd.putBoolean("cmd_shake", false);
						}
						if (pd.getBoolean("cmd_glass")) {
							BlockPos gp = new BlockPos(pd.getInt("glass_x"), pd.getInt("glass_y"), pd.getInt("glass_z"));
							net.minecraft.world.level.block.state.BlockState gs = sl.getBlockState(gp);
							if (gs.is(net.neoforged.neoforge.common.Tags.Blocks.GLASS_BLOCKS) || gs.is(net.neoforged.neoforge.common.Tags.Blocks.GLASS_PANES)) {
								sl.playSound(null, gp, net.minecraft.sounds.SoundEvents.GLASS_HIT, net.minecraft.sounds.SoundSource.BLOCKS, pd.getFloat("glass_vol"), pd.getFloat("glass_pitch"));
								sl.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK, gs), gp.getX() + 0.5, gp.getY() + 0.5, gp.getZ() + 0.5, 3, 0.3, 0.3, 0.3, 0.02);
							}
							pd.putBoolean("cmd_glass", false);
						}
					}
					be.setChanged();
				}
			}
			if (!world.isClientSide()) {
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockEntity _blockEntity = world.getBlockEntity(_bp);
				BlockState _bs = world.getBlockState(_bp);
				if (_blockEntity != null) {
					_blockEntity.getPersistentData().putDouble("load_pm",
							(getBlockNBTNumber(world, BlockPos.containing(x, y, z), "net_capacity") > 0
									? (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "net_stress") * 1000) / getBlockNBTNumber(world, BlockPos.containing(x, y, z), "net_capacity")
									: 0));
					_blockEntity.getPersistentData().putDouble("load_peak",
							(getBlockNBTNumber(world, BlockPos.containing(x, y, z), "net_stress") > getBlockNBTNumber(world, BlockPos.containing(x, y, z), "load_peak") * 0.95
									? getBlockNBTNumber(world, BlockPos.containing(x, y, z), "net_stress")
									: getBlockNBTNumber(world, BlockPos.containing(x, y, z), "load_peak") * 0.95));
					_blockEntity.getPersistentData().putDouble("seg_capacity",
							(Mth.clamp(
									getBlockNBTNumber(world, BlockPos.containing(x, y, z), "head_capacity")
											- getBlockNBTNumber(world, BlockPos.containing(x, y, z), "chain_index") * getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cfg_block_cap"),
									0, getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cfg_block_cap"))));
				}
				if (world instanceof Level _level)
					_level.sendBlockUpdated(_bp, _bs, _bs, 3);
			}
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "head_capacity") != getBlockNBTNumber(world, BlockPos.containing(x, y, z), "applied_cap")) {
				if (world.getBlockEntity(new BlockPos((int) x, (int) y, (int) z)) instanceof CustomKineticBlockEntity ckbe)
					ckbe.setStressCapacity((getBlockNBTNumber(world, BlockPos.containing(x, y, z), "seg_capacity")));
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						_blockEntity.getPersistentData().putDouble("applied_cap", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "seg_capacity")));
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			}
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "head_next_rpm") != getBlockNBTNumber(world, BlockPos.containing(x, y, z), "applied_speed")) {
				if (world.getBlockEntity(new BlockPos((int) x, (int) y, (int) z)) instanceof CustomKineticBlockEntity ckbe)
					ckbe.setGeneratedSpeed((getBlockNBTNumber(world, BlockPos.containing(x, y, z), "head_next_rpm")));
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						_blockEntity.getPersistentData().putDouble("applied_speed", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "head_next_rpm")));
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			}
			if (getBlockNBTLogic(world, BlockPos.containing(x, y, z), "chain_head") == true) {
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						_blockEntity.getPersistentData().putDouble("target_capacity", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "pressure_in") * getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cfg_su_per_pressure")));
						_blockEntity.getPersistentData().putDouble("pressure_in", 8);
						_blockEntity.getPersistentData().putBoolean("connected", true);
						_blockEntity.getPersistentData().putBoolean("spin_active", true);
						_blockEntity.getPersistentData().putDouble("target_rpm", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "cfg_target_rpm")));
						_blockEntity.getPersistentData().putBoolean("spin_hold", (getBlockNBTLogic(world, BlockPos.containing(x, y, z), "net_overstressed")));
						_blockEntity.getPersistentData().putBoolean("hum_mute", (getBlockNBTLogic(world, BlockPos.containing(x, y, z), "net_overstressed")));
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				} // turbine_spinup: callable. Dependencies: world, x, y, z.
					// Original logic: shaft angle advances with RPM, and RPM only steps when the angle crosses the sync
					// angle (or on a cold start with pressure present), at most once per cfg_min_step_ticks.
					//
					// Inputs (written by your control logic):
					// spin_active bool pressure present, enables the 16 RPM kickstart angle and cold start
					// spin_hold bool true = another controller owns next_rpm this tick (runaway, trip, overstress):
					// the angle still advances, the ramp does not step
					// target_rpm int where the ramp is heading
					// target_capacity int stress capacity to apply, applied immediately
					// Outputs:
					// next_rpm, ramp_dir, rot_deg, rot_crossed, capacity, last_step_tick
				if (!world.isClientSide()) {
					BlockPos pos = BlockPos.containing(x, y, z);
					BlockEntity be = world.getBlockEntity(pos);
					if (be != null && be.getPersistentData().getBoolean("chain_head")) {
						net.minecraft.nbt.CompoundTag pd = be.getPersistentData();
						long gameTime = world.getLevelData().getGameTime();
						long lastStepTick = pd.getLong("last_step_tick");
						boolean active = pd.getBoolean("spin_active");
						boolean hold = pd.getBoolean("spin_hold");
						int currentRpm = pd.getInt("next_rpm");
						int targetRpm = pd.getInt("target_rpm");
						int syncDeg = pd.getInt("cfg_shaft_sync_deg");
						int minStepTicks = pd.getInt("cfg_min_step_ticks");
						int stepUp = pd.getInt("cfg_rpm_step_up");
						int stepDown = pd.getInt("cfg_rpm_step_down");
						// shaft angle
						int effectiveDegRpm = currentRpm > 0 ? currentRpm : (active ? 16 : 0);
						int degPerTick = Math.max(1, (effectiveDegRpm * 3) / 10);
						int rotDeg = pd.getInt("rot_deg") + (effectiveDegRpm > 0 ? degPerTick : 0);
						boolean crossedSyncAngle = false;
						if (rotDeg >= syncDeg) {
							rotDeg -= syncDeg;
							crossedSyncAngle = true;
						}
						pd.putInt("rot_deg", rotDeg);
						pd.putBoolean("rot_crossed", crossedSyncAngle);
						// stepped ramp
						int rampDir = 0;
						if (!hold) {
							int diff = targetRpm - currentRpm;
							boolean cooldownReady = (gameTime - lastStepTick) >= minStepTicks;
							boolean canStepThisTick = cooldownReady && (crossedSyncAngle || (active && currentRpm == 0));
							if (canStepThisTick && diff != 0) {
								if (diff > 0) {
									currentRpm = Math.min(targetRpm, currentRpm + Math.min(diff, stepUp));
									rampDir = 1;
								} else {
									currentRpm = Math.max(0, currentRpm - Math.min(-diff, stepDown));
									rampDir = -1;
								}
								pd.putLong("last_step_tick", gameTime);
							}
							pd.putInt("next_rpm", currentRpm);
						}
						pd.putInt("ramp_dir", rampDir);
						pd.putInt("capacity", pd.getInt("target_capacity"));
						be.setChanged();
					}
				}
				// turbine_hum: callable. Dependencies: world, x, y, z.
				// Original logic: only the chain head plays; two staggered layers retrigger on a fixed interval;
				// pitch follows RPM, volume fades in over cfg_fade_rpm, overspeed adds loudness.
				//
				// Inputs:
				// next_rpm int commanded RPM (drives pitch and volume)
				// hum_mute bool true = timers keep running but nothing plays (dead network, tripped, and so on)
				// overspeed bool louder, up to 1.5x at cfg_runaway_max_rpm
				// cfg_* sound name, interval, fade, pitch low/span/step, stagger layer, target and max rpm
				// State:
				// sound_timer, sound_timer2 (scaled by 1000)
				if (!world.isClientSide() && world instanceof net.minecraft.server.level.ServerLevel serverLevel) {
					BlockPos pos = BlockPos.containing(x, y, z);
					BlockEntity be = world.getBlockEntity(pos);
					if (be != null) {
						net.minecraft.nbt.CompoundTag pd = be.getPersistentData();
						if (!pd.getBoolean("chain_head")) {
							// followers never hum, and keep their timers cleared
							pd.putInt("sound_timer", 0);
							pd.remove("sound_timer2");
						} else {
							int currentRpm = pd.getInt("next_rpm");
							boolean stagger = pd.getBoolean("cfg_stagger_layer");
							boolean overspeed = pd.getBoolean("overspeed");
							boolean mute = pd.getBoolean("hum_mute");
							int targetRpmCfg = pd.getInt("cfg_target_rpm");
							int maxRpmCfg = pd.getInt("cfg_runaway_max_rpm");
							// pitch
							int clampedRpm = Math.max(0, Math.min(maxRpmCfg, currentRpm));
							int rawPitchPermille = pd.getInt("cfg_pitch_low_permille") + (int) (((long) clampedRpm * pd.getInt("cfg_pitch_span_permille")) / Math.max(1, targetRpmCfg));
							int pitchStep = Math.max(1, pd.getInt("cfg_pitch_step_permille"));
							int pitchPermille = (rawPitchPermille / pitchStep) * pitchStep;
							pitchPermille = Math.max(500, Math.min(2000, pitchPermille));
							// timers
							int intervalScaled = pd.getInt("cfg_sound_interval") * 1000;
							int fires = 0;
							int soundTimer = pd.getInt("sound_timer") + 1000;
							if (soundTimer >= intervalScaled) {
								soundTimer -= intervalScaled;
								fires++;
							}
							pd.putInt("sound_timer", soundTimer);
							if (stagger) {
								int soundTimer2 = (pd.contains("sound_timer2") ? pd.getInt("sound_timer2") : intervalScaled / 2) + 1000;
								if (soundTimer2 >= intervalScaled) {
									soundTimer2 -= intervalScaled;
									fires++;
								}
								pd.putInt("sound_timer2", soundTimer2);
							}
							// play
							if (fires > 0 && currentRpm > 1 && !mute) {
								net.minecraft.resources.ResourceLocation rl = net.minecraft.resources.ResourceLocation.parse(pd.getString("cfg_sound_name"));
								java.util.Optional<net.minecraft.sounds.SoundEvent> snd = net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getOptional(rl);
								if (snd.isPresent()) {
									int volPercent = Math.min(100, (currentRpm * 100) / Math.max(1, pd.getInt("cfg_fade_rpm")));
									float vol = (volPercent * (stagger ? 60 : 85)) / 10000.0f;
									if (overspeed) {
										int over = Math.min(1000, ((currentRpm - targetRpmCfg) * 1000) / Math.max(1, maxRpmCfg - targetRpmCfg));
										vol *= 1.0f + (over / 2000.0f);
									}
									float pitchFloat = pitchPermille / 1000.0f;
									for (int k = 0; k < fires; k++) {
										serverLevel.playSound(null, pos, snd.get(), net.minecraft.sounds.SoundSource.BLOCKS, vol, pitchFloat);
									}
								} else if (!pd.getBoolean("snd_warn")) {
									System.out.println("turbine sound not found: " + pd.getString("cfg_sound_name"));
									pd.putBoolean("snd_warn", true);
								}
							}
						}
						be.setChanged();
					}
				}
			}
			if ((world.getBlockEntity(new BlockPos((int) x, (int) y, (int) z)) instanceof CustomKineticBlockEntity genSpeedBe ? genSpeedBe.getGeneratedSpeed() : 0) > 240 && getBlockNBTLogic(world, BlockPos.containing(x, y, z), "runaway") == false
					&& getBlockNBTNumber(world, BlockPos.containing(x, y, z), "load_peak") > 1000 && getBlockNBTNumber(world, BlockPos.containing(x, y, z), "net_stress") <= 0.5 * getBlockNBTNumber(world, BlockPos.containing(x, y, z), "load_peak")
					&& getBlockNBTLogic(world, BlockPos.containing(x, y, z), "chain_head") == true) {
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						_blockEntity.getPersistentData().putBoolean("runaway", true);
						_blockEntity.getPersistentData().putDouble("counter", 0);
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
				IndustryCubedMod.queueServerWork(150, () -> {
					for (int _i1 = 0; _i1 < 1; _i1++) {
						if (world instanceof Level _level && !_level.isClientSide())
							_level.explode(null, x, y, z, (float) ((getBlockNBTNumber(world, BlockPos.containing(x, y, z), "net_capacity") / 1000000.5) * Math.E), Level.ExplosionInteraction.BLOCK);
					}
				});
			}
		}
	}

	private static double getBlockNBTNumber(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getDouble(tag);
		return -1;
	}

	private static boolean getBlockNBTLogic(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getBoolean(tag);
		return false;
	}
}