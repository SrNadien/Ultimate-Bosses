package net.nadiendev.ultimatebosses.entity.boss.community;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Community boss: ArrivedBogBoss.
 * Effect: HUNGER | Drop: configurable (default set in UBConfig) | Death message: "Al cabo que ni queri ganar el mundial"
 */
public class ArrivedBogBoss extends CommunityBossBase {

    public ArrivedBogBoss(EntityType<? extends ArrivedBogBoss> type, Level level) {
        super(type, level, "arrivedbog");
    }

    @Override
    protected Holder<MobEffect> getEffect() {
        return MobEffects.HUNGER;
    }

    @Override
    protected ModConfigSpec.ConfigValue<String> getDropConfig() {
        return UBConfig.ARRIVEDBOG_DROP;
    }

    @Override
    protected String getDeathMessage() {
        return "Al cabo que ni queria ganar el mundial";
    }
}
