package net.nadiendev.ultimatebosses.entity.boss.herobrine;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.entity.boss.AbstractUBBoss;
import net.nadiendev.ultimatebosses.entity.boss.ai.EvokerFangsAttackGoal;


public class HerobrineMageBoss extends AbstractUBBoss {

    public HerobrineMageBoss(EntityType<? extends HerobrineMageBoss> type, Level level) {
        super(type, level, "herobrine_mage");
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 120.0D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(2, new EvokerFangsAttackGoal(this));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 1));
        }
        return hurt;
    }
}