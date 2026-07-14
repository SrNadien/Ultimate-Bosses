package net.nadiendev.ultimatebosses.event;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.Tiers;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Every tick, checks the player's equipped gear:
 * - Any Netherite item (armor/tool/weapon) equipped -> permanent Speed IV + Haste IV.
 * - Any Stone item equipped -> permanent Slowness IV + Health Boost.
 * Effects are refreshed continuously (short duration, re-applied every tick)
 * so they disappear immediately once the gear is removed.
 */
public class EquipmentBonusHandler {

    private static final int REFRESH_DURATION = 40; // 2 seconds, re-applied every tick while equipped

    @SubscribeEvent
    public void onPlayerTick(PlayerTickEvent.Post event) {
        var player = event.getEntity();
        if (player.level().isClientSide) return;

        boolean hasNetherite = hasNetheriteEquipped(player);
        boolean hasStone = hasStoneEquipped(player);

        if (hasNetherite && UBConfig.NETHERITE_BONUS_ENABLED.get()) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, REFRESH_DURATION,
                    UBConfig.NETHERITE_SPEED_AMPLIFIER.get(), true, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, REFRESH_DURATION,
                    UBConfig.NETHERITE_HASTE_AMPLIFIER.get(), true, false, true));
        }

        if (hasStone && UBConfig.STONE_PENALTY_ENABLED.get()) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, REFRESH_DURATION,
                    UBConfig.STONE_SLOWNESS_AMPLIFIER.get(), true, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, REFRESH_DURATION,
                    UBConfig.STONE_HEALTH_BOOST_AMPLIFIER.get(), true, false, true));
        }
    }

    private boolean hasNetheriteEquipped(net.minecraft.world.entity.player.Player player) {
        for (ItemStack stack : player.getInventory().armor) {
            if (isNetherite(stack)) return true;
        }
        ItemStack main = player.getMainHandItem();
        ItemStack off = player.getOffhandItem();
        return isNetherite(main) || isNetherite(off);
    }

    private boolean hasStoneEquipped(net.minecraft.world.entity.player.Player player) {
        for (ItemStack stack : player.getInventory().armor) {
            if (isStone(stack)) return true;
        }
        ItemStack main = player.getMainHandItem();
        ItemStack off = player.getOffhandItem();
        return isStone(main) || isStone(off);
    }

    private boolean isNetherite(ItemStack stack) {
        if (stack.isEmpty()) return false;
        if (stack.getItem() instanceof TieredItem tiered) {
            return tiered.getTier() == Tiers.NETHERITE;
        }
        String id = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        return id.startsWith("netherite_");
    }

    private boolean isStone(ItemStack stack) {
        if (stack.isEmpty()) return false;
        if (stack.getItem() instanceof TieredItem tiered) {
            return tiered.getTier() == Tiers.STONE;
        }
        String id = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        // Covers stone tools plus modded "stone armor" naming conventions
        return id.startsWith("stone_");
    }
}
