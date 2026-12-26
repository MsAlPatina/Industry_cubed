
package net.mcreator.industry_cubed;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.ClipContext;
import net.minecraft.network.chat.Component;

import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import net.mcreator.industry_cubed.init.IndustryCubedModBlocks;
import net.mcreator.industry_cubed.init.IndustryCubedModItems;

@EventBusSubscriber
public class LockableCasingLockoutHandler {

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {

        if (event.getHand() != InteractionHand.MAIN_HAND)
            return;

        Player player = event.getEntity();
        Level level = event.getLevel();

        BlockPos clickedPos = event.getPos();
        BlockState clickedState = level.getBlockState(clickedPos);

        var casing = IndustryCubedModBlocks.LOCKABLECASING.get();
        var wrench = IndustryCubedModItems.WRENCHCHAN.get();

        boolean isCasing = clickedState.is(casing);

        boolean hasWrench =
                player.getMainHandItem().is(wrench)
                || player.getOffhandItem().is(wrench);

        boolean hasNamedTag =
                (player.getMainHandItem().is(Items.NAME_TAG)
                && player.getMainHandItem().has(DataComponents.CUSTOM_NAME))
                ||
                (player.getOffhandItem().is(Items.NAME_TAG)
                && player.getOffhandItem().has(DataComponents.CUSTOM_NAME));

        BlockPos enclosurePos = null;
        BlockState enclosureState = null;
        BooleanProperty lockedProp = null;

        if (isCasing) {
            for (Property<?> property : clickedState.getProperties()) {
                if (property instanceof BooleanProperty bp
                        && bp.getName().equals("locked")) {
                    enclosurePos = clickedPos;
                    enclosureState = clickedState;
                    lockedProp = bp;
                    break;
                }
            }
        } else {
            for (BlockPos candidate : BlockPos.betweenClosed(
                    clickedPos.offset(-1, -1, -1),
                    clickedPos.offset(1, 1, 1))) {

                BlockState candidateState = level.getBlockState(candidate);

                if (!candidateState.is(casing))
                    continue;

                for (Property<?> property : candidateState.getProperties()) {
                    if (property instanceof BooleanProperty bp
                            && bp.getName().equals("locked")
                            && candidateState.getValue(bp)) {

                        enclosurePos = candidate.immutable();
                        enclosureState = candidateState;
                        lockedProp = bp;
                        break;
                    }
                }

                if (enclosurePos != null)
                    break;
            }
        }

        boolean enclosureLocked =
                enclosurePos != null
                && lockedProp != null
                && enclosureState.getValue(lockedProp);

        if (!enclosureLocked)
            return;

        // Named Name Tags must reach the procedure for registration/removal.
        if (isCasing && hasNamedTag)
            return;

        Vec3 eyePos = player.getEyePosition();
        Vec3 targetCenter = Vec3.atCenterOf(clickedPos);

        ClipContext context = new ClipContext(
                eyePos,
                targetCenter,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                player
        );

        BlockHitResult hit = level.clip(context);

        boolean hasLineOfSight =
                hit.getType() == HitResult.Type.MISS
                || hit.getBlockPos().equals(clickedPos);

        if (!hasLineOfSight) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.FAIL);
            return;
        }
// Wrench is the master key. Let the procedure handle opening.
if (isCasing && hasWrench)
    return;

        // Inspect the directly clicked locked casing.
        if (isCasing) {
            if (!level.isClientSide()) {
                String dimension = level.dimension().location().toString();

                String tagKey = dimension + ":"
                        + clickedPos.getX() + "_"
                        + clickedPos.getY() + "_"
                        + clickedPos.getZ();

                java.util.List<String> details =
                        LotoTagStorage.getTagDetails(level, tagKey);

                StringBuilder message = new StringBuilder();
                message.append("This box is locked.");

                if (details.isEmpty()) {
                    message.append("\nNo registered tags found.");
                } else {
                    message.append("\nRegistered tags:");

                    for (String detail : details)
                        message.append("\n• ").append(detail);
                }

                player.displayClientMessage(
                        Component.literal(message.toString()),
                        false
                );
            }

            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.FAIL);
            return;
        }

        // Preserve the existing reach-around lockout.
        if (!hasWrench) {
            if (!level.isClientSide()) {
                player.displayClientMessage(
                        Component.literal("Box is locked!"),
                        false
                );
            }

            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.FAIL);
        }
    }
}
