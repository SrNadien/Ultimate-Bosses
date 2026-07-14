package net.nadiendev.ultimatebosses.entity.boss.herobrine;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.entity.boss.AbstractUBBoss;


public class HerobrineBuilderBoss extends AbstractUBBoss {

    public HerobrineBuilderBoss(EntityType<? extends HerobrineBuilderBoss> type, Level level) {
        super(type, level, "herobrine_builder");
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 100.0D)
                .add(Attributes.ATTACK_DAMAGE, 6.0D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 0.6D));
    }
}