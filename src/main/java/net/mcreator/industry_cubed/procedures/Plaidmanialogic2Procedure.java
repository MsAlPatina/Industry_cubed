package net.mcreator.industry_cubed.procedures;

import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.Minecraft;

import net.mcreator.industry_cubed.network.IndustryCubedModVariables;
import net.mcreator.industry_cubed.init.IndustryCubedModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber(Dist.CLIENT)
public class Plaidmanialogic2Procedure {
	@SubscribeEvent
	public static void onSkyRendered(ViewportEvent.RenderFog event) {
		if (event.getMode() == FogRenderer.FogMode.FOG_TERRAIN) {
			Minecraft mc = Minecraft.getInstance();
			execute(event, mc.player.level(), mc.player.getY(), mc.player, event);
		}
	}

	public static void execute(LevelAccessor world, double y, Entity entity, ViewportEvent.RenderFog fogRenderEvent) {
		execute(null, world, y, entity, fogRenderEvent);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double y, Entity entity, ViewportEvent.RenderFog fogRenderEvent) {
		if (entity == null || fogRenderEvent == null)
			return;
		boolean is_sleeping = false;
		boolean stage_2 = false;
		stage_2 = false;
		is_sleeping = false;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(IndustryCubedModMobEffects.PLAIDMANIA)) {
			fogColor = 0xffffff;
			fogRenderEvent.setNearPlaneDistance(0);
			fogRenderEvent.setFarPlaneDistance((float) (net.minecraft.client.Minecraft.getInstance().options.getEffectiveRenderDistance() * 16 - entity.getData(IndustryCubedModVariables.PLAYER_VARIABLES).plaid));
			if (!fogRenderEvent.isCanceled()) {
				fogRenderEvent.setCanceled(true);
			}
			if (entity instanceof LivingEntity _livEnt3 && _livEnt3.isSleeping()) {
				is_sleeping = true;
			}
			if (entity.getData(IndustryCubedModVariables.PLAYER_VARIABLES).plaid > 0.5 && (is_sleeping == true || !(y <= 50 && world.canSeeSkyFromBelowWater(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()))))) {
				fogColor = 0xff0000;
				if (hasEntityInInventory(entity, new ItemStack(Items.MILK_BUCKET))) {
					if (entity instanceof Player _player) {
						ItemStack _stktoremove = new ItemStack(Items.MILK_BUCKET);
						_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
					}
				}
				if (entity.getData(IndustryCubedModVariables.PLAYER_VARIABLES).plaid > 1 && entity instanceof LivingEntity _livEnt11 && _livEnt11.isSleeping()) {
					stage_2 = true;
				}
			}
			if (stage_2 == true) {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "execute in the_mod_of_all_time:mirror run tp ~ ~ ~");
					}
				}
			}
		}
	}

	private static int fogColor = -1;

	@SubscribeEvent
	public static void setFogColor(ViewportEvent.ComputeFogColor event) {
		if (fogColor != -1) {
			event.setRed(Mth.clamp(Mth.lerp(0.5F, Mth.clamp(event.getRed(), 0.0F, 1.0F), (fogColor >> 16 & 255) / 255.0F), 0.0F, 1.0F));
			event.setGreen(Mth.clamp(Mth.lerp(0.5F, Mth.clamp(event.getGreen(), 0.0F, 1.0F), (fogColor >> 8 & 255) / 255.0F), 0.0F, 1.0F));
			event.setBlue(Mth.clamp(Mth.lerp(0.5F, Mth.clamp(event.getBlue(), 0.0F, 1.0F), (fogColor & 255) / 255.0F), 0.0F, 1.0F));
			fogColor = -1;
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}
}