package net.nadiendev.ultimatebosses.config;

import net.neoforged.neoforge.common.ModConfigSpec;


public class UBConfig {

    public static final ModConfigSpec SPEC;

    // ---- Boss damage ----
    public static final ModConfigSpec.IntValue CHILL_DAMAGE;
    public static final ModConfigSpec.IntValue MIGUEL_DAMAGE;
    public static final ModConfigSpec.IntValue PIKACHU_DAMAGE;
    public static final ModConfigSpec.IntValue CULT_LOVATO_DAMAGE;
    public static final ModConfigSpec.IntValue CULT_OWNER_DAMAGE;
    public static final ModConfigSpec.IntValue COMMUNITY_BOSS_DAMAGE;

    // ---- Boss health ----
    public static final ModConfigSpec.DoubleValue CHILL_HEALTH;
    public static final ModConfigSpec.DoubleValue MIGUEL_HEALTH;
    public static final ModConfigSpec.DoubleValue PIKACHU_HEALTH;
    public static final ModConfigSpec.DoubleValue CULT_LOVATO_HEALTH;
    public static final ModConfigSpec.DoubleValue CULT_OWNER_HEALTH;
    public static final ModConfigSpec.DoubleValue COMMUNITY_BOSS_HEALTH;
    public static final ModConfigSpec.DoubleValue HEROBRINE_HEALTH;

    // ---- Spawn chances ----
    public static final ModConfigSpec.DoubleValue CULT_LOVATO_IGLOO_CHANCE;
    public static final ModConfigSpec.DoubleValue CULT_OWNER_IGLOO_CHANCE;
    public static final ModConfigSpec.DoubleValue ILLUSIONER_NATURAL_SPAWN_CHANCE;
    public static final ModConfigSpec.DoubleValue NETHER_STRUCTURE_OVERWORLD_CHANCE;
    public static final ModConfigSpec.DoubleValue SURVIVOR_BASE_SPAWN_CHANCE;

    // ---- Blood Moon ----
    public static final ModConfigSpec.IntValue BLOOD_MOON_INTERVAL_NIGHTS;
    public static final ModConfigSpec.DoubleValue BLOOD_MOON_STAT_MULTIPLIER;
    public static final ModConfigSpec.BooleanValue BLOOD_MOON_AFFECTS_HEALTH;
    public static final ModConfigSpec.BooleanValue BLOOD_MOON_AFFECTS_DAMAGE;
    public static final ModConfigSpec.BooleanValue BLOOD_MOON_AFFECTS_SPEED;
    public static final ModConfigSpec.BooleanValue BLOOD_MOON_AFFECTS_ARMOR;

    // ---- Equipment bonuses ----
    public static final ModConfigSpec.BooleanValue NETHERITE_BONUS_ENABLED;
    public static final ModConfigSpec.IntValue NETHERITE_SPEED_AMPLIFIER;
    public static final ModConfigSpec.IntValue NETHERITE_HASTE_AMPLIFIER;
    public static final ModConfigSpec.BooleanValue STONE_PENALTY_ENABLED;
    public static final ModConfigSpec.IntValue STONE_SLOWNESS_AMPLIFIER;
    public static final ModConfigSpec.IntValue STONE_HEALTH_BOOST_AMPLIFIER;

    // ---- Rituals / Herobrine ----
    public static final ModConfigSpec.BooleanValue RITUAL_REQUIRES_STRUCTURE;
    public static final ModConfigSpec.ConfigValue<String> HEROBRINE_SUMMON_ITEM;
    public static final ModConfigSpec.BooleanValue HEROBRINE_ENABLED;

    // ---- Commands ----
    public static final ModConfigSpec.IntValue COMMAND_PERMISSION_LEVEL;

    // ---- Drops (item ids, overridable) ----
    public static final ModConfigSpec.ConfigValue<String> SRNADIEN_DROP;
    public static final ModConfigSpec.ConfigValue<String> JOANFO_DROP;
    public static final ModConfigSpec.ConfigValue<String> GOTEN_DROP;
    public static final ModConfigSpec.ConfigValue<String> TROE_DROP;
    public static final ModConfigSpec.ConfigValue<String> MUSHASHI_DROP;
    public static final ModConfigSpec.ConfigValue<String> ARRIVEDBOG_DROP;
    public static final ModConfigSpec.ConfigValue<String> MATHEU_DROP;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("boss_damage");
        CHILL_DAMAGE = builder.comment("Damage dealt by El Chico Chill de Cojones").defineInRange("chillDamage", 30, 0, 1000);
        MIGUEL_DAMAGE = builder.comment("Damage dealt by Medio Pana Miguel").defineInRange("miguelDamage", 57, 0, 1000);
        PIKACHU_DAMAGE = builder.comment("Damage dealt by Pikachu Empresario").defineInRange("pikachuDamage", 250, 0, 2000);
        CULT_LOVATO_DAMAGE = builder.comment("Damage dealt by The Cult Lovato Boss").defineInRange("cultLovatoDamage", 15, 0, 1000);
        CULT_OWNER_DAMAGE = builder.comment("Damage dealt by The Cult Owner Boss").defineInRange("cultOwnerDamage", 55, 0, 1000);
        COMMUNITY_BOSS_DAMAGE = builder.comment("Damage dealt by all community bosses").defineInRange("communityBossDamage", 70, 0, 1000);
        builder.pop();

