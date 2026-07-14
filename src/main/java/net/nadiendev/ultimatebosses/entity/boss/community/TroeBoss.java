package net.nadiendev.ultimatebosses.entity.boss.community;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Community boss: TroeBoss.
 * Effect: MOVEMENT_SLOWDOWN | Drop: configurable (default set in UBConfig) | Death message: "Pucha"
 */
public class TroeBoss extends CommunityBossBase {

    public TroeBoss(EntityType<? extends TroeBoss> type, Level level) {
        super(type, level, "troe");
    }

    @Override
    protected Holder<MobEffect> getEffect() {
        return MobEffects.MOVEMENT_SLOWDOWN;
    }

    @Override
    protected ModConfigSpec.ConfigValue<String> getDropConfig() {
        return UBConfig.TROE_DROP;
    }

    @Override
    protected String getDeathMessage() {
        return "Pucha";
    }
}
