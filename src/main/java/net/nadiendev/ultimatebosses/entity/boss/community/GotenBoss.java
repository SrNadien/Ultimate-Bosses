package net.nadiendev.ultimatebosses.entity.boss.community;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Community boss: GotenBoss.
 * Effect: POISON | Drop: configurable (default set in UBConfig) | Death message: "Alto guiso"
 */
public class GotenBoss extends CommunityBossBase {

    public GotenBoss(EntityType<? extends GotenBoss> type, Level level) {
        super(type, level, "goten");
    }

    @Override
    protected Holder<MobEffect> getEffect() {
        return MobEffects.POISON;
    }

    @Override
    protected ModConfigSpec.ConfigValue<String> getDropConfig() {
        return UBConfig.GOTEN_DROP;
    }

    @Override
    protected String getDeathMessage() {
        return "Alto guiso";
    }
}
