package com.phantasmalknight.treasure_fundamentals.loot;

import com.phantasmalknight.treasure_fundamentals.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.tags.TagKey;

import java.util.List;
import java.util.Map;
import java.util.Set;

public final class TreasureRegistry {
    public record ChestEntry(LootTier tier, List<ResourceKey<LootTable>> overlays) {
        public ChestEntry(LootTier tier) {
            this(tier, List.of());
        }
    }

    // ==================== TIER 1 ====================
    //Villager Profession & Structure Overlay Keys
    public static final ResourceKey<LootTable> FLAVOR_VILLAGE_SMITH = modTable("flavors/village_smith");
    public static final ResourceKey<LootTable> FLAVOR_VILLAGE_BUTCHER = modTable("flavors/village_butcher");
    public static final ResourceKey<LootTable> FLAVOR_VILLAGE_FLETCHER = modTable("flavors/village_fletcher");

    public static final ResourceKey<LootTable> EXCLUSIVE_BASTION_GOLD = modTable("exclusives/bastion_gold");
    public static final ResourceKey<LootTable> EXCLUSIVE_UPGRADE_100 = modTable("exclusives/upgrade_template_100");
    public static final ResourceKey<LootTable> EXCLUSIVE_UPGRADE_50 = modTable("exclusives/upgrade_template_50");
    public static final ResourceKey<LootTable> EXCLUSIVE_UPGRADE_25 = modTable("exclusives/upgrade_template_25");
    public static final ResourceKey<LootTable> EXCLUSIVE_UPGRADE_5 = modTable("exclusives/upgrade_template_5");
    public static final ResourceKey<LootTable> EXCLUSIVE_WITHER_SKULL_25 = modTable("exclusives/wither_skull_25");


