package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.Mth;
import net.minecraft.core.BlockPos;

public class ConcretesaturationProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double maxneighbor = 0;
		double sat = 0;
		double wetChance = 0;
		boolean exposed = false;
		sat = getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "saturation") instanceof IntegerProperty _getip1 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getip1) : -1;
		maxneighbor = 0;
		maxneighbor = Mth.clamp(getPropertyByName((world.getBlockState(BlockPos.containing(x + 1, y, z))), "saturation") instanceof IntegerProperty _getip3 ? (world.getBlockState(BlockPos.containing(x + 1, y, z))).getValue(_getip3) : -1, maxneighbor,
				34);
		maxneighbor = Mth.clamp(getPropertyByName((world.getBlockState(BlockPos.containing(x - 1, y, z))), "saturation") instanceof IntegerProperty _getip6 ? (world.getBlockState(BlockPos.containing(x - 1, y, z))).getValue(_getip6) : -1, maxneighbor,
				34);
		maxneighbor = Mth.clamp(getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z + 1))), "saturation") instanceof IntegerProperty _getip9 ? (world.getBlockState(BlockPos.containing(x, y, z + 1))).getValue(_getip9) : -1, maxneighbor,
				34);
		maxneighbor = Mth.clamp(getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z - 1))), "saturation") instanceof IntegerProperty _getip12 ? (world.getBlockState(BlockPos.containing(x, y, z - 1))).getValue(_getip12) : -1,
				maxneighbor, 34);
		maxneighbor = Mth.clamp(1 + (getPropertyByName((world.getBlockState(BlockPos.containing(x, y + 3, z))), "saturation") instanceof IntegerProperty _getip15 ? (world.getBlockState(BlockPos.containing(x, y + 3, z))).getValue(_getip15) : -1),
				maxneighbor, 34);
		maxneighbor = Mth.clamp(getPropertyByName((world.getBlockState(BlockPos.containing(x, y - 1, z))), "saturation") instanceof IntegerProperty _getip18 ? (world.getBlockState(BlockPos.containing(x, y - 1, z))).getValue(_getip18) : -1,
				maxneighbor, 34);
		exposed = false;
		wetChance = 0;
		if (world.getLevelData().isRaining() && world.canSeeSkyFromBelowWater(BlockPos.containing(x, y + 1, z))) {
			exposed = true;
			wetChance = 0.15;
		}
		if (!((world.getFluidState(BlockPos.containing(x + 1, y, z)).createLegacyBlock()).getBlock() == Blocks.AIR || (world.getFluidState(BlockPos.containing(x + 1, y, z)).createLegacyBlock()).getBlock() == Blocks.VOID_AIR
				|| (world.getFluidState(BlockPos.containing(x + 1, y, z)).createLegacyBlock()).getBlock() == Blocks.CAVE_AIR || (world.getFluidState(BlockPos.containing(x + 1, y, z)).createLegacyBlock()).getBlock() == Blocks.LAVA)) {
			exposed = true;
			wetChance = 0.25;
		}
		if (!((world.getFluidState(BlockPos.containing(x - 1, y, z)).createLegacyBlock()).getBlock() == Blocks.AIR || (world.getFluidState(BlockPos.containing(x - 1, y, z)).createLegacyBlock()).getBlock() == Blocks.VOID_AIR
				|| (world.getFluidState(BlockPos.containing(x - 1, y, z)).createLegacyBlock()).getBlock() == Blocks.CAVE_AIR || (world.getFluidState(BlockPos.containing(x - 1, y, z)).createLegacyBlock()).getBlock() == Blocks.LAVA)) {
			exposed = true;
			wetChance = 0.25;
		}
		if (!((world.getFluidState(BlockPos.containing(x, y, z + 1)).createLegacyBlock()).getBlock() == Blocks.AIR || (world.getFluidState(BlockPos.containing(x, y, z + 1)).createLegacyBlock()).getBlock() == Blocks.VOID_AIR
				|| (world.getFluidState(BlockPos.containing(x, y, z + 1)).createLegacyBlock()).getBlock() == Blocks.CAVE_AIR || (world.getFluidState(BlockPos.containing(x, y, z + 1)).createLegacyBlock()).getBlock() == Blocks.LAVA)) {
			exposed = true;
			wetChance = 0.25;
		}
		if (!((world.getFluidState(BlockPos.containing(x, y, z - 1)).createLegacyBlock()).getBlock() == Blocks.AIR || (world.getFluidState(BlockPos.containing(x, y, z - 1)).createLegacyBlock()).getBlock() == Blocks.VOID_AIR
				|| (world.getFluidState(BlockPos.containing(x, y, z - 1)).createLegacyBlock()).getBlock() == Blocks.CAVE_AIR || (world.getFluidState(BlockPos.containing(x, y, z - 1)).createLegacyBlock()).getBlock() == Blocks.LAVA)) {
			exposed = true;
			wetChance = 0.25;
		}
		if (!((world.getFluidState(BlockPos.containing(x, y + 1, z)).createLegacyBlock()).getBlock() == Blocks.AIR || (world.getFluidState(BlockPos.containing(x, y + 1, z)).createLegacyBlock()).getBlock() == Blocks.VOID_AIR
				|| (world.getFluidState(BlockPos.containing(x, y + 1, z)).createLegacyBlock()).getBlock() == Blocks.CAVE_AIR || (world.getFluidState(BlockPos.containing(x, y + 1, z)).createLegacyBlock()).getBlock() == Blocks.LAVA)) {
			exposed = true;
			wetChance = 0.25;
		}
		if (exposed == true) {
			if (sat < 31 && Math.random() < wetChance) {
				{
					int _value = (int) (sat + 1);
					BlockPos _pos = BlockPos.containing(x, y, z);
					BlockState _bs = world.getBlockState(_pos);
					if (_bs.getBlock().getStateDefinition().getProperty("saturation") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
						world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
				}
			}
		} else if (maxneighbor >= sat + 2) {
			if (Math.random() < 0.1) {
				{
					int _value = (int) (sat + 1);
					BlockPos _pos = BlockPos.containing(x, y, z);
					BlockState _bs = world.getBlockState(_pos);
					if (_bs.getBlock().getStateDefinition().getProperty("saturation") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
						world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
				}
			}
		} else {
			if (sat > 0 && Math.random() < 0.08) {
				{
					int _value = (int) (sat - 1);
					BlockPos _pos = BlockPos.containing(x, y, z);
					BlockState _bs = world.getBlockState(_pos);
					if (_bs.getBlock().getStateDefinition().getProperty("saturation") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
						world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
				}
			}
		}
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