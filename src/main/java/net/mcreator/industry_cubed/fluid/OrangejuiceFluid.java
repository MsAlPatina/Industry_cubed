package net.mcreator.industry_cubed.fluid;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ParticleOptions;

import net.mcreator.industry_cubed.init.IndustryCubedModItems;
import net.mcreator.industry_cubed.init.IndustryCubedModFluids;
import net.mcreator.industry_cubed.init.IndustryCubedModFluidTypes;
import net.mcreator.industry_cubed.init.IndustryCubedModBlocks;

public abstract class OrangejuiceFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> IndustryCubedModFluidTypes.ORANGEJUICE_TYPE.get(), () -> IndustryCubedModFluids.ORANGEJUICE.get(),
			() -> IndustryCubedModFluids.FLOWING_ORANGEJUICE.get()).explosionResistance(100f).bucket(() -> IndustryCubedModItems.ORANGEJUICE_BUCKET.get()).block(() -> (LiquidBlock) IndustryCubedModBlocks.ORANGEJUICE.get());

	private OrangejuiceFluid() {
		super(PROPERTIES);
	}

	@Override
	public ParticleOptions getDripParticle() {
		return ParticleTypes.DRIPPING_HONEY;
	}

	public static class Source extends OrangejuiceFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends OrangejuiceFluid {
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