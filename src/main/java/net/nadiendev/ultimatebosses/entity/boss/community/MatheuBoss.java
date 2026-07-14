package net.nadiendev.ultimatebosses.entity.boss.community;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Community boss: MatheuBoss.
 * Effect: DIG_SLOWDOWN | Drop: configurable (default set in UBConfig) | Death message: "Soy peruana"
 */
public class MatheuBoss extends CommunityBossBase {

    public MatheuBoss(EntityType<? extends MatheuBoss> type, Level level) {
        super(type, level, "matheu");
    }

    @Override
    protected Holder<MobEffect> getEffect() {
        return MobEffects.DIG_SLOWDOWN;
    }

    @Override
    protected ModConfigSpec.ConfigValue<String> getDropConfig() {
        return UBConfig.MATHEU_DROP;
    }

    @Override
    protected String getDeathMessage() {
        return "Soy peruana";
    }
}
