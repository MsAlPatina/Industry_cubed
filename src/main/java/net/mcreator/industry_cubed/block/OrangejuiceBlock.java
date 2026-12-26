package net.mcreator.industry_cubed.block;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.Level;
import net.minecraft.util.RandomSource;
import net.minecraft.core.BlockPos;

import net.mcreator.industry_cubed.procedures.OrangejuiceentityNaturalEntitySpawningConditionProcedure;
import net.mcreator.industry_cubed.init.IndustryCubedModFluids;

public class OrangejuiceBlock extends LiquidBlock {
	public OrangejuiceBlock() {
		super(IndustryCubedModFluids.ORANGEJUICE.get(), BlockBehaviour.Properties.of().mapColor(MapColor.WATER).strength(100f).noCollission().noLootTable().liquid().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY).replaceable());
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void animateTick(BlockState blockstate, Level world, BlockPos pos, RandomSource random) {
		super.animateTick(blockstate, world, pos, random);
		OrangejuiceentityNaturalEntitySpawningConditionProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
	}
}