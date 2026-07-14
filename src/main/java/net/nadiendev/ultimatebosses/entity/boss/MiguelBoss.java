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
 * Medio Pana Miguel - summon-only boss.
 * Damage: 57. Applies Blindness + Nausea II.
 */
public class MiguelBoss extends AbstractUBBoss {

    public MiguelBoss(EntityType<? extends MiguelBoss> type, Level level) {
        super(type, level, "miguel");
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(UBConfig.MIGUEL_HEALTH.get());
        this.setHealth((float) this.getMaxHealth());
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(UBConfig.MIGUEL_DAMAGE.get());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 200.0D)
                .add(Attributes.ATTACK_DAMAGE, 57.0D);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100, 0));
            living.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 140, 1));
        }
        return hurt;
    }
}