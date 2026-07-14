package net.nadiendev.ultimatebosses.registry;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.nadiendev.ultimatebosses.UltimateBosses;
import net.nadiendev.ultimatebosses.entity.boss.*;
import net.nadiendev.ultimatebosses.entity.boss.community.*;
import net.nadiendev.ultimatebosses.entity.boss.herobrine.HerobrineBoss;
import net.nadiendev.ultimatebosses.entity.boss.herobrine.HerobrineBuilderBoss;
import net.nadiendev.ultimatebosses.entity.boss.herobrine.HerobrineMageBoss;
import net.nadiendev.ultimatebosses.entity.boss.herobrine.HerobrineSpyBoss;
import net.nadiendev.ultimatebosses.entity.boss.herobrine.HerobrineStalkerBoss;
import net.nadiendev.ultimatebosses.entity.boss.herobrine.HerobrineWarriorBoss;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;

public class UBEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, UltimateBosses.MOD_ID);

    private static <T extends net.minecraft.world.entity.Mob> DeferredHolder<EntityType<?>, EntityType<T>> register(
            String name, EntityType.EntityFactory<T> factory, float width, float height) {
        return ENTITY_TYPES.register(name, () -> EntityType.Builder.of(factory, MobCategory.MONSTER)
                .sized(width, height)
                .fireImmune()
                .build(UltimateBosses.MOD_ID + ":" + name));
    }

    // ---- Main story bosses ----
    public static final DeferredHolder<EntityType<?>, EntityType<ChillBoss>> CHILL =
            register("chill", ChillBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<MiguelBoss>> MIGUEL =
            register("miguel", MiguelBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<PikachuEmpresarioBoss>> PIKACHU_EMPRESARIO =
            register("pikachu_empresario", PikachuEmpresarioBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<CultLovatoBoss>> CULT_LOVATO =
            register("cult_lovato", CultLovatoBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<CultOwnerBoss>> CULT_OWNER =
            register("cult_owner", CultOwnerBoss::new, 0.6F, 1.95F);

    // ---- Herobrine + his summoned minions (NOT variants of Herobrine) ----
    public static final DeferredHolder<EntityType<?>, EntityType<HerobrineBoss>> HEROBRINE =
            register("herobrine", HerobrineBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<HerobrineWarriorBoss>> HEROBRINE_WARRIOR =
            register("herobrine_warrior", HerobrineWarriorBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<HerobrineMageBoss>> HEROBRINE_MAGE =
            register("herobrine_mage", HerobrineMageBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<HerobrineBuilderBoss>> HEROBRINE_BUILDER =
            register("herobrine_builder", HerobrineBuilderBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<HerobrineSpyBoss>> HEROBRINE_SPY =
            register("herobrine_spy", HerobrineSpyBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<HerobrineStalkerBoss>> HEROBRINE_STALKER =
            register("herobrine_stalker", HerobrineStalkerBoss::new, 0.6F, 1.95F);

    // ---- Community bosses ----
    public static final DeferredHolder<EntityType<?>, EntityType<SrNadienBoss>> SRNADIEN =
            register("srnadien", SrNadienBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<JoanFoBoss>> JOANFO =
            register("joanfo", JoanFoBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<GotenBoss>> GOTEN =
            register("goten", GotenBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<TroeBoss>> TROE =
            register("troe", TroeBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<MushashiBoss>> MUSHASHI =
            register("mushashi", MushashiBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<ArrivedBogBoss>> ARRIVEDBOG =
            register("arrivedbog", ArrivedBogBoss::new, 0.6F, 1.95F);
    public static final DeferredHolder<EntityType<?>, EntityType<MatheuBoss>> MATHEU =
            register("matheu", MatheuBoss::new, 0.6F, 1.95F);

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(CHILL.get(), ChillBoss.createAttributes().build());
        event.put(MIGUEL.get(), MiguelBoss.createAttributes().build());
        event.put(PIKACHU_EMPRESARIO.get(), PikachuEmpresarioBoss.createAttributes().build());
        event.put(CULT_LOVATO.get(), CultLovatoBoss.createAttributes().build());
        event.put(CULT_OWNER.get(), CultOwnerBoss.createAttributes().build());

        event.put(HEROBRINE.get(), HerobrineBoss.createAttributes().build());
        event.put(HEROBRINE_WARRIOR.get(), HerobrineWarriorBoss.createAttributes().build());
        event.put(HEROBRINE_MAGE.get(), HerobrineMageBoss.createAttributes().build());
        event.put(HEROBRINE_BUILDER.get(), HerobrineBuilderBoss.createAttributes().build());
        event.put(HEROBRINE_SPY.get(), HerobrineSpyBoss.createAttributes().build());
        event.put(HEROBRINE_STALKER.get(), HerobrineStalkerBoss.createAttributes().build());

        event.put(SRNADIEN.get(), CommunityBossBase.createAttributes().build());
        event.put(JOANFO.get(), CommunityBossBase.createAttributes().build());
        event.put(GOTEN.get(), CommunityBossBase.createAttributes().build());
        event.put(TROE.get(), CommunityBossBase.createAttributes().build());
        event.put(MUSHASHI.get(), CommunityBossBase.createAttributes().build());
        event.put(ARRIVEDBOG.get(), CommunityBossBase.createAttributes().build());
        event.put(MATHEU.get(), CommunityBossBase.createAttributes().build());
    }

    /** Maps every boss internal id to its EntityType, used by /uboss spawn and JEI. */
    public static java.util.Map<String, DeferredHolder<EntityType<?>, ? extends EntityType<?>>> byId() {
        java.util.Map<String, DeferredHolder<EntityType<?>, ? extends EntityType<?>>> map = new java.util.LinkedHashMap<>();
        map.put("chill", CHILL);
        map.put("miguel", MIGUEL);
        map.put("pikachu_empresario", PIKACHU_EMPRESARIO);
        map.put("cult_lovato", CULT_LOVATO);
        map.put("cult_owner", CULT_OWNER);
        map.put("herobrine", HEROBRINE);
        map.put("herobrine_warrior", HEROBRINE_WARRIOR);
        map.put("herobrine_mage", HEROBRINE_MAGE);
        map.put("herobrine_builder", HEROBRINE_BUILDER);
        map.put("herobrine_spy", HEROBRINE_SPY);
        map.put("herobrine_stalker", HEROBRINE_STALKER);
        map.put("srnadien", SRNADIEN);
        map.put("joanfo", JOANFO);
        map.put("goten", GOTEN);
        map.put("troe", TROE);
        map.put("mushashi", MUSHASHI);
        map.put("arrivedbog", ARRIVEDBOG);
        map.put("matheu", MATHEU);
        return map;
    }
}