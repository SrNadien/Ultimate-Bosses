package net.nadiendev.ultimatebosses.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.neoforge.registries.DeferredHolder;


public class BossSummonCrystalItem extends Item {

    @FunctionalInterface
    public interface SpawnCustomizer {
        void customize(Mob mob, ServerLevel level);
    }

    private final DeferredHolder<EntityType<?>, ? extends EntityType<? extends Mob>> entityType;
    private final SpawnCustomizer customizer;

    public BossSummonCrystalItem(DeferredHolder<EntityType<?>, ? extends EntityType<? extends Mob>> entityType,
                                  Properties properties) {
        this(entityType, properties, null);
    }

    public BossSummonCrystalItem(DeferredHolder<EntityType<?>, ? extends EntityType<? extends Mob>> entityType,
                                  Properties properties,
                                  SpawnCustomizer customizer) {
        super(properties);
        this.entityType = entityType;
        this.customizer = customizer;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (!(level instanceof ServerLevel serverLevel)) {
            // Client side: just say we handled it, the server does the actual spawning.
            return InteractionResult.SUCCESS;
        }

        BlockPos clickedPos = context.getClickedPos();
        BlockState clickedState = level.getBlockState(clickedPos);
        boolean clickedIsSolid = !clickedState.getCollisionShape(level, clickedPos, CollisionContext.empty()).isEmpty();
        BlockPos spawnPos = clickedIsSolid ? clickedPos.relative(context.getClickedFace()) : clickedPos;

        Mob mob = entityType.get().create(serverLevel);
        if (mob == null) {
            return InteractionResult.FAIL;
        }

        mob.moveTo(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5,
                serverLevel.getRandom().nextFloat() * 360F, 0F);

        if (customizer != null) {
            customizer.customize(mob, serverLevel);
        }

        serverLevel.addFreshEntity(mob);
        level.playSound(null, spawnPos, SoundEvents.TRIAL_SPAWNER_SPAWN_MOB, SoundSource.NEUTRAL, 1.0F, 1.0F);

        context.getItemInHand().shrink(1);
        return InteractionResult.CONSUME;
    }
}