package net.nadiendev.ultimatebosses.entity.boss;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;

/**
 * El Chico Chill de Cojones - summon-only boss (command / Summoning Rituals).
 * Damage: 30. Applies Poison + Slowness II.
 */
public class ChillBoss extends AbstractUBBoss {

    public ChillBoss(EntityType<? extends ChillBoss> type, Level level) {
        super(type, level, "chill");
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(UBConfig.CHILL_HEALTH.get());
        this.setHealth((float) this.getMaxHealth());
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(UBConfig.CHILL_DAMAGE.get());
    }

    public static AttributeSupplier.Builder createAttributes() {
   
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 120.0D)
                .add(Attributes.ATTACK_DAMAGE, 30.0D);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.POISON, 140, 0));
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 140, 1));
        }
        return hurt;
    }
}