package net.mcreator.industry_cubed.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.industry_cubed.init.IndustryCubedModItems;
import net.mcreator.industry_cubed.init.IndustryCubedModBlocks;

import javax.annotation.Nullable;

@EventBusSubscriber
public class RampbaseOnBlockRightclickedProcedure {
	@SubscribeEvent
	public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		execute(event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ(), event.getLevel().getBlockState(event.getPos()), event.getEntity());
		if (event.isCanceled())
			event.setCancellationResult(InteractionResult.FAIL);
	}

	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
		execute(null, world, x, y, z, blockstate, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
		if (entity == null)
			return;
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == IndustryCubedModBlocks.RAMPBASE.get()
				&& (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == IndustryCubedModItems.WRENCHCHAN.get() && !entity.isShiftKeyDown()) {
			{
				int _value = (getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip6 ? blockstate.getValue(_getip6) : -1) + 1;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("slope") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
			if (entity instanceof LivingEntity _entity)
				_entity.swing(InteractionHand.MAIN_HAND, true);
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.anvil.place")), SoundSource.NEUTRAL, 1,
							(float) (((getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip10 ? blockstate.getValue(_getip10) : -1) / 8d) * 0.1));
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.anvil.place")), SoundSource.NEUTRAL, 1,
							(float) (((getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip10 ? blockstate.getValue(_getip10) : -1) / 8d) * 0.1), false);
				}
			}
		} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == IndustryCubedModBlocks.RAMPBASE.get()
				&& (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == IndustryCubedModItems.WRENCHCHAN.get() && entity.isShiftKeyDown()) {
			{
				int _value = (getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip18 ? blockstate.getValue(_getip18) : -1) - 1;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("slope") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
			if (entity instanceof LivingEntity _entity)
				_entity.swing(InteractionHand.MAIN_HAND, true);
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.anvil.land")), SoundSource.NEUTRAL, 1,
							(float) (((getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip22 ? blockstate.getValue(_getip22) : -1) / 8d) * 0.1));
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.anvil.land")), SoundSource.NEUTRAL, 1,
							(float) (((getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip22 ? blockstate.getValue(_getip22) : -1) / 8d) * 0.1), false);
				}
			}
		} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == IndustryCubedModBlocks.RAMPRAIL.get()
				&& (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == IndustryCubedModItems.WRENCHCHAN.get() && !entity.isShiftKeyDown()) {
			{
				int _value = (getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip30 ? blockstate.getValue(_getip30) : -1) + 1;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("slope") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
			if (entity instanceof LivingEntity _entity)
				_entity.swing(InteractionHand.MAIN_HAND, true);
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.anvil.place")), SoundSource.NEUTRAL, 1,
							(float) (((getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip34 ? blockstate.getValue(_getip34) : -1) / 8d) * 0.1));
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.anvil.place")), SoundSource.NEUTRAL, 1,
							(float) (((getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip34 ? blockstate.getValue(_getip34) : -1) / 8d) * 0.1), false);
				}
			}
		} else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == IndustryCubedModBlocks.RAMPRAIL.get()
				&& (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == IndustryCubedModItems.WRENCHCHAN.get() && entity.isShiftKeyDown()) {
			{
				int _value = (getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip42 ? blockstate.getValue(_getip42) : -1) - 1;
				BlockPos _pos = BlockPos.containing(x, y, z);
				BlockState _bs = world.getBlockState(_pos);
				if (_bs.getBlock().getStateDefinition().getProperty("slope") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
					world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
			}
			if (entity instanceof LivingEntity _entity)
				_entity.swing(InteractionHand.MAIN_HAND, true);
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.anvil.land")), SoundSource.NEUTRAL, 1,
							(float) (((getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip46 ? blockstate.getValue(_getip46) : -1) / 8d) * 0.1));
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.anvil.land")), SoundSource.NEUTRAL, 1,
							(float) (((getPropertyByName(blockstate, "slope") instanceof IntegerProperty _getip46 ? blockstate.getValue(_getip46) : -1) / 8d) * 0.1), false);
				}
			}
		} else if ((getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "slope") instanceof IntegerProperty _getip49 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getip49) : -1) <= 8
				&& (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == IndustryCubedModBlocks.RAMPRAIL.get()
				&& (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == IndustryCubedModItems.WRENCHCHAN.get() && !entity.isShiftKeyDown()) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("Wrench-chan says: Nice rail bro"), false);
		} else if ((getPropertyByName((world.getBlockState(BlockPos.containing(x, y, z))), "slope") instanceof IntegerProperty _getip57 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getip57) : -1) <= 8
				&& (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == IndustryCubedModBlocks.RAMPBASE.get()
				&& (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == IndustryCubedModItems.WRENCHCHAN.get() && !entity.isShiftKeyDown()) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("Wrench-chan says: Nice ramp bro"), false);
		}
	}

	private static Property<?> getPropertyByName(BlockState state, String name) {
		for (Property<?> property : state.getProperties()) {
			if (property.getName().equals(name)) {
				return property;
			}
		}
		return null;
	}
}