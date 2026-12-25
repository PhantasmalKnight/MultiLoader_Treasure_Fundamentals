package com.phantasmalknight.treasure_fundamentals.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.Map;

public class TreasureRegistry {
    public static final Map<ResourceKey<LootTable>, LootTier> CHEST_TIERS = Map.of(
            vanillaChest("chests/village/village_plains_house"), LootTier.TIER_1
    );

    private static ResourceKey<LootTable> vanillaChest(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.withDefaultNamespace(path));
    }

    private TreasureRegistry() {}
}
