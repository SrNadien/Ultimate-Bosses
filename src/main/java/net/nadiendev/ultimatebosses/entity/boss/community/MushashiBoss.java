package net.nadiendev.ultimatebosses.entity.boss.community;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Community boss: MushashiBoss.
 * Effect: UNLUCK | Drop: configurable (default set in UBConfig) | Death message: "Que matas bobo"
 */
public class MushashiBoss extends CommunityBossBase {

    public MushashiBoss(EntityType<? extends MushashiBoss> type, Level level) {
        super(type, level, "mushashi");
    }

    @Override
    protected Holder<MobEffect> getEffect() {
        return MobEffects.UNLUCK;
    }

    @Override
    protected ModConfigSpec.ConfigValue<String> getDropConfig() {
        return UBConfig.MUSHASHI_DROP;
    }

    @Override
    protected String getDeathMessage() {
        return "Que matas bobo";
    }
}
