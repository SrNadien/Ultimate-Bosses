package net.nadiendev.ultimatebosses.entity.boss.herobrine;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.entity.boss.AbstractUBBoss;


public class HerobrineStalkerBoss extends AbstractUBBoss {

    public HerobrineStalkerBoss(EntityType<? extends HerobrineStalkerBoss> type, Level level) {
        super(type, level, "herobrine_stalker");
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 130.0D)
                .add(Attributes.ATTACK_DAMAGE, 14.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.36D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.addSonicBoomGoal(2);
    }
}