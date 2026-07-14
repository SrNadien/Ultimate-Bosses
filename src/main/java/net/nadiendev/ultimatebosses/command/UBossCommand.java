package net.nadiendev.ultimatebosses.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.DimensionArgument;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.nadiendev.ultimatebosses.registry.UBEntities;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.util.Set;

/**
 * Implements:
 *   /uboss player tpboss
 *   /uboss player tpddim <dimension>
 *   /uboss spawn <boss>
 * All require the configured permission level (default 4).
 */
public class UBossCommand {

    public static void onRegisterCommands(RegisterCommandsEvent event) {
        register(event.getDispatcher());
    }

    private static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("uboss")
                .requires(src -> src.hasPermission(UBConfig.COMMAND_PERMISSION_LEVEL.get()))
                .then(Commands.literal("player")
                        .then(Commands.literal("tpboss")
                                .executes(UBossCommand::teleportToNearestBoss))
                        .then(Commands.literal("tpddim")
                                .then(Commands.argument("dimension", DimensionArgument.dimension())
                                        .executes(UBossCommand::teleportToDimension))))
                .then(Commands.literal("spawn")
                        .then(Commands.argument("boss", StringArgumentType.word())
                                .suggests((ctx, builder) -> {
                                    UBEntities.byId().keySet().forEach(builder::suggest);
                                    return builder.buildFuture();
                                })
                                .executes(UBossCommand::spawnBoss))));
    }

    private static int teleportToNearestBoss(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        if (!(source.getEntity() instanceof ServerPlayer player)) {
            source.sendFailure(Component.literal("Only players can use this command."));
            return 0;
        }
        ServerLevel level = source.getLevel();
        Set<String> bossIds = UBEntities.byId().keySet();

        Entity nearest = null;
        double nearestDist = Double.MAX_VALUE;
        for (Entity entity : level.getAllEntities()) {
            String typeId = EntityType.getKey(entity.getType()).getPath();
            if (bossIds.contains(typeId)) {
                double dist = entity.distanceToSqr(player);
                if (dist < nearestDist) {
                    nearest = entity;
                    nearestDist = dist;
                }
            }
        }

        if (nearest == null) {
            source.sendFailure(Component.literal("No Ultimate Bosses boss found in this dimension."));
            return 0;
        }

        player.teleportTo(level, nearest.getX(), nearest.getY(), nearest.getZ(), player.getYRot(), player.getXRot());
        Entity teleportedTo = nearest;
        source.sendSuccess(() -> Component.literal("Teleported to " + typeName(teleportedTo)), true);
        return 1;
    }

    private static int teleportToDimension(CommandContext<CommandSourceStack> ctx) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        CommandSourceStack source = ctx.getSource();
        if (!(source.getEntity() instanceof ServerPlayer player)) {
            source.sendFailure(Component.literal("Only players can use this command."));
            return 0;
        }
        ServerLevel target = DimensionArgument.getDimension(ctx, "dimension");
        player.teleportTo(target, player.getX(), target.getSharedSpawnPos().getY(), player.getZ(), player.getYRot(), player.getXRot());
        source.sendSuccess(() -> Component.literal("Teleported to dimension " + target.dimension().location()), true);
        return 1;
    }

    private static int spawnBoss(CommandContext<CommandSourceStack> ctx) {
        CommandSourceStack source = ctx.getSource();
        String bossId = StringArgumentType.getString(ctx, "boss");
        var holder = UBEntities.byId().get(bossId);
        if (holder == null) {
            source.sendFailure(Component.literal("Unknown boss id: " + bossId + ". Valid ids: " + String.join(", ", UBEntities.byId().keySet())));
            return 0;
        }

        ServerLevel level = source.getLevel();
        Entity entity = holder.get().create(level);
        if (entity == null) {
            source.sendFailure(Component.literal("Failed to create boss entity."));
            return 0;
        }
        entity.setPos(source.getPosition().x, source.getPosition().y, source.getPosition().z);
        level.addFreshEntity(entity);
        source.sendSuccess(() -> Component.literal("Spawned " + bossId), true);
        return 1;
    }

    private static String typeName(Entity entity) {
        return EntityType.getKey(entity.getType()).getPath();
    }
}