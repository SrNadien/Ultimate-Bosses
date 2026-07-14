package net.nadiendev.ultimatebosses.entity.boss.community;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Community boss: JoanFoBoss.
 * Effect: LUCK | Drop: configurable (default set in UBConfig) | Death message: "Vale tio"
 */
public class JoanFoBoss extends CommunityBossBase {

    public JoanFoBoss(EntityType<? extends JoanFoBoss> type, Level level) {
        super(type, level, "joanfo");
    }

    @Override
    protected Holder<MobEffect> getEffect() {
        return MobEffects.LUCK;
    }

    @Override
    protected ModConfigSpec.ConfigValue<String> getDropConfig() {
        return UBConfig.JOANFO_DROP;
    }

    @Override
    protected String getDeathMessage() {
        return "Vale tio";
    }
}
