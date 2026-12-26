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

public abstract class LiquidplaidFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> IndustryCubedModFluidTypes.LIQUIDPLAID_TYPE.get(), () -> IndustryCubedModFluids.LIQUIDPLAID.get(),
			() -> IndustryCubedModFluids.FLOWING_LIQUIDPLAID.get()).explosionResistance(100f).tickRate(1).bucket(() -> IndustryCubedModItems.LIQUIDPLAID_BUCKET.get()).block(() -> (LiquidBlock) IndustryCubedModBlocks.LIQUIDPLAID.get());

	private LiquidplaidFluid() {
		super(PROPERTIES);
	}

	public static class Source extends LiquidplaidFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends LiquidplaidFluid {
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