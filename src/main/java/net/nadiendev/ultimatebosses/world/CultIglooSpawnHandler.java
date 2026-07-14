package net.nadiendev.ultimatebosses.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.nadiendev.ultimatebosses.registry.UBEntities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;

import java.util.HashSet;
import java.util.Set;


public class CultIglooSpawnHandler {

    private static final ResourceKey<Structure> IGLOO_KEY =
            ResourceKey.create(Registries.STRUCTURE, ResourceLocation.withDefaultNamespace("igloo"));

    private final Set<Long> processedChunks = new HashSet<>();

    @SubscribeEvent
    public void onChunkLoad(ChunkEvent.Load event) {
        if (event.getLevel().isClientSide() || !(event.getChunk() instanceof LevelChunk chunk)) return;
        ServerLevel level = (ServerLevel) event.getLevel();

        long key = chunk.getPos().toLong();
        if (processedChunks.contains(key)) return;

        var iglooHolder = level.registryAccess()
                .lookupOrThrow(Registries.STRUCTURE)
                .get(IGLOO_KEY);
        if (iglooHolder.isEmpty()) return;
        Structure iglooStructure = iglooHolder.get().value();

        StructureStart start = level.structureManager().getStructureAt(chunk.getPos().getMiddleBlockPosition(0), iglooStructure);
        if (start == null || !start.isValid()) return;
        processedChunks.add(key);

        BlockPos center = start.getBoundingBox().getCenter();
        Holder<Biome> biome = level.getBiome(center);

        if (biome.is(Biomes.CHERRY_GROVE)) {
            rollSpawn(level, center, UBConfig.CULT_LOVATO_IGLOO_CHANCE.get(), UBEntities.CULT_LOVATO.get());
        } else if (biome.is(Biomes.SWAMP) || biome.is(Biomes.MANGROVE_SWAMP)) {
            rollSpawn(level, center, UBConfig.CULT_OWNER_IGLOO_CHANCE.get(), UBEntities.CULT_OWNER.get());
        }
    }

    private void rollSpawn(ServerLevel level, BlockPos pos, double chance, net.minecraft.world.entity.EntityType<?> type) {
        if (level.getRandom().nextDouble() > chance) return;
        var entity = type.create(level);
        if (entity == null) return;
        entity.setPos(pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5);
        level.addFreshEntity(entity);
    }
}