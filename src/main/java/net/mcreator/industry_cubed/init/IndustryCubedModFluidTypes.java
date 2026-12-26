/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.industry_cubed.init;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.FluidType;

import net.mcreator.industry_cubed.fluid.types.OrangejuiceFluidType;
import net.mcreator.industry_cubed.fluid.types.LiquidplaidFluidType;
import net.mcreator.industry_cubed.fluid.types.EvilwaterFluidType;
import net.mcreator.industry_cubed.IndustryCubedMod;

public class IndustryCubedModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, IndustryCubedMod.MODID);
	public static final DeferredHolder<FluidType, FluidType> EVILWATER_TYPE = REGISTRY.register("evilwater", EvilwaterFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> LIQUIDPLAID_TYPE = REGISTRY.register("liquidplaid", LiquidplaidFluidType::new);
	public static final DeferredHolder<FluidType, FluidType> ORANGEJUICE_TYPE = REGISTRY.register("orangejuice", OrangejuiceFluidType::new);
}