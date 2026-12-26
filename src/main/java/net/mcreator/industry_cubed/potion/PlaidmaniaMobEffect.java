package net.mcreator.industry_cubed.potion;

import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientMobEffectExtensions;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.industry_cubed.procedures.PlaidmaniaEffectStartedappliedProcedure;
import net.mcreator.industry_cubed.init.IndustryCubedModParticleTypes;
import net.mcreator.industry_cubed.init.IndustryCubedModMobEffects;
import net.mcreator.industry_cubed.init.IndustryCubedModAttributes;
import net.mcreator.industry_cubed.IndustryCubedMod;

@EventBusSubscriber
public class PlaidmaniaMobEffect extends MobEffect {
	public PlaidmaniaMobEffect() {
		super(MobEffectCategory.HARMFUL, -65536);
		this.withSoundOnAdded(BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.wool.step")));
		this.addAttributeModifier(IndustryCubedModAttributes.PLAIDAT, ResourceLocation.fromNamespaceAndPath(IndustryCubedMod.MODID, "effect.plaidmania_0"), 1, AttributeModifier.Operation.ADD_VALUE);
	}

	@Override
	public ParticleOptions createParticleOptions(MobEffectInstance mobEffectInstance) {
		return (SimpleParticleType) (IndustryCubedModParticleTypes.INVISIBLE.get());
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		PlaidmaniaEffectStartedappliedProcedure.execute(entity);
	}

	@SubscribeEvent
	public static void registerMobEffectExtensions(RegisterClientExtensionsEvent event) {
		event.registerMobEffect(new IClientMobEffectExtensions() {
			@Override
			public boolean isVisibleInInventory(MobEffectInstance effect) {
				return false;
			}

			@Override
			public boolean renderInventoryText(MobEffectInstance instance, EffectRenderingInventoryScreen<?> screen, GuiGraphics guiGraphics, int x, int y, int blitOffset) {
				return false;
			}

			@Override
			public boolean isVisibleInGui(MobEffectInstance effect) {
				return false;
			}
		}, IndustryCubedModMobEffects.PLAIDMANIA.get());
	}
}