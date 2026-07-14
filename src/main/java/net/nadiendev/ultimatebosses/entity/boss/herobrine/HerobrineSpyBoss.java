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


public class HerobrineSpyBoss extends AbstractUBBoss {

    public HerobrineSpyBoss(EntityType<? extends HerobrineSpyBoss> type, Level level) {
        super(type, level, "herobrine_spy");
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 90.0D)
                .add(Attributes.ATTACK_DAMAGE, 10.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.34D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.addSonicBoomGoal(2);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100, 0));
            living.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
        }
        return hurt;
    }
}