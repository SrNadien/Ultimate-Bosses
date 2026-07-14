package net.nadiendev.ultimatebosses.entity.boss;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;

/**
 * The Cult Owner Boss - spawns naturally inside igloos generated in Swamp
 * biomes. Immune to arrows, uses sonic boom, evoker fangs, and duplicates
 * like the Illusioner. Damage: 55.
 * Applies Hunger/Slowness/MiningFatigue/Nausea/Wither VII.
 */
public class CultOwnerBoss extends AbstractUBBoss {

    public CultOwnerBoss(EntityType<? extends CultOwnerBoss> type, Level level) {
        super(type, level, "cult_owner");
        this.addCultGoals(2);
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(UBConfig.CULT_OWNER_HEALTH.get());
        this.setHealth((float) this.getMaxHealth());
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(UBConfig.CULT_OWNER_DAMAGE.get());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 350.0D)
                .add(Attributes.ATTACK_DAMAGE, 55.0D);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getDirectEntity() instanceof Arrow) {
            return false; // immune to arrows
        }
        return super.hurt(source, amount);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.HUNGER, 400, 6));
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 400, 6));
            living.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 400, 6));
            living.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 400, 6));
            living.addEffect(new MobEffectInstance(MobEffects.WITHER, 400, 6));
        }
        return hurt;
    }
}