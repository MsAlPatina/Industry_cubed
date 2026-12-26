package net.mcreator.industry_cubed.procedures;

import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

import net.mcreator.industry_cubed.network.IndustryCubedModVariables;
import net.mcreator.industry_cubed.init.IndustryCubedModMobEffects;
import net.mcreator.industry_cubed.client.RenderUtils;

import javax.annotation.Nullable;

@EventBusSubscriber(Dist.CLIENT)
public class PlaidmanialogicProcedure {
	@SubscribeEvent
	public static void onSkyRendered(RenderLevelStageEvent event) {
		Minecraft mc = Minecraft.getInstance();
		if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_SKY)
			execute(event, mc.player, event);
	}

	public static void execute(Entity entity, RenderLevelStageEvent skyRenderEvent) {
		execute(null, entity, skyRenderEvent);
	}

	private static void execute(@Nullable Event event, Entity entity, RenderLevelStageEvent skyRenderEvent) {
		if (entity == null || skyRenderEvent == null)
			return;
		double var = 0;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(IndustryCubedModMobEffects.PLAIDMANIA)) {
			RenderUtils.renderCustomSkybox(skyRenderEvent, ResourceLocation.parse("the_mod_of_all_time:textures/sky/texture.png"), 0x9f0000, Math.min((float) entity.getData(IndustryCubedModVariables.PLAYER_VARIABLES).plaid, 1));
			RenderUtils.renderCustomSun(skyRenderEvent, ResourceLocation.parse("the_mod_of_all_time:textures/plaid.png"));
		} else if ((entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(IndustryCubedModMobEffects.PLAIDMANIA)) == false) {
			var = 0;
		}
	}
}