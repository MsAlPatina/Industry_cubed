package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.industry_cubed.init.IndustryCubedModBlocks;

public class OrangejuiceentityNaturalEntitySpawningConditionProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == IndustryCubedModBlocks.ORANGEJUICE.get()) {
			return true;
		}
		return true;
	}
}