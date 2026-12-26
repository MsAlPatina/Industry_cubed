package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.level.LevelAccessor;

public class SeedOnTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		com.drainwave.bridge.DrainWave.start(world, x, y, z, 256, 0, 0, 5, "industry_cubed:fluidactor", "industry_cubed:drain");
	}
}