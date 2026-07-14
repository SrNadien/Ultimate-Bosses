package net.nadiendev.ultimatebosses;

import net.nadiendev.ultimatebosses.command.UBossCommand;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.nadiendev.ultimatebosses.event.BloodMoonHandler;
import net.nadiendev.ultimatebosses.event.EquipmentBonusHandler;
import net.nadiendev.ultimatebosses.registry.UBCreativeTabUwu;
import net.nadiendev.ultimatebosses.registry.UBEntities;
import net.nadiendev.ultimatebosses.registry.UBItems;
import net.nadiendev.ultimatebosses.world.CultIglooSpawnHandler;
import net.nadiendev.ultimatebosses.world.HerobrineAltarDetector;
import net.nadiendev.ultimatebosses.world.IllusionerNaturalSpawnHandler;
import net.nadiendev.ultimatebosses.world.InfectedMobsHandler;
import net.nadiendev.ultimatebosses.world.ShulkerRenewalHandler;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(UltimateBosses.MOD_ID)
public class UltimateBosses {

    public static final String MOD_ID = "ultimatebosses";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public UltimateBosses(IEventBus modEventBus, net.neoforged.fml.ModContainer modContainer) {
        // Registries
        UBEntities.ENTITY_TYPES.register(modEventBus);
        UBItems.ITEMS.register(modEventBus);
        UBCreativeTabUwu.TABS.register(modEventBus);

        modEventBus.addListener(UBEntities::registerAttributes);

        // Config
        modContainer.registerConfig(ModConfig.Type.COMMON, UBConfig.SPEC, MOD_ID + "-common.toml");

        // Game (NeoForge) event bus listeners
        NeoForge.EVENT_BUS.register(new BloodMoonHandler());
        NeoForge.EVENT_BUS.register(new EquipmentBonusHandler());
        NeoForge.EVENT_BUS.register(new CultIglooSpawnHandler());
        NeoForge.EVENT_BUS.register(new HerobrineAltarDetector());
        NeoForge.EVENT_BUS.register(new IllusionerNaturalSpawnHandler());
        NeoForge.EVENT_BUS.register(new ShulkerRenewalHandler());
        NeoForge.EVENT_BUS.register(new InfectedMobsHandler());
        NeoForge.EVENT_BUS.addListener(UBossCommand::onRegisterCommands);

        LOGGER.info("Ultimate Bosses initializing - addon for Ultimate Ages");
    }
}