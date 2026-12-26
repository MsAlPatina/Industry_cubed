package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.industry_cubed.IndustryCubedMod;

public class DrainOnTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		IndustryCubedMod.queueServerWork(2, () -> {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
		});
	}
}