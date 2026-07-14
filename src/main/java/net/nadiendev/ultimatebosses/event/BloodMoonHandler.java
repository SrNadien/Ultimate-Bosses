package net.nadiendev.ultimatebosses.event;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.resources.ResourceLocation;
import net.nadiendev.ultimatebosses.UltimateBosses;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/**
 * Every N nights (configurable, default 5) a "Blood Moon" occurs: all
 * hostile mobs (vanilla and modded) get a configurable stat boost
 * (default +30%) to health, damage, speed and armor while it lasts.
 */
public class BloodMoonHandler {

    private static final ResourceLocation BLOOD_MOON_MODIFIER_ID =
            ResourceLocation.fromNamespaceAndPath(UltimateBosses.MOD_ID, "blood_moon_boost");
    private long lastAppliedDay = -1;

    @SubscribeEvent
    public void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level) || level.dimension() != ServerLevel.OVERWORLD) return;

        long dayCount = level.getDayTime() / 24000L;
        int interval = UBConfig.BLOOD_MOON_INTERVAL_NIGHTS.get();

        boolean isBloodMoonNight = dayCount % interval == 0 && level.isNight();

        if (isBloodMoonNight && lastAppliedDay != dayCount) {
            lastAppliedDay = dayCount;
            applyBuffToAllHostiles(level);
        }
    }

    @SubscribeEvent
    public void onEntityJoin(EntityJoinLevelEvent event) {
        if (event.getEntity() instanceof Monster monster && event.getLevel() instanceof ServerLevel level) {
            long dayCount = level.getDayTime() / 24000L;
            int interval = UBConfig.BLOOD_MOON_INTERVAL_NIGHTS.get();
            if (dayCount % interval == 0 && level.isNight()) {
                applyBuff(monster);
            }
        }
    }

    private void applyBuffToAllHostiles(ServerLevel level) {
        for (var entity : level.getAllEntities()) {
            if (entity instanceof Monster monster) {
                applyBuff(monster);
            }
        }
    }

    private void applyBuff(Monster monster) {
        double multiplier = UBConfig.BLOOD_MOON_STAT_MULTIPLIER.get();

        if (UBConfig.BLOOD_MOON_AFFECTS_HEALTH.get()) boostAttribute(monster, Attributes.MAX_HEALTH, multiplier);
        if (UBConfig.BLOOD_MOON_AFFECTS_DAMAGE.get()) boostAttribute(monster, Attributes.ATTACK_DAMAGE, multiplier);
        if (UBConfig.BLOOD_MOON_AFFECTS_SPEED.get()) boostAttribute(monster, Attributes.MOVEMENT_SPEED, multiplier);
        if (UBConfig.BLOOD_MOON_AFFECTS_ARMOR.get()) boostAttribute(monster, Attributes.ARMOR, multiplier);

        monster.setHealth(monster.getMaxHealth());
    }

    private void boostAttribute(LivingEntity entity, net.minecraft.core.Holder<Attribute> attribute, double multiplier) {
        AttributeInstance instance = entity.getAttribute(attribute);
        if (instance == null || instance.getModifier(BLOOD_MOON_MODIFIER_ID) != null) return;

        instance.addPermanentModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                BLOOD_MOON_MODIFIER_ID, multiplier,
                net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
    }
}
