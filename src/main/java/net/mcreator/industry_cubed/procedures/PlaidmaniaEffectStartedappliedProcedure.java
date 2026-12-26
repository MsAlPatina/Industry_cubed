package net.mcreator.industry_cubed.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.industry_cubed.network.IndustryCubedModVariables;
import net.mcreator.industry_cubed.init.IndustryCubedModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class PlaidmaniaEffectStartedappliedProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		double milk_attempts = 0;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(IndustryCubedModMobEffects.PLAIDMANIA)) {
			{
				IndustryCubedModVariables.PlayerVariables _vars = entity.getData(IndustryCubedModVariables.PLAYER_VARIABLES);
				_vars.plaid = entity.getData(IndustryCubedModVariables.PLAYER_VARIABLES).plaid + 0.0125 / 480;
				_vars.markSyncDirty();
			}
		} else if ((entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(IndustryCubedModMobEffects.PLAIDMANIA)) == false) {
			{
				IndustryCubedModVariables.PlayerVariables _vars = entity.getData(IndustryCubedModVariables.PLAYER_VARIABLES);
				_vars.plaid = 0;
				_vars.markSyncDirty();
			}
		}
	}
}