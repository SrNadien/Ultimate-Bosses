package net.nadiendev.ultimatebosses.entity.boss.ai;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;


public class WardenSonicBoomGoal extends Goal {

    private final Monster boss;
    private int chargeTicks;
    private int cooldown;

    private static final int CHARGE_TIME = 34; // matches vanilla warden windup
    private static final int COOLDOWN = 100;
    private static final double RANGE = 15.0D;

    public WardenSonicBoomGoal(Monster boss) {
        this.boss = boss;
        this.setFlags(EnumSet.of(Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (cooldown > 0) {
            cooldown--;
            return false;
        }
        LivingEntity target = boss.getTarget();
        return target != null && target.isAlive() && boss.distanceToSqr(target) <= RANGE * RANGE;
    }

    @Override
    public boolean canContinueToUse() {
        return chargeTicks > 0 && boss.getTarget() != null && boss.getTarget().isAlive();
    }

    @Override
    public void start() {
        chargeTicks = CHARGE_TIME;
        boss.playSound(SoundEvents.WARDEN_SONIC_CHARGE, 3.0F, 1.0F);
    }

    @Override
    public void stop() {
        chargeTicks = 0;
        cooldown = COOLDOWN;
    }

    @Override
    public void tick() {
        LivingEntity target = boss.getTarget();
        if (target == null) return;

        boss.getLookControl().setLookAt(target, 90.0F, 90.0F);
        chargeTicks--;

        if (chargeTicks == 0) {
            fireSonicBoom(target);
        }
    }

    private void fireSonicBoom(LivingEntity target) {
        boss.level().playSound(null, boss.getX(), boss.getY(), boss.getZ(), SoundEvents.WARDEN_SONIC_BOOM, boss.getSoundSource(), 3.0F, 1.0F);

        Vec3 from = boss.getEyePosition();
        Vec3 to = target.getEyePosition();
        Vec3 direction = to.subtract(from).normalize();

        if (boss.level() instanceof net.minecraft.server.level.ServerLevel serverLevel) {
            int steps = (int) from.distanceTo(to);
            for (int i = 1; i <= steps; i++) {
                Vec3 point = from.add(direction.scale(i));
                serverLevel.sendParticles(ParticleTypes.SONIC_BOOM, point.x, point.y, point.z, 1, 0, 0, 0, 0);
            }
        }

        DamageSource source = boss.damageSources().sonicBoom(boss);
        target.hurt(source, Mth.clamp((float) boss.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 0.5F, 10.0F, 60.0F));

        // Warden-style knockback away from the boss
        Vec3 knockback = target.position().subtract(boss.position()).normalize().scale(2.5D);
        target.setDeltaMovement(target.getDeltaMovement().add(knockback.x, 0.5D, knockback.z));
    }
}
