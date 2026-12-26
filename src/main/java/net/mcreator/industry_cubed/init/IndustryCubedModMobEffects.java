/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.industry_cubed.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.industry_cubed.potion.PlaidmaniaMobEffect;
import net.mcreator.industry_cubed.IndustryCubedMod;

public class IndustryCubedModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, IndustryCubedMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> PLAIDMANIA = REGISTRY.register("plaidmania", PlaidmaniaMobEffect::new);
}