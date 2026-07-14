package net.nadiendev.ultimatebosses.entity.boss.community;

import net.minecraft.network.chat.Component;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.nadiendev.ultimatebosses.entity.boss.AbstractUBBoss;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Shared implementation for the seven "community" bosses. Each subclass
 * only needs to declare its status effect, drop item and death message;
 * AI (sonic boom + evoker fangs + illusioner clone), damage (70, config)
 * and death handling (chat broadcast + drop) live here.
 */
public abstract class CommunityBossBase extends AbstractUBBoss {

    protected CommunityBossBase(EntityType<? extends CommunityBossBase> type, Level level, String bossId) {
        super(type, level, bossId);
        this.addCultGoals(2);
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(UBConfig.COMMUNITY_BOSS_HEALTH.get());
        this.setHealth((float) this.getMaxHealth());
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(UBConfig.COMMUNITY_BOSS_DAMAGE.get());
    }

    public static AttributeSupplier.Builder createAttributes() {
        // EntityAttributeCreationEvent fires before configs load; use hardcoded
        // defaults here (matching UBConfig's declared defaults) and apply the
        // real, configurable values in the constructor instead.
        return createDefaultBossAttributes()
                .add(Attributes.MAX_HEALTH, 300.0D)
                .add(Attributes.ATTACK_DAMAGE, 70.0D);
    }

    /** The vanilla effect this boss applies on hit. */
    protected abstract Holder<MobEffect> getEffect();

    /** Config entry holding this boss' drop item id. */
    protected abstract ModConfigSpec.ConfigValue<String> getDropConfig();

    /** Death message key/literal broadcast in global chat when this boss dies. */
    protected abstract String getDeathMessage();

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hurt = super.doHurtTarget(target);
        if (hurt && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(getEffect(), 200, 0));
        }
        return hurt;
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (!this.level().isClientSide) {
            announceDeath(Component.literal(getDeathMessage()));
            dropConfiguredItem();
        }
    }

    private void dropConfiguredItem() {
        try {
            ResourceLocation id = ResourceLocation.parse(getDropConfig().get());
            Item item = BuiltInRegistries.ITEM.get(id);
            if (item != null && item != net.minecraft.world.item.Items.AIR) {
                this.spawnAtLocation(new ItemStack(item));
            }
        } catch (Exception e) {
            // Invalid config entry - skip drop rather than crash.
        }
    }
}