/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.industry_cubed.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.industry_cubed.client.renderer.OrangejuiceentityRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class IndustryCubedModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(IndustryCubedModEntities.ORANGEJUICEENTITY.get(), OrangejuiceentityRenderer::new);
	}
}