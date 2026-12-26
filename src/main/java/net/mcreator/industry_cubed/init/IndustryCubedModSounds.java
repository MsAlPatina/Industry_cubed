/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.industry_cubed.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.industry_cubed.IndustryCubedMod;

public class IndustryCubedModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, IndustryCubedMod.MODID);
	public static final DeferredHolder<SoundEvent, SoundEvent> WOO = REGISTRY.register("woo", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("industry_cubed", "woo")));
}