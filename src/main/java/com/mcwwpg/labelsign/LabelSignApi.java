package com.mcwwpg.labelsign;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

/** Entry points for the procedure blocks. Server side only; client calls are ignored. */
public final class LabelSignApi {
	private LabelSignApi() {
	}

	private static LabelSignBlockEntity sign(LevelAccessor world, double x, double y, double z) {
		if (world == null || world.isClientSide())
			return null;
		return world.getBlockEntity(BlockPos.containing(x, y, z)) instanceof LabelSignBlockEntity s ? s : null;
	}

	public static void setLine(LevelAccessor world, double x, double y, double z, double line, String text) {
		LabelSignBlockEntity s = sign(world, x, y, z);
		if (s != null)
			s.setLine((int) line, text);
	}

	public static void setTemplate(LevelAccessor world, double x, double y, double z, String template) {
		LabelSignBlockEntity s = sign(world, x, y, z);
		if (s != null)
			s.setTemplate(template);
	}

	public static String getLine(LevelAccessor world, double x, double y, double z, double line) {
		if (world == null)
			return "";
		return world.getBlockEntity(BlockPos.containing(x, y, z)) instanceof LabelSignBlockEntity s ? s.getLine((int) line) : "";
	}

	public static void give(Entity entity, String template) {
		if (entity instanceof Player player && !player.level().isClientSide()) {
			ItemStack stack = LabelSigns.stack(template);
			if (!player.getInventory().add(stack))
				player.drop(stack, false);
		}
	}
}