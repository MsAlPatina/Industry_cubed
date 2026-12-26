/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.industry_cubed.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import net.mcreator.industry_cubed.IndustryCubedMod;

public class IndustryCubedModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, IndustryCubedMod.MODID);
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> INVISIBLE = REGISTRY.register("invisible", () -> new SimpleParticleType(false));
}