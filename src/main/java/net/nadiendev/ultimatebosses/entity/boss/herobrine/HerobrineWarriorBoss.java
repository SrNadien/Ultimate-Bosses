package net.nadiendev.ultimatebosses.entity.boss.herobrine;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RemoveBlockGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.nadiendev.ultimatebosses.entity.boss.AbstractUBBoss;


public class HerobrineWarriorBoss extends AbstractUBBoss {

    public HerobrineWarriorBoss(EntityType<? extends HerobrineWarriorBoss> type, Level level) {
        super(type, level, "herobrine_warrior");
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 150.0D)
                .add(Attributes.ATTACK_DAMAGE, 18.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(2, new RemoveBlockGoal(Blocks.DIRT, this, 1.0D, 12));
    }
}