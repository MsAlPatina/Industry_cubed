package net.mcreator.industry_cubed.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

@EventBusSubscriber
public class LockablecasingOnBlockRightclickedProcedure {
	@SubscribeEvent
	public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		execute(event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ(), event.getEntity());
		if (event.isCanceled())
			event.setCancellationResult(InteractionResult.FAIL);
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		boolean open = false;
		if ((world.getBlockState(BlockPos.containing(x, y, z))) == (world.getBlockState(BlockPos.containing(x, y, z))) && entity.isAlive()) {
			// 0. Prevent duplicate same-tick interactions.
			if (entity instanceof net.minecraft.world.entity.player.Player player && world instanceof net.minecraft.world.level.Level level && !level.isClientSide()) {
				net.minecraft.nbt.CompoundTag clickData = player.getPersistentData();
				net.minecraft.core.BlockPos guardPos = net.minecraft.core.BlockPos.containing(x, y, z);
				long currentTick = level.getGameTime();
				if (clickData.contains("industry_cubed_last_click_tick") && clickData.getLong("industry_cubed_last_click_tick") == currentTick && clickData.getLong("industry_cubed_last_click_pos") == guardPos.asLong()) {
					return;
				}
				clickData.putLong("industry_cubed_last_click_tick", currentTick);
				clickData.putLong("industry_cubed_last_click_pos", guardPos.asLong());
			}
			// 1. Identify casing and wrench.
			net.minecraft.world.item.Item wrenchItem = net.mcreator.industry_cubed.init.IndustryCubedModItems.WRENCHCHAN.get();
			net.minecraft.world.level.block.Block casingBlock = net.mcreator.industry_cubed.init.IndustryCubedModBlocks.LOCKABLECASING.get();
			net.minecraft.core.BlockPos clickedPos = net.minecraft.core.BlockPos.containing(x, y, z);
			net.minecraft.world.level.block.state.BlockState clickedState = world.getBlockState(clickedPos);
			boolean isCasing = clickedState.is(casingBlock);
			boolean isSneaking = entity.isShiftKeyDown();
			boolean hasWrench = entity instanceof net.minecraft.world.entity.LivingEntity living && (living.getMainHandItem().is(wrenchItem) || living.getOffhandItem().is(wrenchItem));
			// 2. Find named Name Tag.
			net.minecraft.world.item.ItemStack heldTagStack = net.minecraft.world.item.ItemStack.EMPTY;
			if (entity instanceof net.minecraft.world.entity.LivingEntity living) {
				net.minecraft.world.item.ItemStack main = living.getMainHandItem();
				net.minecraft.world.item.ItemStack off = living.getOffhandItem();
				if (main.is(net.minecraft.world.item.Items.NAME_TAG) && main.has(net.minecraft.core.component.DataComponents.CUSTOM_NAME)) {
					heldTagStack = main;
				} else if (off.is(net.minecraft.world.item.Items.NAME_TAG) && off.has(net.minecraft.core.component.DataComponents.CUSTOM_NAME)) {
					heldTagStack = off;
				}
			}
			boolean hasNamedTag = !heldTagStack.isEmpty();
			String tagName = "";
			if (hasNamedTag) {
				net.minecraft.network.chat.Component customName = heldTagStack.get(net.minecraft.core.component.DataComponents.CUSTOM_NAME);
				if (customName != null)
					tagName = customName.getString();
			}
			// 3. Persistent key.
			String dimension = "unknown";
			if (world instanceof net.minecraft.world.level.Level level)
				dimension = level.dimension().location().toString();
			String tagKey = dimension + ":" + clickedPos.getX() + "_" + clickedPos.getY() + "_" + clickedPos.getZ();
			// 4. Multiple Name Tag handling.
			if (isCasing && hasNamedTag) {
				if (!(world instanceof net.minecraft.world.level.Level level) || !level.isClientSide()) {
					java.util.List<String> registeredTags = net.mcreator.industry_cubed.LotoTagStorage.getTags(world, tagKey);
					// Shift + Name Tag: remove only this specific tag.
					if (isSneaking) {
						boolean removed = net.mcreator.industry_cubed.LotoTagStorage.removeTag(world, tagKey, tagName);
						if (removed) {
							java.util.List<String> remaining = net.mcreator.industry_cubed.LotoTagStorage.getTags(world, tagKey);
							net.minecraft.world.level.block.state.properties.BooleanProperty lockedProp = null;
							net.minecraft.world.level.block.state.properties.BooleanProperty openProp = null;
							for (net.minecraft.world.level.block.state.properties.Property<?> prop : clickedState.getProperties()) {
								if (prop instanceof net.minecraft.world.level.block.state.properties.BooleanProperty bp) {
									if (bp.getName().equals("locked"))
										lockedProp = bp;
									if (bp.getName().equals("open"))
										openProp = bp;
								}
							}
							net.minecraft.world.level.block.state.BlockState updated = clickedState;
							if (lockedProp != null)
								updated = updated.setValue(lockedProp, !remaining.isEmpty());
							if (remaining.isEmpty() && openProp != null)
								updated = updated.setValue(openProp, false);
							world.setBlock(clickedPos, updated, 3);
							if (remaining.isEmpty()) {
								if (entity instanceof net.minecraft.world.entity.player.Player player) {
									player.displayClientMessage(net.minecraft.network.chat.Component.literal("Tag [" + tagName + "] removed. Box unlocked."), false);
								}
							} else {
								if (entity instanceof net.minecraft.world.entity.player.Player player) {
									player.displayClientMessage(net.minecraft.network.chat.Component.literal("Tag [" + tagName + "] removed. " + remaining.size() + " tag(s) remain."), false);
								}
							}
						} else {
							if (entity instanceof net.minecraft.world.entity.player.Player player) {
								player.displayClientMessage(net.minecraft.network.chat.Component.literal("Tag [" + tagName + "] is not registered on this box."), false);
							}
						}
						// Normal right-click: add this tag.
					} else {
						String registeringPlayer = "Unknown";
						if (entity instanceof net.minecraft.world.entity.player.Player registering) {
							registeringPlayer = registering.getGameProfile().getName();
						}
						boolean added = net.mcreator.industry_cubed.LotoTagStorage.addTag(world, tagKey, tagName, registeringPlayer);
						if (added) {
							net.minecraft.world.level.block.state.properties.BooleanProperty lockedProp = null;
							net.minecraft.world.level.block.state.properties.BooleanProperty openProp = null;
							for (net.minecraft.world.level.block.state.properties.Property<?> prop : clickedState.getProperties()) {
								if (prop instanceof net.minecraft.world.level.block.state.properties.BooleanProperty bp) {
									if (bp.getName().equals("locked"))
										lockedProp = bp;
									if (bp.getName().equals("open"))
										openProp = bp;
								}
							}
							net.minecraft.world.level.block.state.BlockState updated = clickedState;
							if (lockedProp != null)
								updated = updated.setValue(lockedProp, true);
							if (openProp != null)
								updated = updated.setValue(openProp, false);
							world.setBlock(clickedPos, updated, 3);
							net.mcreator.industry_cubed.LotoTagStorage.setOpen(world, tagKey, false);
							if (entity instanceof net.minecraft.world.entity.player.Player player) {
								player.displayClientMessage(net.minecraft.network.chat.Component.literal("Tag [" + tagName + "] added. " + (registeredTags.size() + 1) + " tag(s) registered."), false);
								if (!player.getAbilities().instabuild)
									heldTagStack.shrink(1);
							}
						} else {
							if (entity instanceof net.minecraft.world.entity.player.Player player) {
								player.displayClientMessage(net.minecraft.network.chat.Component.literal("Tag [" + tagName + "] is already registered."), false);
							}
						}
					}
				}
				if (entity instanceof net.minecraft.world.entity.LivingEntity living)
					living.swing(net.minecraft.world.InteractionHand.MAIN_HAND, true);
				return;
			}
			// 5. Find clicked or surrounding locked casing.
			net.minecraft.core.BlockPos enclosurePos = null;
			net.minecraft.world.level.block.state.BlockState enclosureState = null;
			net.minecraft.world.level.block.state.properties.BooleanProperty enclosureLockedProp = null;
			if (isCasing) {
				for (net.minecraft.world.level.block.state.properties.Property<?> prop : clickedState.getProperties()) {
					if (prop instanceof net.minecraft.world.level.block.state.properties.BooleanProperty bp && bp.getName().equals("locked")) {
						enclosurePos = clickedPos;
						enclosureState = clickedState;
						enclosureLockedProp = bp;
						break;
					}
				}
			} else {
				for (net.minecraft.core.BlockPos candidate : net.minecraft.core.BlockPos.betweenClosed(clickedPos.offset(-1, -1, -1), clickedPos.offset(1, 1, 1))) {
					net.minecraft.world.level.block.state.BlockState candidateState = world.getBlockState(candidate);
					if (!candidateState.is(casingBlock))
						continue;
					for (net.minecraft.world.level.block.state.properties.Property<?> prop : candidateState.getProperties()) {
						if (prop instanceof net.minecraft.world.level.block.state.properties.BooleanProperty bp && bp.getName().equals("locked") && candidateState.getValue(bp)) {
							enclosurePos = candidate.immutable();
							enclosureState = candidateState;
							enclosureLockedProp = bp;
							break;
						}
					}
					if (enclosurePos != null)
						break;
				}
			}
			boolean enclosureLocked = enclosurePos != null && enclosureLockedProp != null && enclosureState.getValue(enclosureLockedProp);
			// 6. Line of sight.
			boolean hasLineOfSight = true;
			if (entity instanceof net.minecraft.world.entity.LivingEntity living) {
				net.minecraft.world.phys.Vec3 eyePos = living.getEyePosition();
				net.minecraft.world.phys.Vec3 targetCenter = net.minecraft.world.phys.Vec3.atCenterOf(clickedPos);
				net.minecraft.world.level.ClipContext context = new net.minecraft.world.level.ClipContext(eyePos, targetCenter, net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, living);
				net.minecraft.world.phys.BlockHitResult hit = world.clip(context);
				hasLineOfSight = hit.getType() == net.minecraft.world.phys.HitResult.Type.MISS || hit.getBlockPos().equals(clickedPos);
			}
			// 7. Hard lockout.
			if (enclosureLocked && (!hasWrench || !hasLineOfSight)) {
				if (isCasing) {
					for (net.minecraft.world.level.block.state.properties.Property<?> prop : clickedState.getProperties()) {
						if (prop instanceof net.minecraft.world.level.block.state.properties.BooleanProperty bp && bp.getName().equals("open") && clickedState.getValue(bp)) {
							world.setBlock(clickedPos, clickedState.setValue(bp, false), 3);
							break;
						}
					}
					if (entity instanceof net.minecraft.world.entity.player.Player player && !player.level().isClientSide()) {
						player.displayClientMessage(net.minecraft.network.chat.Component.literal("Box is locked!"), false);
					}
				}
				return;
			}
			// 8. Toggle open/closed.
			if (isCasing) {
				net.minecraft.world.level.block.state.properties.BooleanProperty openProp = null;
				for (net.minecraft.world.level.block.state.properties.Property<?> prop : clickedState.getProperties()) {
					if (prop instanceof net.minecraft.world.level.block.state.properties.BooleanProperty bp && bp.getName().equals("open")) {
						openProp = bp;
						break;
					}
				}
				if (openProp != null) {
					boolean nextOpen = !clickedState.getValue(openProp);
					world.setBlock(clickedPos, clickedState.setValue(openProp, nextOpen), 3);
					if (!(world instanceof net.minecraft.world.level.Level level) || !level.isClientSide()) {
						net.mcreator.industry_cubed.LotoTagStorage.setOpen(world, tagKey, nextOpen);
					}
					if (world instanceof net.minecraft.world.level.Level level) {
						net.minecraft.resources.ResourceLocation soundId = net.minecraft.resources.ResourceLocation.parse(nextOpen ? "block.iron_trapdoor.open" : "block.iron_trapdoor.close");
						if (!level.isClientSide()) {
							level.playSound(null, clickedPos, net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.get(soundId), net.minecraft.sounds.SoundSource.NEUTRAL, 1, 1);
						} else {
							level.playLocalSound(x, y, z, net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.get(soundId), net.minecraft.sounds.SoundSource.NEUTRAL, 1, 1, false);
						}
					}
					if (entity instanceof net.minecraft.world.entity.LivingEntity living)
						living.swing(net.minecraft.world.InteractionHand.MAIN_HAND, true);
				}
			}
		}
	}
}