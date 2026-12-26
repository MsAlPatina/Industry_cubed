package net.mcreator.themodofalltime;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.util.List;

@EventBusSubscriber(modid = "the_mod_of_all_time")
public class WearableToggle {

    // add more wearable blocks here
    private static final List<ResourceLocation> WEARABLE = List.of(
            ResourceLocation.parse("the_mod_of_all_time:marketableplushieverid"),
            ResourceLocation.parse("the_mod_of_all_time:marketableplushiekmy")
    );

    private static boolean isWearable(ItemStack stack) {
        return !stack.isEmpty() && WEARABLE.contains(BuiltInRegistries.ITEM.getKey(stack.getItem()));
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND) return;
        if (toggle(event.getEntity())) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);
        }
    }

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getHand() != InteractionHand.MAIN_HAND) return;
        if (toggle(event.getEntity())) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);
        }
    }

    /** Returns true if this click was a wear/unwear toggle (so the event gets cancelled). */
    private static boolean toggle(Player player) {
        if (!player.isShiftKeyDown()) return false;

        ItemStack main = player.getMainHandItem();
        ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);

        boolean wear = isWearable(main) && head.isEmpty();
        boolean unwear = main.isEmpty() && isWearable(head);
        if (!wear && !unwear) return false;

        if (!player.level().isClientSide) {
            var data = player.getPersistentData();
            // guard: both events can fire for one click, which would toggle twice
            if (player.tickCount - data.getInt("wearable_toggle") < 5) return true;
            data.putInt("wearable_toggle", player.tickCount);

            if (wear) {
                player.setItemSlot(EquipmentSlot.HEAD, main.split(1));
            } else {
                player.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
                player.setItemInHand(InteractionHand.MAIN_HAND, head);
            }
        }
        return true;
    }
}