package net.nadiendev.ultimatebosses.entity.boss.ai;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;


public class EvokerFangsAttackGoal extends Goal {

    private final Monster boss;
    private int cooldown;
    private static final int COOLDOWN = 140;
    private static final int FANG_COUNT = 8;

    public EvokerFangsAttackGoal(Monster boss) {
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
        return target != null && target.isAlive() && boss.distanceToSqr(target) <= 20.0D * 20.0D;
    }

    @Override
    public void start() {
        LivingEntity target = boss.getTarget();
        if (target == null || !(boss.level() instanceof net.minecraft.server.level.ServerLevel serverLevel)) {
            cooldown = COOLDOWN;
            return;
        }

        double dx = target.getX() - boss.getX();
        double dz = target.getZ() - boss.getZ();

        Path path = boss.getNavigation().createPath(target, 1);
        boolean bendable = path != null && path.getEndNode() != null;

        double distance = Math.sqrt(dx * dx + dz * dz);
        double stepX = dx / Math.max(distance, 0.0001);
        double stepZ = dz / Math.max(distance, 0.0001);

        double x = boss.getX();
        double z = boss.getZ();
        float yRot = (float) Mth.atan2(dz, dx);

        for (int i = 0; i < FANG_COUNT && i < distance; i++) {
            double fx = x + stepX * i;
            double fz = z + stepZ * i;
            double fy = findFangY(fx, fz);
            net.minecraft.world.entity.projectile.EvokerFangs fangs = new net.minecraft.world.entity.projectile.EvokerFangs(
                    serverLevel, fx, fy, fz, yRot, i * 2, boss);
            serverLevel.addFreshEntity(fangs);
        }

        boss.playSound(net.minecraft.sounds.SoundEvents.EVOKER_CAST_SPELL, 1.0F, 1.0F);
        cooldown = COOLDOWN;
    }

    private double findFangY(double x, double z) {
        return boss.getY();
    }
}
