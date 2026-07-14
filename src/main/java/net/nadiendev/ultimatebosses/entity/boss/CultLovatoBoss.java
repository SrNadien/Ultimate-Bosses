package net.nadiendev.ultimatebosses.entity.boss;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;

/**
 * The Cult Lovato Boss - spawns naturally inside igloos generated in
 * Cherry Grove biomes (see world/CultIglooSpawner). Uses the Warden sonic
 * boom attack. Damage: 15. Applies Hunger/Slowness/MiningFatigue/Nausea IV.
 */
public class CultLovatoBoss extends AbstractUBBoss {

    public CultLovatoBoss(EntityType<? extends CultLovatoBoss> type, Level level) {
        super(type, level, "cult_lovato");
        this.addSonicBoomGoal(2);
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(UBConfig.CULT_LOVATO_HEALTH.get());
        this.setHealth((float) this.getMaxHealth());
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(UBConfig.CULT_LOVATO_DAMAGE.get());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 150.0D)
                .add(Attributes.ATTACK_DAMAGE, 15.0D);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.HUNGER, 200, 3));
            living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 3));
            living.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 200, 3));
            living.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 3));
        }
        return hurt;
    }
}