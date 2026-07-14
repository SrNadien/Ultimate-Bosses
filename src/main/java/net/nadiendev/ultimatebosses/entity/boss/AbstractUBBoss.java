package net.nadiendev.ultimatebosses.entity.boss;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerBossEvent;
import net.nadiendev.ultimatebosses.UltimateBosses;
import net.nadiendev.ultimatebosses.entity.boss.ai.EvokerFangsAttackGoal;
import net.nadiendev.ultimatebosses.entity.boss.ai.IllusionerCloneGoal;
import net.nadiendev.ultimatebosses.entity.boss.ai.WardenSonicBoomGoal;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.PlayState;


public abstract class AbstractUBBoss extends Monster implements GeoEntity {

    private final AnimatableInstanceCache geoCache = new SingletonAnimatableInstanceCache(this);


    private final String bossId;

    private final ServerBossEvent bossEvent =
            new ServerBossEvent(this.getDisplayName(), getBossBarColorStatic(), BossEvent.BossBarOverlay.PROGRESS);

    protected AbstractUBBoss(EntityType<? extends Monster> type, Level level, String bossId) {
        super(type, level);
        this.bossId = bossId;
        this.xpReward = 50;
    }

    public String getBossId() {
        return bossId;
    }

    public ResourceLocation getSkinLocation() {
        return ResourceLocation.fromNamespaceAndPath(UltimateBosses.MOD_ID, "textures/skins/" + getBossId() + ".png");
    }

    public static AttributeSupplier.Builder createDefaultBossAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 100.0D)
                .add(Attributes.ATTACK_DAMAGE, 10.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.28D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.ARMOR, 8.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    /** Adds only the Warden-style sonic boom attack (used by The Cult Lovato Boss). */
    protected void addSonicBoomGoal(int priority) {
        this.goalSelector.addGoal(priority, new WardenSonicBoomGoal(this));
    }

    /**
     * Adds the shared "cult" AI kit used by The Cult Owner Boss and every
     * community boss: Warden-style sonic boom, Evoker Fangs summons, and
     * Illusioner-style duplication/blink.
     */
    protected void addCultGoals(int meleeAttackPriority) {
        this.goalSelector.addGoal(meleeAttackPriority, new WardenSonicBoomGoal(this));
        this.goalSelector.addGoal(meleeAttackPriority + 1, new EvokerFangsAttackGoal(this));
        this.goalSelector.addGoal(meleeAttackPriority + 2, new IllusionerCloneGoal(this));
    }

    /** Called by subclasses on death to broadcast the boss' death message and handle drops. */
    protected void announceDeath(Component message) {
        if (!this.level().isClientSide && message != null) {
            this.level().players().forEach(p -> p.sendSystemMessage(message));
        }
    }

    @Override
    public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        boolean result = super.doHurtTarget(target);
        if (result) {
            this.playSound(SoundEvents.RAVAGER_ATTACK, 1.0F, 1.0F);
        }
        return result;
    }

    // ---------------- Boss bar ----------------

    /**
     * Color used for this boss' boss bar. Override in a subclass to customize
     * (e.g. Herobrine could use PURPLE). Defaults to RED for every boss.
     */
    protected BossEvent.BossBarColor getBossBarColor() {
        return BossEvent.BossBarColor.RED;
    }

    /**
     * Static equivalent used only for the bossEvent field initializer, since
     * instance methods can't be called before the object is constructed.
     * Keep this in sync with {@link #getBossBarColor()}'s default.
     */
    private static BossEvent.BossBarColor getBossBarColorStatic() {
        return BossEvent.BossBarColor.RED;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide) {
            this.bossEvent.setProgress(this.getMaxHealth() > 0 ? this.getHealth() / this.getMaxHealth() : 0.0F);
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        this.bossEvent.removeAllPlayers();
        super.remove(reason);
    }

    // ---------------- GeckoLib ----------------

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.humanoid.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.humanoid.walk");
    private static final RawAnimation ATTACK = RawAnimation.begin().thenPlay("animation.humanoid.attack");

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "movement", 4, this::movementPredicate));
        controllers.add(new AnimationController<>(this, "attack", 0, this::attackPredicate));
    }

    private PlayState movementPredicate(AnimationState<AbstractUBBoss> state) {
        if (state.isMoving()) {
            state.getController().setAnimation(WALK);
        } else {
            state.getController().setAnimation(IDLE);
        }
        return PlayState.CONTINUE;
    }

    private PlayState attackPredicate(AnimationState<AbstractUBBoss> state) {
        if (this.swinging) {
            state.getController().setAnimation(ATTACK);
        }
        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return geoCache;
    }
}