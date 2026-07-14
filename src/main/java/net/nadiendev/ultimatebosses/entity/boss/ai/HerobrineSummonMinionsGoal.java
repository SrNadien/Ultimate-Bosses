package net.nadiendev.ultimatebosses.entity.boss.ai;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.phys.AABB;
import net.nadiendev.ultimatebosses.registry.UBEntities;

import java.util.EnumSet;


public class HerobrineSummonMinionsGoal extends Goal {

    private final Monster herobrine;
    private int cooldown;

    private static final int COOLDOWN = 300;
    private static final int MAX_NEARBY_MINIONS = 3;
    private static final double SEARCH_RADIUS = 16.0D;

    public HerobrineSummonMinionsGoal(Monster herobrine) {
        this.herobrine = herobrine;
        this.setFlags(EnumSet.noneOf(Flag.class));
    }

    private EntityType<? extends Monster>[] minionTypes() {
        @SuppressWarnings("unchecked")
        EntityType<? extends Monster>[] types = new EntityType[] {
                UBEntities.HEROBRINE_WARRIOR.get(),
                UBEntities.HEROBRINE_MAGE.get(),
                UBEntities.HEROBRINE_BUILDER.get(),
                UBEntities.HEROBRINE_SPY.get(),
                UBEntities.HEROBRINE_STALKER.get()
        };
        return types;
    }

    @Override
    public boolean canUse() {
        if (cooldown > 0) {
            cooldown--;
            return false;
        }
        LivingEntity target = herobrine.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public void start() {
        if (!(herobrine.level() instanceof ServerLevel level)) {
            cooldown = COOLDOWN;
            return;
        }

        EntityType<? extends Monster>[] minionTypes = minionTypes();

        AABB searchBox = herobrine.getBoundingBox().inflate(SEARCH_RADIUS);
        long nearbyMinions = level.getEntitiesOfClass(Monster.class, searchBox,
                e -> isMinionType(e.getType(), minionTypes)).size();

        if (nearbyMinions >= MAX_NEARBY_MINIONS) {
            cooldown = COOLDOWN / 2;
            return;
        }

        EntityType<? extends Monster> type = minionTypes[herobrine.getRandom().nextInt(minionTypes.length)];
        Monster minion = type.create(level);
        if (minion != null) {
            double angle = herobrine.getRandom().nextDouble() * Math.PI * 2;
            double dx = Math.cos(angle) * 3.0D;
            double dz = Math.sin(angle) * 3.0D;
            minion.setPos(herobrine.getX() + dx, herobrine.getY(), herobrine.getZ() + dz);
            minion.setTarget(herobrine.getTarget());
            level.addFreshEntity(minion);
        }

        herobrine.playSound(SoundEvents.EVOKER_PREPARE_SUMMON, 1.0F, 1.0F);
        cooldown = COOLDOWN;
    }

    private boolean isMinionType(EntityType<?> type, EntityType<? extends Monster>[] minionTypes) {
        for (EntityType<?> minionType : minionTypes) {
            if (minionType == type) return true;
        }
        return false;
    }
}