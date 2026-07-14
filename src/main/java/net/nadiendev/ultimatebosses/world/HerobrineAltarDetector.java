package net.nadiendev.ultimatebosses.world;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.nadiendev.ultimatebosses.UltimateBosses;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.nadiendev.ultimatebosses.entity.boss.herobrine.HerobrineBoss;
import net.nadiendev.ultimatebosses.registry.UBEntities;
import net.nadiendev.ultimatebosses.registry.UBItems;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public class HerobrineAltarDetector {

    @SubscribeEvent
    public void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (!UBConfig.HEROBRINE_ENABLED.get()) return;
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        ServerPlayer player = (ServerPlayer) event.getEntity();

        if (event.getHand() != net.minecraft.world.InteractionHand.MAIN_HAND) return;

        String summonItemId = UBConfig.HEROBRINE_SUMMON_ITEM.get();
        ResourceLocation heldId = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(player.getMainHandItem().getItem());
        if (!heldId.toString().equals(summonItemId)) return;

        BlockPos center = event.getPos();
        UltimateBosses.LOGGER.info("[HerobrineRitual] Right-click with summon item detected at {} by {}", center, player.getName().getString());

        if (!UBConfig.RITUAL_REQUIRES_STRUCTURE.get() || isValidAltar(level, center)) {
            UltimateBosses.LOGGER.info("[HerobrineRitual] Altar valid (or structure check disabled), summoning Herobrine.");
            summonHerobrine(level, center.above());
            player.getMainHandItem().shrink(1);
        } else {
            UltimateBosses.LOGGER.info("[HerobrineRitual] Altar check failed, see previous log lines for the specific reason.");
        }
    }

    /**
     * The player right-clicks the NETHERRACK block (with the summon item) that sits
     * on top of a gold platform, with fire lit on top of that netherrack.
     * dx/dz from -1..1, all relative to the gold block directly below the clicked netherrack:
     *   G T G
     *   T N T   <- N is one Y level ABOVE this ring (it sits on the center gold block)
     *   G T G
     * G = Gold Block (ring, ground level), T = Redstone Torch (one block above the ring,
     * same Y as the netherrack), N = Netherrack (clicked block, sits on the center gold block, fire on top)
     */
    private boolean isValidAltar(ServerLevel level, BlockPos center) {
        BlockState centerState = level.getBlockState(center);
        if (!centerState.is(Blocks.NETHERRACK)) {
            UltimateBosses.LOGGER.info("[HerobrineRitual] FAIL: clicked block at {} is {} instead of minecraft:netherrack.",
                    center, centerState.getBlock());
            return false;
        }

        BlockState aboveCenter = level.getBlockState(center.above());
        if (!aboveCenter.is(Blocks.FIRE)) {
            UltimateBosses.LOGGER.info("[HerobrineRitual] FAIL: block above the netherrack at {} is {} instead of minecraft:fire. " +
                    "Make sure you lit it with Flint and Steel (not lava/magma/a different block).",
                    center.above(), aboveCenter.getBlock());
            return false;
        }

        BlockPos basePos = center.below();
        BlockState baseState = level.getBlockState(basePos);
        if (!baseState.is(Blocks.GOLD_BLOCK)) {
            UltimateBosses.LOGGER.info("[HerobrineRitual] FAIL: block below the netherrack at {} is {} instead of minecraft:gold_block. " +
                    "The netherrack must sit directly on top of the center gold block.",
                    basePos, baseState.getBlock());
            return false;
        }

        // Gold ring: all 8 outer cells of the 3x3 platform, same Y as the gold block below the netherrack.
        int goldCount = 0;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (dx == 0 && dz == 0) continue;
                BlockPos pos = basePos.offset(dx, 0, dz);
                if (level.getBlockState(pos).is(Blocks.GOLD_BLOCK)) {
                    goldCount++;
                } else {
                    UltimateBosses.LOGGER.info("[HerobrineRitual] Missing gold block at {} (dx={}, dz={}).", pos, dx, dz);
                }
            }
        }
        if (goldCount < 8) {
            UltimateBosses.LOGGER.info("[HerobrineRitual] FAIL: gold platform incomplete ({}/8 outer gold blocks found). " +
                    "Remember: the gold platform must be one Y level BELOW the netherrack you clicked.", goldCount);
            return false;
        }

        // Redstone torches on the 4 face-center cells (N/S/E/W), one block above the gold platform
        // (i.e. the same Y level as the netherrack).
        int torchCount = 0;
        int[][] faces = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
        for (int[] face : faces) {
            BlockPos torchPos = basePos.offset(face[0], 1, face[1]);
            BlockState torchState = level.getBlockState(torchPos);
            if (torchState.is(Blocks.REDSTONE_TORCH)) {
                torchCount++;
            } else {
                UltimateBosses.LOGGER.info("[HerobrineRitual] Missing redstone torch at {} (found {}). " +
                        "Torches go ONE block above the gold platform on the 4 faces (not the corners), " +
                        "at the same height as the netherrack.",
                        torchPos, torchState.getBlock());
            }
        }
        if (torchCount != 4) {
            UltimateBosses.LOGGER.info("[HerobrineRitual] FAIL: redstone torches incomplete ({}/4 found).", torchCount);
            return false;
        }

        return true;
    }

    private void summonHerobrine(ServerLevel level, BlockPos above) {
        net.minecraft.world.entity.LightningBolt bolt =
                net.minecraft.world.entity.EntityType.LIGHTNING_BOLT.create(level);
        if (bolt != null) {
            bolt.setPos(above.getX() + 0.5, above.getY(), above.getZ() + 0.5);
            level.addFreshEntity(bolt);
        }

        HerobrineBoss boss = UBEntities.HEROBRINE.get().create(level);
        if (boss == null) return;
        boss.setPos(above.getX() + 0.5, above.getY(), above.getZ() + 0.5);
        level.addFreshEntity(boss);
    }
}