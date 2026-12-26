/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.industry_cubed.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

import net.mcreator.industry_cubed.fluid.OrangejuiceFluid;
import net.mcreator.industry_cubed.fluid.LiquidplaidFluid;
import net.mcreator.industry_cubed.fluid.EvilwaterFluid;
import net.mcreator.industry_cubed.IndustryCubedMod;

public class IndustryCubedModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, IndustryCubedMod.MODID);
	public static final DeferredHolder<Fluid, FlowingFluid> EVILWATER = REGISTRY.register("evilwater", EvilwaterFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_EVILWATER = REGISTRY.register("flowing_evilwater", EvilwaterFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> LIQUIDPLAID = REGISTRY.register("liquidplaid", LiquidplaidFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_LIQUIDPLAID = REGISTRY.register("flowing_liquidplaid", LiquidplaidFluid.Flowing::new);
	public static final DeferredHolder<Fluid, FlowingFluid> ORANGEJUICE = REGISTRY.register("orangejuice", OrangejuiceFluid.Source::new);
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_ORANGEJUICE = REGISTRY.register("flowing_orangejuice", OrangejuiceFluid.Flowing::new);

	@EventBusSubscriber(Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(EVILWATER.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_EVILWATER.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(LIQUIDPLAID.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_LIQUIDPLAID.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(ORANGEJUICE.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_ORANGEJUICE.get(), RenderType.translucent());
		}
	}
}