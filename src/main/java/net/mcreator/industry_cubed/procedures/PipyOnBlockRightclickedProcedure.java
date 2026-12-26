package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

public class PipyOnBlockRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof Level _level0 && _level0.hasNeighborSignal(BlockPos.containing(x, y - 1, z))) {
			com.verid.fcbridge.FlowCraftBridge.outflow(world, x, y, z, Direction.NORTH, 0.05, 8, 4);
		}
	}
}