    public static final Map<ResourceKey<LootTable>, ChestEntry> CHEST_ENTRIES = Map.ofEntries(
            //Villager House and Extras
            Map.entry(vanillaChest("chests/village/village_plains_house"), entry(LootTier.TIER_1)),
            Map.entry(vanillaChest("chests/village/village_desert_house"), entry(LootTier.TIER_1)),
            Map.entry(vanillaChest("chests/village/village_savanna_house"), entry(LootTier.TIER_1)),
            Map.entry(vanillaChest("chests/village/village_snowy_house"), entry(LootTier.TIER_1)),
            Map.entry(vanillaChest("chests/village/village_taiga_house"), entry(LootTier.TIER_1)),
            Map.entry(vanillaChest("chests/village/village_cartographer"), entry(LootTier.TIER_1)),
            Map.entry(vanillaChest("chests/village/village_mason"), entry(LootTier.TIER_1)),
            Map.entry(vanillaChest("chests/village/village_temple"), entry(LootTier.TIER_1)),

            //Villager Professions with Flavor Overlays
            Map.entry(vanillaChest("chests/village/village_weaponsmith"), entry(LootTier.TIER_1, FLAVOR_VILLAGE_SMITH)),
            Map.entry(vanillaChest("chests/village/village_toolsmith"), entry(LootTier.TIER_1, FLAVOR_VILLAGE_SMITH)),
            Map.entry(vanillaChest("chests/village/village_armorer"), entry(LootTier.TIER_1, FLAVOR_VILLAGE_SMITH)),
            Map.entry(vanillaChest("chests/village/village_butcher"), entry(LootTier.TIER_1, FLAVOR_VILLAGE_BUTCHER)),
            Map.entry(vanillaChest("chests/village/village_fisher"), entry(LootTier.TIER_1, FLAVOR_VILLAGE_BUTCHER)),
            Map.entry(vanillaChest("chests/village/village_fletcher"), entry(LootTier.TIER_1, FLAVOR_VILLAGE_FLETCHER)),
            Map.entry(vanillaChest("chests/village/village_shepherd"), entry(LootTier.TIER_1, FLAVOR_VILLAGE_BUTCHER)),
            Map.entry(vanillaChest("chests/village/village_tannery"), entry(LootTier.TIER_1, FLAVOR_VILLAGE_FLETCHER)),

            //Miscellaneous Structures
            Map.entry(vanillaChest("chests/igloo_chest"), entry(LootTier.TIER_1)),
            Map.entry(vanillaChest("chests/abandoned_camp_common_chest"), entry(LootTier.TIER_1)),
            Map.entry(vanillaChest("barrels/abandoned_camp_barrel"), entry(LootTier.TIER_1)),

            // ==================== TIER 1.5 ====================
            Map.entry(vanillaChest("chests/desert_pyramid"), entry(LootTier.TIER_1_5)),
            Map.entry(vanillaChest("chests/jungle_temple"), entry(LootTier.TIER_1_5)),
            Map.entry(vanillaChest("chests/ruined_portal"), entry(LootTier.TIER_1_5)),
            Map.entry(vanillaChest("chests/shipwreck_map"), entry(LootTier.TIER_1_5)),
            Map.entry(vanillaChest("chests/shipwreck_supply"), entry(LootTier.TIER_1_5)),
            Map.entry(vanillaChest("chests/shipwreck_treasure"), entry(LootTier.TIER_1_5)),
            Map.entry(vanillaChest("chests/abandoned_camp_secret_chest"), entry(LootTier.TIER_1_5)),
            Map.entry(vanillaChest("chests/trial_chambers/entrance"), entry(LootTier.TIER_1_5)),
            Map.entry(vanillaChest("chests/trial_chambers/supply"), entry(LootTier.TIER_1_5)),

            // ==================== TIER 2 ====================
            Map.entry(vanillaChest("chests/simple_dungeon"), entry(LootTier.TIER_2)),
            Map.entry(vanillaChest("chests/abandoned_mineshaft"), entry(LootTier.TIER_2)),
            Map.entry(vanillaChest("chests/underwater_ruin_small"), entry(LootTier.TIER_2)),
            Map.entry(vanillaChest("chests/underwater_ruin_big"), entry(LootTier.TIER_2)),
            Map.entry(vanillaChest("chests/pillager_outpost"), entry(LootTier.TIER_2)),
            Map.entry(vanillaChest("chests/buried_treasure"), entry(LootTier.TIER_2)),
            Map.entry(vanillaChest("chests/trial_chambers/corridor"), entry(LootTier.TIER_2)),
            Map.entry(vanillaChest("chests/trial_chambers/intersection"), entry(LootTier.TIER_2)),
            Map.entry(vanillaChest("chests/trial_chambers/intersection_barrel"), entry(LootTier.TIER_2)),

            // ==================== TIER 3 ====================
            Map.entry(vanillaChest("chests/nether_bridge"), entry(LootTier.TIER_3, EXCLUSIVE_WITHER_SKULL_25)),
            Map.entry(vanillaChest("chests/stronghold_corridor"), entry(LootTier.TIER_3)),
            Map.entry(vanillaChest("chests/stronghold_crossing"), entry(LootTier.TIER_3)),
            Map.entry(vanillaChest("chests/stronghold_library"), entry(LootTier.TIER_3)),
            Map.entry(vanillaChest("chests/woodland_mansion"), entry(LootTier.TIER_3)),
            Map.entry(vanillaChest("chests/trial_chambers/reward"), entry(LootTier.TIER_3)),

            // ==================== TIER 3.5 ====================
            Map.entry(vanillaChest("chests/trial_chambers/reward_ominous"), entry(LootTier.TIER_3_5)),

            // ==================== TIER 4 ====================
            Map.entry(vanillaChest("chests/bastion_treasure"),
                    entry(LootTier.TIER_4, EXCLUSIVE_BASTION_GOLD, EXCLUSIVE_UPGRADE_100, EXCLUSIVE_WITHER_SKULL_25)),
            Map.entry(vanillaChest("chests/bastion_bridge"),
                    entry(LootTier.TIER_4, EXCLUSIVE_BASTION_GOLD, EXCLUSIVE_UPGRADE_5, EXCLUSIVE_WITHER_SKULL_25)),
            Map.entry(vanillaChest("chests/bastion_hoglin_stable"),
                    entry(LootTier.TIER_4, EXCLUSIVE_BASTION_GOLD, EXCLUSIVE_UPGRADE_5, EXCLUSIVE_WITHER_SKULL_25)),
            Map.entry(vanillaChest("chests/bastion_other"),
                    entry(LootTier.TIER_4, EXCLUSIVE_BASTION_GOLD, EXCLUSIVE_UPGRADE_5, EXCLUSIVE_WITHER_SKULL_25)),
            Map.entry(vanillaChest("chests/ancient_city"), entry(LootTier.TIER_4, EXCLUSIVE_UPGRADE_50)),
            Map.entry(vanillaChest("chests/end_city_treasure"), entry(LootTier.TIER_4, EXCLUSIVE_UPGRADE_25))

            );

