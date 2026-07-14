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
 * Pikachu Empresario - summon-only boss, combines every previous boss'
 * effects at level II plus Mining Fatigue II.
 * Damage: 250 per hit.
 */
public class PikachuEmpresarioBoss extends AbstractUBBoss {

    public PikachuEmpresarioBoss(EntityType<? extends PikachuEmpresarioBoss> type, Level level) {
        super(type, level, "pikachu_empresario");
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(UBConfig.PIKACHU_HEALTH.get());
        this.setHealth((float) this.getMaxHealth());
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(UBConfig.PIKACHU_DAMAGE.get());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 500.0D)
                .add(Attributes.ATTACK_DAMAGE, 250.0D);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.POISON, 140, 1));
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 140, 1));
            living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100, 1));
            living.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 140, 1));
            living.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 200, 1));
        }
        return hurt;
    }
}