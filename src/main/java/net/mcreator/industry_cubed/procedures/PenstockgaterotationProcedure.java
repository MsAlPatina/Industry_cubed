package net.mcreator.industry_cubed.procedures;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.industry_cubed.init.IndustryCubedModBlocks;

import javax.annotation.Nullable;

import com.xenrao.mcreate.events.KineticTickEvent;

@EventBusSubscriber
public class PenstockgaterotationProcedure {
	@SubscribeEvent
	public static void onEventTriggered(KineticTickEvent event) {
		execute(event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ());
	}

	public static void execute(LevelAccessor world, double x, double y, double z) {
		execute(null, world, x, y, z);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == IndustryCubedModBlocks.CK_BPENSTOCKGATE.get()) {
			{
				net.minecraft.core.BlockPos pos = net.minecraft.core.BlockPos.containing(x, y, z);
				net.minecraft.world.level.block.entity.BlockEntity be = world.getBlockEntity(pos);
				if (be instanceof com.simibubi.create.content.kinetics.base.KineticBlockEntity kbe) {
					net.minecraft.nbt.CompoundTag pd = be.getPersistentData();
					// Config defaults (written only if absent)
					if (!pd.contains("cfg_gate_prop"))
						pd.putString("cfg_gate_prop", "penstock_gate");
					if (!pd.contains("cfg_gate_min"))
						pd.putDouble("cfg_gate_min", 1.0);
					if (!pd.contains("cfg_gate_max"))
						pd.putDouble("cfg_gate_max", 16.0);
					if (!pd.contains("cfg_gate_stages"))
						pd.putDouble("cfg_gate_stages", 3.0);
					if (!pd.contains("cfg_gate_total_deg"))
						pd.putDouble("cfg_gate_total_deg", 180.0); // 180 deg = full open/close travel
					if (!pd.contains("cfg_gate_rpm_scale"))
						pd.putDouble("cfg_gate_rpm_scale", 1.0); // higher = faster state shifts per RPM
					if (!pd.contains("cfg_gate_invert"))
						pd.putBoolean("cfg_gate_invert", false);
					String propName = pd.getString("cfg_gate_prop");
					int minState = Math.max(1, (int) pd.getDouble("cfg_gate_min")); // 1 (no 0 state)
					int maxState = (int) pd.getDouble("cfg_gate_max"); // 16
					int stages = Math.max(1, (int) pd.getDouble("cfg_gate_stages")); // 3
					int statesPerStage = (maxState - minState) + 1; // 16 states (16 down to 1)
					int slotSteps = statesPerStage + 1; // +1 for AIR removal step = 17
					int totalMax = slotSteps * stages; // 51
					double totalDegTravel = Math.max(1.0, pd.getDouble("cfg_gate_total_deg")); // 180.0
					double degPerStep = totalDegTravel / totalMax; // ~3.529 deg per step
					double rpmScale = Math.max(0.01, pd.getDouble("cfg_gate_rpm_scale"));
					boolean invert = pd.getBoolean("cfg_gate_invert");
					net.minecraft.world.level.block.state.BlockState bs = world.getBlockState(pos);
					int stateNow = -1;
					for (net.minecraft.world.level.block.state.properties.Property<?> prop : bs.getProperties()) {
						if (prop.getName().equals(propName) && prop instanceof net.minecraft.world.level.block.state.properties.IntegerProperty ip) {
							stateNow = bs.getValue(ip);
							break;
						}
					}
					if (!pd.getBoolean("gate_init")) {
						int startTotal = stateNow >= minState ? net.minecraft.util.Mth.clamp(maxState - stateNow, 0, totalMax) : 0;
						pd.putDouble("gate_total_pos", startTotal);
						pd.putDouble("gate_pos", maxState);
						pd.putDouble("gate_stage", 0.0);
						pd.putDouble("gate_deg", 0.0);
						pd.putDouble("gate_turns", 0.0);
						pd.putBoolean("gate_init", true);
					}
					float speed = kbe.getSpeed(); // signed RPM-based kinetic speed
					// Degrees rotated this tick scales directly with RPM (20 ticks/sec)
					double deltaDeg = kbe.isOverStressed() ? 0.0 : ((speed * 6.0 / 20.0) * rpmScale);
					if (invert) {
						deltaDeg = -deltaDeg;
					}
					double gateDeg = pd.getDouble("gate_deg") + deltaDeg;
					int totalPos = (int) pd.getDouble("gate_total_pos");
					while (gateDeg >= degPerStep && totalPos < totalMax) {
						gateDeg -= degPerStep;
						totalPos++;
					}
					while (gateDeg <= -degPerStep && totalPos > 0) {
						gateDeg += degPerStep;
						totalPos--;
					}
					if (totalPos >= totalMax && gateDeg > 0.0)
						gateDeg = 0.0;
					if (totalPos <= 0 && gateDeg < 0.0)
						gateDeg = 0.0;
					totalPos = net.minecraft.util.Mth.clamp(totalPos, 0, totalMax);
					// Per-stage state:
					// -1 = AIR (removed)
					// 1..16 = block state value (16 -> 1 when opening, 1 -> 16 when closing)
					final int curTotalPos = totalPos;
					java.util.function.IntUnaryOperator stageState = (stageIndex) -> {
						int start = stageIndex * slotSteps;
						int local = curTotalPos - start;
						if (local <= 0)
							return maxState; // 16
						if (local < statesPerStage)
							return maxState - local; // 15 -> 1
						return -1; // AIR
					};
					int sA = stageState.applyAsInt(0); // bottom (y - 3)
					int sB = stageState.applyAsInt(1); // middle (y - 2)
					int sC = stageState.applyAsInt(2); // top (y - 1)
					int activeStage = Math.min(stages, (totalPos / slotSteps) + 1);
					int activePos = activeStage == 1 ? sA : (activeStage == 2 ? sB : sC);
					pd.putDouble("gate_speed", speed);
					pd.putDouble("gate_theoretical", kbe.getTheoreticalSpeed());
					pd.putDouble("gate_dir", Float.compare(speed, 0.0f));
					pd.putBoolean("gate_overstressed", kbe.isOverStressed());
					pd.putBoolean("gate_has_network", kbe.hasNetwork());
					pd.putDouble("game_time", world.getLevelData().getGameTime());
					pd.putDouble("gate_state_now", stateNow);
					pd.putDouble("gate_total_pos", totalPos);
					pd.putDouble("gate_stage", activeStage);
					pd.putDouble("gate_pos", Math.max(minState, activePos));
					pd.putDouble("gate_stage_1", sA);
					pd.putDouble("gate_stage_2", sB);
					pd.putDouble("gate_stage_3", sC);
					pd.putDouble("gate_deg", gateDeg);
					pd.putDouble("gate_turns", (totalPos * degPerStep + gateDeg) / 360.0);
					be.setChanged();
					final net.minecraft.world.level.block.state.BlockState gateTemplate = IndustryCubedModBlocks.PENSTOCKGATE.get().defaultBlockState();
					java.util.function.BiConsumer<net.minecraft.core.BlockPos, Integer> applyGateSlot = (targetPos, value) -> {
						net.minecraft.world.level.block.state.BlockState targetState = world.getBlockState(targetPos);
						if (value < 0) {
							if (!targetState.isAir()) {
								world.setBlock(targetPos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
							}
							return;
						}
						int safeValue = net.minecraft.util.Mth.clamp(value, minState, maxState);
						net.minecraft.world.level.block.state.BlockState baseState = (targetState.isAir() || targetState.getBlock() != gateTemplate.getBlock()) ? gateTemplate : targetState;
						if (baseState.getBlock().getStateDefinition().getProperty(propName) instanceof net.minecraft.world.level.block.state.properties.IntegerProperty intProp && intProp.getPossibleValues().contains(safeValue)) {
							net.minecraft.world.level.block.state.BlockState nextState = baseState.setValue(intProp, safeValue);
							if (!world.getBlockState(targetPos).equals(nextState)) {
								world.setBlock(targetPos, nextState, 3);
							}
						}
					};
					applyGateSlot.accept(pos.below(3), sA);
					applyGateSlot.accept(pos.below(2), sB);
					applyGateSlot.accept(pos.below(1), sC);
					if (world instanceof net.minecraft.world.level.Level level) {
						level.sendBlockUpdated(pos, bs, bs, 3);
					}
				}
			}
		}
	}
}