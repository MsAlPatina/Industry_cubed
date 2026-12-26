package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

public class SigntestProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		com.mcwwpg.labelsign.LabelSignApi.give(entity, "notice");
		com.mcwwpg.labelsign.LabelSignApi.setLine(world, x, y, z, 0, "Hello");
	}
}