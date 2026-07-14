package net.nadiendev.ultimatebosses.entity.boss.community;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Community boss: SrNadienBoss.
 * Effect: WITHER | Drop: configurable (default set in UBConfig) | Death message: "Mandale pomeca"
 */
public class SrNadienBoss extends CommunityBossBase {

    public SrNadienBoss(EntityType<? extends SrNadienBoss> type, Level level) {
        super(type, level, "srnadien");
    }

    @Override
    protected Holder<MobEffect> getEffect() {
        return MobEffects.WITHER;
    }

    @Override
    protected ModConfigSpec.ConfigValue<String> getDropConfig() {
        return UBConfig.SRNADIEN_DROP;
    }

    @Override
    protected String getDeathMessage() {
        return "Mandale pomeca";
    }
}
