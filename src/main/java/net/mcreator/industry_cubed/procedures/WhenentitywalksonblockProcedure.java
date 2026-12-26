package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.core.BlockPos;

public class WhenentitywalksonblockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double sat = 0;
		double f = 0;
		sat = getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "saturation") instanceof IntegerProperty _getip1 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getip1) : -1;
		f = 1 + 0.5 * (Mth.clamp(sat - 8, 0, 23) / 23);
		entity.setDeltaMovement(new Vec3((entity.getDeltaMovement().x() * f), (entity.getDeltaMovement().y()), (entity.getDeltaMovement().z() * f)));
	}

	private static Property<?> getPropertyByName(BlockState state, String name) {
		for (Property<?> property : state.getProperties()) {
			if (property.getName().equals(name)) {
				return property;
			}
		}
		return null;
	}
}