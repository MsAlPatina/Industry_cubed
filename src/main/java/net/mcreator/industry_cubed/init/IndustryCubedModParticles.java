/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.industry_cubed.init;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.industry_cubed.client.particle.InvisibleParticle;

@EventBusSubscriber(Dist.CLIENT)
public class IndustryCubedModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(IndustryCubedModParticleTypes.INVISIBLE.get(), InvisibleParticle::provider);
	}
}