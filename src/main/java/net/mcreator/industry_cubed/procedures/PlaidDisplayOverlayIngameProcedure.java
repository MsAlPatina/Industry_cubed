package net.mcreator.industry_cubed.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.industry_cubed.network.IndustryCubedModVariables;
import net.mcreator.industry_cubed.init.IndustryCubedModMobEffects;

public class PlaidDisplayOverlayIngameProcedure {
	public static boolean execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return false;
		boolean plaid = false;
		boolean plaid_state = false;
		double plaidness = 0;
		if (entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(Attributes.GRAVITY))
			_livingEntity0.getAttribute(Attributes.GRAVITY).setBaseValue(0.08);
		plaid_state = false;
		plaidness = 0;
		if ((entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(IndustryCubedModMobEffects.PLAIDMANIA)) == (entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(IndustryCubedModMobEffects.PLAIDMANIA))) {
			plaid_state = true;
			plaidness = Mth.clamp(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(IndustryCubedModMobEffects.PLAIDMANIA) ? _livEnt.getEffect(IndustryCubedModMobEffects.PLAIDMANIA).getDuration() : 0, 100, 1);
			if (entity.getData(IndustryCubedModVariables.PLAYER_VARIABLES).plaid > 1) {
				if (world instanceof ServerLevel _level)
					_level.setDayTime(18000);
			}
		} else if ((entity instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(IndustryCubedModMobEffects.PLAIDMANIA)) == false) {
		}
		return plaid_state;
	}
}