    public static final TagKey<Item> STANDARDIZED_TAG =
            TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "standardized_items"));

    public static final TagKey<Item> HIGH_TIER_JUNK_TAG =
            TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "high_tier_junk_items"));

    public static final Set<Item> STANDARDIZED_ITEMS = Set.of(
            //Ores, Ingots, Gems & Nuggets
            Items.COAL,
            Items.CHARCOAL,
            Items.RAW_COPPER,
            Items.COPPER_INGOT,
            Items.RAW_IRON,
            Items.IRON_INGOT,
            Items.IRON_NUGGET,
            Items.RAW_GOLD,
            Items.GOLD_INGOT,
            Items.GOLD_NUGGET,
            Items.EMERALD,
            Items.DIAMOND,
            Items.NETHERITE_SCRAP,
            Items.NETHERITE_INGOT,
            Items.LAPIS_LAZULI,
            Items.REDSTONE,
            Items.OBSIDIAN,


            //Controlled Upgrade Template Drops
            Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE,


            //Utility
            Items.BUCKET,


            //Weapons
            Items.STONE_SWORD,
            Items.COPPER_SWORD,
            Items.IRON_SWORD,
            Items.GOLDEN_SWORD,
            Items.DIAMOND_SWORD,
            Items.STONE_SPEAR,
            Items.COPPER_SPEAR,
            Items.IRON_SPEAR,
            Items.GOLDEN_SPEAR,
            Items.DIAMOND_SPEAR,
            Items.BOW,
            Items.HEAVY_CORE,


            //Tools
            Items.STONE_PICKAXE,
            Items.STONE_AXE,
            Items.STONE_SHOVEL,
            Items.STONE_HOE,
            Items.COPPER_PICKAXE,
            Items.COPPER_AXE,
            Items.COPPER_SHOVEL,
            Items.COPPER_HOE,
            Items.IRON_PICKAXE,
            Items.IRON_AXE,
            Items.IRON_SHOVEL,
            Items.IRON_HOE,
            Items.DIAMOND_PICKAXE,
            Items.DIAMOND_AXE,
            Items.DIAMOND_SHOVEL,
            Items.DIAMOND_HOE,


            //Armor
            Items.LEATHER_HELMET,
            Items.LEATHER_CHESTPLATE,
            Items.LEATHER_LEGGINGS,
            Items.LEATHER_BOOTS,
            Items.CHAINMAIL_HELMET,
            Items.CHAINMAIL_CHESTPLATE,
            Items.CHAINMAIL_LEGGINGS,
            Items.CHAINMAIL_BOOTS,
            Items.COPPER_HELMET,
            Items.COPPER_CHESTPLATE,
            Items.COPPER_LEGGINGS,
            Items.COPPER_BOOTS,
            Items.IRON_HELMET,
            Items.IRON_CHESTPLATE,
            Items.IRON_LEGGINGS,
            Items.IRON_BOOTS,
            Items.GOLDEN_HELMET,
            Items.GOLDEN_CHESTPLATE,
            Items.GOLDEN_LEGGINGS,
            Items.GOLDEN_BOOTS,
            Items.DIAMOND_HELMET,
            Items.DIAMOND_CHESTPLATE,
            Items.DIAMOND_LEGGINGS,
            Items.DIAMOND_BOOTS,
            Items.LEATHER_HORSE_ARMOR,
            Items.COPPER_HORSE_ARMOR,
            Items.IRON_HORSE_ARMOR,
            Items.GOLDEN_HORSE_ARMOR,
            Items.DIAMOND_HORSE_ARMOR,



            //Consumables
            Items.BREAD,
            Items.APPLE,
            Items.POTATO,
            Items.BAKED_POTATO,
            Items.POISONOUS_POTATO,
            Items.CARROT,
            Items.GOLDEN_CARROT,
            Items.WHEAT,
            Items.BEETROOT,
            Items.WHEAT_SEEDS,
            Items.BEETROOT_SEEDS,
            Items.PUMPKIN_SEEDS,
            Items.MELON_SEEDS,
            Items.MELON_SLICE,
            Items.SWEET_BERRIES,
            Items.GLOW_BERRIES,
            Items.BEEF,
            Items.PORKCHOP,
            Items.CHICKEN,
            Items.MUTTON,
            Items.RABBIT,
            Items.COOKED_BEEF,
            Items.COOKED_PORKCHOP,
            Items.COOKED_CHICKEN,
            Items.COOKED_MUTTON,
            Items.COOKED_RABBIT,
            Items.GOLDEN_APPLE,
            Items.ENCHANTED_GOLDEN_APPLE
    );

    public static final Set<Item> HIGH_TIER_JUNK_ITEM = Set.of(
            Items.ROTTEN_FLESH,
            Items.BONE,
            Items.STRING,
            Items.SPIDER_EYE,
            Items.GUNPOWDER
    );

    public static boolean shouldStrip(LootTier tier, Item item) {
        var holder = item.builtInRegistryHolder();
        if (holder.is(STANDARDIZED_TAG)) {
            return true;
        }

        boolean isHighTier =
                tier == LootTier.TIER_3 ||
                tier == LootTier.TIER_3_5 ||
                tier == LootTier.TIER_4;
        return isHighTier && (holder.is(HIGH_TIER_JUNK_TAG));
    }

    private static ChestEntry entry(LootTier tier, ResourceKey<LootTable>... overlays) {
        return new ChestEntry(tier, List.of(overlays));
    }

    private static ResourceKey<LootTable> modTable(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(Constants.MOD_ID, path));
    }

    private static ResourceKey<LootTable> vanillaChest(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.withDefaultNamespace(path));
    }

    private TreasureRegistry() {}
}
