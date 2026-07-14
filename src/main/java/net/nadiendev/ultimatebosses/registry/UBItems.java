package net.nadiendev.ultimatebosses.registry;

import net.minecraft.world.item.Item;
import net.nadiendev.ultimatebosses.UltimateBosses;
import net.nadiendev.ultimatebosses.item.BossSummonCrystalItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;

public class UBItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(BuiltInRegistries.ITEM, UltimateBosses.MOD_ID);

    public static final DeferredHolder<Item, Item> CURSED_DIAMOND = ITEMS.register("cursed_diamond",
            () -> new Item(new Item.Properties().rarity(net.minecraft.world.item.Rarity.EPIC).fireResistant()));

    // ---- Summon crystals: main story bosses ----

    public static final DeferredHolder<Item, Item> CHILL_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_chill",
            () -> new BossSummonCrystalItem(UBEntities.CHILL, new Item.Properties()));

    public static final DeferredHolder<Item, Item> MIGUEL_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_miguel",
            () -> new BossSummonCrystalItem(UBEntities.MIGUEL, new Item.Properties()));

    public static final DeferredHolder<Item, Item> PIKACHU_EMPRESARIO_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_pikachu_empresario",
            () -> new BossSummonCrystalItem(UBEntities.PIKACHU_EMPRESARIO, new Item.Properties()));

    public static final DeferredHolder<Item, Item> CULT_LOVATO_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_cult_lovato",
            () -> new BossSummonCrystalItem(UBEntities.CULT_LOVATO, new Item.Properties()));

    public static final DeferredHolder<Item, Item> CULT_OWNER_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_cult_owner",
            () -> new BossSummonCrystalItem(UBEntities.CULT_OWNER, new Item.Properties()));

    public static final DeferredHolder<Item, Item> HEROBRINE_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_herobrine",
            () -> new BossSummonCrystalItem(UBEntities.HEROBRINE, new Item.Properties()));

    // ---- Summon crystals: Herobrine's minions ----

    public static final DeferredHolder<Item, Item> HEROBRINE_WARRIOR_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_herobrine_warrior",
            () -> new BossSummonCrystalItem(UBEntities.HEROBRINE_WARRIOR, new Item.Properties()));

    public static final DeferredHolder<Item, Item> HEROBRINE_MAGE_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_herobrine_mage",
            () -> new BossSummonCrystalItem(UBEntities.HEROBRINE_MAGE, new Item.Properties()));

    public static final DeferredHolder<Item, Item> HEROBRINE_BUILDER_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_herobrine_builder",
            () -> new BossSummonCrystalItem(UBEntities.HEROBRINE_BUILDER, new Item.Properties()));

    public static final DeferredHolder<Item, Item> HEROBRINE_SPY_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_herobrine_spy",
            () -> new BossSummonCrystalItem(UBEntities.HEROBRINE_SPY, new Item.Properties()));

    public static final DeferredHolder<Item, Item> HEROBRINE_STALKER_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_herobrine_stalker",
            () -> new BossSummonCrystalItem(UBEntities.HEROBRINE_STALKER, new Item.Properties()));

    // ---- Summon crystals: community bosses ----

    public static final DeferredHolder<Item, Item> SRNADIEN_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_nadien",
            () -> new BossSummonCrystalItem(UBEntities.SRNADIEN, new Item.Properties()));

    public static final DeferredHolder<Item, Item> JOANFO_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_joanfo",
            () -> new BossSummonCrystalItem(UBEntities.JOANFO, new Item.Properties()));

    public static final DeferredHolder<Item, Item> GOTEN_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_goten",
            () -> new BossSummonCrystalItem(UBEntities.GOTEN, new Item.Properties()));

    public static final DeferredHolder<Item, Item> TROE_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_troe",
            () -> new BossSummonCrystalItem(UBEntities.TROE, new Item.Properties()));

    public static final DeferredHolder<Item, Item> MUSHASHI_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_mushashi",
            () -> new BossSummonCrystalItem(UBEntities.MUSHASHI, new Item.Properties()));

    public static final DeferredHolder<Item, Item> ARRIVEDBOG_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_arrived",
            () -> new BossSummonCrystalItem(UBEntities.ARRIVEDBOG, new Item.Properties()));

    public static final DeferredHolder<Item, Item> MATHEU_SUMMON_CRYSTAL = ITEMS.register("summon_crystal_matheu",
            () -> new BossSummonCrystalItem(UBEntities.MATHEU, new Item.Properties()));
}