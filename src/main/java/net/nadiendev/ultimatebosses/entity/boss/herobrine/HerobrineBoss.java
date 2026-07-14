package net.nadiendev.ultimatebosses.entity.boss.herobrine;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.UltimateBosses;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.nadiendev.ultimatebosses.entity.boss.AbstractUBBoss;
import net.nadiendev.ultimatebosses.entity.boss.ai.HerobrineSummonMinionsGoal;


public class HerobrineBoss extends AbstractUBBoss {

    
    private static final double DEFAULT_MAX_HEALTH = 200.0D;

    public HerobrineBoss(EntityType<? extends HerobrineBoss> type, Level level) {
        super(type, level, "herobrine");

        try {
            double configuredHealth = UBConfig.HEROBRINE_HEALTH.get();
            AttributeInstance maxHealthAttribute = this.getAttribute(Attributes.MAX_HEALTH);
            if (maxHealthAttribute != null) {
                maxHealthAttribute.setBaseValue(configuredHealth);
                this.setHealth((float) this.getMaxHealth());
            }
        } catch (IllegalStateException e) {
            UltimateBosses.LOGGER.warn("[HerobrineBoss] Config not loaded yet when constructing entity, using default max health.");
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, DEFAULT_MAX_HEALTH)
                .add(Attributes.ATTACK_DAMAGE, 40.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.32D)
                .add(Attributes.ATTACK_KNOCKBACK, 1.5D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(2, new HerobrineSummonMinionsGoal(this));
    }

    
}