        builder.push("boss_health");
        CHILL_HEALTH = builder.defineInRange("chillHealth", 120.0, 1.0, 100000.0);
        MIGUEL_HEALTH = builder.defineInRange("miguelHealth", 200.0, 1.0, 100000.0);
        PIKACHU_HEALTH = builder.defineInRange("pikachuHealth", 500.0, 1.0, 100000.0);
        CULT_LOVATO_HEALTH = builder.defineInRange("cultLovatoHealth", 150.0, 1.0, 100000.0);
        CULT_OWNER_HEALTH = builder.defineInRange("cultOwnerHealth", 350.0, 1.0, 100000.0);
        COMMUNITY_BOSS_HEALTH = builder.defineInRange("communityBossHealth", 300.0, 1.0, 100000.0);
        HEROBRINE_HEALTH = builder.defineInRange("herobrineHealth", 666.0, 1.0, 100000.0);
        builder.pop();

        builder.push("spawn_chances");
        CULT_LOVATO_IGLOO_CHANCE = builder.comment("Chance (0-1) an igloo in Cherry Grove spawns the Cult Lovato boss")
                .defineInRange("cultLovatoIglooChance", 0.15, 0.0, 1.0);
        CULT_OWNER_IGLOO_CHANCE = builder.comment("Chance (0-1) an igloo in Swamp spawns the Cult Owner boss")
                .defineInRange("cultOwnerIglooChance", 0.10, 0.0, 1.0);
        ILLUSIONER_NATURAL_SPAWN_CHANCE = builder.comment("Chance (0-1) an Illusioner spawns naturally in any Overworld biome")
                .defineInRange("illusionerNaturalSpawnChance", 0.02, 0.0, 1.0);
        NETHER_STRUCTURE_OVERWORLD_CHANCE = builder.comment("Percent chance (0-100) for Nether structures to generate in the Overworld")
                .defineInRange("netherStructureOverworldChancePercent", 0.01, 0.0, 100.0);
        SURVIVOR_BASE_SPAWN_CHANCE = builder.comment("Chance (0-1) per chunk region for a survivor base to generate")
                .defineInRange("survivorBaseSpawnChance", 0.005, 0.0, 1.0);
        builder.pop();

        builder.push("blood_moon");
        BLOOD_MOON_INTERVAL_NIGHTS = builder.comment("Every how many in-game nights a Blood Moon occurs")
                .defineInRange("intervalNights", 5, 1, 1000);
        BLOOD_MOON_STAT_MULTIPLIER = builder.comment("Stat multiplier applied to hostile mobs during Blood Moon (0.30 = +30%)")
                .defineInRange("statMultiplier", 0.30, 0.0, 10.0);
        BLOOD_MOON_AFFECTS_HEALTH = builder.define("affectsHealth", true);
        BLOOD_MOON_AFFECTS_DAMAGE = builder.define("affectsDamage", true);
        BLOOD_MOON_AFFECTS_SPEED = builder.define("affectsSpeed", true);
        BLOOD_MOON_AFFECTS_ARMOR = builder.define("affectsArmor", true);
        builder.pop();

        builder.push("equipment_bonuses");
        NETHERITE_BONUS_ENABLED = builder.define("netheriteBonusEnabled", true);
        NETHERITE_SPEED_AMPLIFIER = builder.comment("Amplifier level for Speed (3 = Speed IV)")
                .defineInRange("netheriteSpeedAmplifier", 3, 0, 10);
        NETHERITE_HASTE_AMPLIFIER = builder.comment("Amplifier level for Haste (3 = Haste IV)")
                .defineInRange("netheriteHasteAmplifier", 3, 0, 10);
        STONE_PENALTY_ENABLED = builder.define("stonePenaltyEnabled", true);
        STONE_SLOWNESS_AMPLIFIER = builder.comment("Amplifier level for Slowness (3 = Slowness IV)")
                .defineInRange("stoneSlownessAmplifier", 3, 0, 10);
        STONE_HEALTH_BOOST_AMPLIFIER = builder.comment("Amplifier level for Health Boost (0 = Health Boost I)")
                .defineInRange("stoneHealthBoostAmplifier", 0, 0, 10);
        builder.pop();

        builder.push("rituals");
        RITUAL_REQUIRES_STRUCTURE = builder.comment("Whether the Herobrine altar structure must be valid before summoning")
                .define("ritualRequiresStructure", true);
        HEROBRINE_SUMMON_ITEM = builder.comment("Item id used to summon Herobrine on the altar (default: Cursed Diamond)")
                .define("herobrineSummonItem", "ultimatebosses:cursed_diamond");
        HEROBRINE_ENABLED = builder.define("herobrineEnabled", true);
        builder.pop();

        builder.push("commands");
        COMMAND_PERMISSION_LEVEL = builder.comment("Permission level required for all /uboss commands")
                .defineInRange("permissionLevel", 4, 0, 4);
        builder.pop();

        builder.push("drops");
        SRNADIEN_DROP = builder.define("srNadienDrop", "minecraft:nether_star");
        JOANFO_DROP = builder.define("joanFoDrop", "minecraft:enchanted_golden_apple");
        GOTEN_DROP = builder.define("gotenDrop", "minecraft:kelp");
        TROE_DROP = builder.define("troeDrop", "minecraft:spyglass");
        MUSHASHI_DROP = builder.define("mushashiDrop", "minecraft:hay_block");
        ARRIVEDBOG_DROP = builder.define("arrivedBogDrop", "minecraft:cactus");
        MATHEU_DROP = builder.define("matheuDrop", "minecraft:nautilus_shell");
        builder.pop();

        SPEC = builder.build();
    }
}
