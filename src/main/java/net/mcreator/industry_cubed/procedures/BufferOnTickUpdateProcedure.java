package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class BufferOnTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == (world.getBlockState(BlockPos.containing(x, y, z))).getBlock()) {
			if (!world.isClientSide()) {
				BlockPos pos = BlockPos.containing(x, y, z);
				BlockEntity be = world.getBlockEntity(pos);
				if (be != null) {
					net.minecraft.nbt.CompoundTag tag = be.getPersistentData();
					final int MAX_STACK = 14;
					final double TRUE_PRESSURE_MULT = 147.0;
					boolean dualMode = tag.getBoolean("dual_mode");
					// In single-buffer mode, check if another buffer in the 3x3x3 neighborhood is already active
					boolean secondaryBlocked = false;
					if (!dualMode) {
						for (int dx = -1; dx <= 1 && !secondaryBlocked; dx++) {
							for (int dy = -1; dy <= 1 && !secondaryBlocked; dy++) {
								for (int dz = -1; dz <= 1; dz++) {
									if (dx == 0 && dy == 0 && dz == 0)
										continue;
									BlockPos neighborPos = pos.offset(dx, dy, dz);
									BlockEntity nBe = world.getBlockEntity(neighborPos);
									if (nBe != null && nBe.getPersistentData().getBoolean("signal_active")) {
										// Prefer consistent ordering so only one buffer stays active
										if (neighborPos.asLong() < pos.asLong()) {
											secondaryBlocked = true;
											break;
										}
									}
								}
							}
						}
					}
					// Read the strongest "pressure" (count of network additions) on the six adjacent block entities
					int pressureIn = 0;
					if (!secondaryBlocked) {
						for (net.minecraft.core.Direction dir : net.minecraft.core.Direction.values()) {
							BlockEntity adjBe = world.getBlockEntity(pos.relative(dir));
							if (adjBe != null) {
								int avail = adjBe.getPersistentData().getInt("pressure");
								if (avail > pressureIn) {
									pressureIn = Math.min(MAX_STACK, avail);
								}
							}
						}
					}
					boolean active = pressureIn > 0;
					double pressureReal = active ? pressureIn * TRUE_PRESSURE_MULT : 0.0;
					boolean changed = tag.getInt("pressure_in") != pressureIn || tag.getBoolean("signal_active") != active;
					tag.putInt("pressure_in", pressureIn);
					tag.putDouble("pressure_in_real", pressureReal);
					tag.putBoolean("signal_active", active);
					if (changed)
						be.setChanged();
				}
			}
		}
	}
}