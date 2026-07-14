package net.nadiendev.ultimatebosses.client;

import net.nadiendev.ultimatebosses.UltimateBosses;
import net.nadiendev.ultimatebosses.client.renderer.UBBossRenderer;
import net.nadiendev.ultimatebosses.registry.UBEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = UltimateBosses.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class UBClientEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(UBEntities.CHILL.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.MIGUEL.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.PIKACHU_EMPRESARIO.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.CULT_LOVATO.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.CULT_OWNER.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.HEROBRINE.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.HEROBRINE_WARRIOR.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.HEROBRINE_MAGE.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.HEROBRINE_BUILDER.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.HEROBRINE_SPY.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.HEROBRINE_STALKER.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.SRNADIEN.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.JOANFO.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.GOTEN.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.TROE.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.MUSHASHI.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.ARRIVEDBOG.get(), UBBossRenderer::new);
        event.registerEntityRenderer(UBEntities.MATHEU.get(), UBBossRenderer::new);
    }
}