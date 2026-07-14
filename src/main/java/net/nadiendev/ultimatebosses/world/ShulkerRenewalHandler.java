package net.nadiendev.ultimatebosses.world;

import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingConversionEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/**
 * Makes Shulkers renewable: applying a Shulker Shell to an Endermite
 * (right-click, consumed) has a chance to convert it into a Shulker,
 * mirroring the "renewable via a mechanic added by the mod" requirement
 * without needing a raid/end-city dependency.
 */
public class ShulkerRenewalHandler {

    @SubscribeEvent
    public void onRightClickEntity(PlayerInteractEvent.EntityInteract event) {
        if (event.getLevel().isClientSide()) return;
        if (!(event.getTarget() instanceof net.minecraft.world.entity.monster.Endermite endermite)) return;

        ItemStack held = event.getEntity().getItemInHand(event.getHand());
        if (!held.is(Items.SHULKER_SHELL)) return;

        if (!(event.getLevel() instanceof net.minecraft.server.level.ServerLevel level)) return;

        Shulker shulker = net.minecraft.world.entity.EntityType.SHULKER.create(level);
        if (shulker == null) return;

        shulker.setPos(endermite.getX(), endermite.getY(), endermite.getZ());
        level.addFreshEntity(shulker);
        endermite.discard();

        if (!event.getEntity().getAbilities().instabuild) {
            held.shrink(1);
        }
    }
}
