package net.nadiendev.ultimatebosses.world;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.Illusioner;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;


public class IllusionerNaturalSpawnHandler {

    private int tickCounter = 0;

    @SubscribeEvent
    public void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level) || level.dimension() != ServerLevel.OVERWORLD) return;
        if (!level.isNight()) return;

        tickCounter++;
        if (tickCounter < 100) return; // roll roughly every 5 seconds
        tickCounter = 0;

        double chance = UBConfig.ILLUSIONER_NATURAL_SPAWN_CHANCE.get();
        if (level.getRandom().nextDouble() > chance) return;

        for (var player : level.players()) {
            if (level.getRandom().nextInt(level.players().size()) != 0) continue;
            var pos = player.blockPosition().offset(
                    level.getRandom().nextInt(32) - 16, 0, level.getRandom().nextInt(32) - 16);
            var spawnPos = level.getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, pos);

            if (!level.getBlockState(spawnPos).isAir() || level.getBrightness(net.minecraft.world.level.LightLayer.SKY, spawnPos) > 8) {
                continue;
            }

            Illusioner illusioner = net.minecraft.world.entity.EntityType.ILLUSIONER.create(level);
            if (illusioner == null) continue;
            illusioner.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);
            level.addFreshEntity(illusioner);
            break;
        }
    }
}
