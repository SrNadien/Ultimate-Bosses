package net.nadiendev.ultimatebosses.entity.boss.ai;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Monster;

import java.util.EnumSet;


public class IllusionerCloneGoal extends Goal {

    private final Monster boss;
    private int cooldown;
    private static final int COOLDOWN = 200;
    private static final int BLINDNESS_DURATION = 60;

    public IllusionerCloneGoal(Monster boss) {
        this.boss = boss;
        this.setFlags(EnumSet.noneOf(Flag.class));
    }

    @Override
    public boolean canUse() {
        if (cooldown > 0) {
            cooldown--;
            return false;
        }
        return boss.getTarget() != null && boss.getTarget().isAlive();
    }

    @Override
    public void start() {
        LivingEntity target = boss.getTarget();
        if (target != null && target.distanceToSqr(boss) < 64.0D * 64.0D) {
            target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, BLINDNESS_DURATION, 0));
        }

        if (boss.level() instanceof net.minecraft.server.level.ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.CLOUD, boss.getX(), boss.getY() + 1.0D, boss.getZ(), 20, 0.3D, 0.5D, 0.3D, 0.02D);
        }

        // Short teleport "blink" around the current position to sell the illusion
        double angle = boss.getRandom().nextDouble() * Math.PI * 2;
        double dx = Math.cos(angle) * 4.0D;
        double dz = Math.sin(angle) * 4.0D;
        boss.teleportTo(boss.getX() + dx, boss.getY(), boss.getZ() + dz);

        boss.playSound(net.minecraft.sounds.SoundEvents.ILLUSIONER_MIRROR_MOVE, 1.0F, 1.0F);
        cooldown = COOLDOWN;
    }
}
