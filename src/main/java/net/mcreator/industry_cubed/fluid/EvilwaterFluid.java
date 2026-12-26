package net.mcreator.industry_cubed.fluid;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

import net.mcreator.industry_cubed.init.IndustryCubedModItems;
import net.mcreator.industry_cubed.init.IndustryCubedModFluids;
import net.mcreator.industry_cubed.init.IndustryCubedModFluidTypes;
import net.mcreator.industry_cubed.init.IndustryCubedModBlocks;

public abstract class EvilwaterFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> IndustryCubedModFluidTypes.EVILWATER_TYPE.get(), () -> IndustryCubedModFluids.EVILWATER.get(),
			() -> IndustryCubedModFluids.FLOWING_EVILWATER.get()).explosionResistance(100f).tickRate(1).levelDecreasePerBlock(8).slopeFindDistance(1).bucket(() -> IndustryCubedModItems.EVILWATER_BUCKET.get())
			.block(() -> (LiquidBlock) IndustryCubedModBlocks.EVILWATER.get());

	private EvilwaterFluid() {
		super(PROPERTIES);
	}

	public static class Source extends EvilwaterFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends EvilwaterFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}