package com.phantasmalknight.treasure_fundamentals.loot;

import com.phantasmalknight.treasure_fundamentals.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public enum LootTier {
    TIER_1("tiers/tier_1.json"),
    TIER_1_5("tiers/tier_1_5"),
    TIER_2("tiers/tier_2"),
    TIER_3("tiers/tier_3"),
    TIER_3_5("tiers/tier_3_5"),
    TIER_5("tiers/tier_4");

    private final ResourceKey<LootTable> tableKey;

    LootTier(String path) {
        this.tableKey = ResourceKey.create(
                Registries.LOOT_TABLE,
                Identifier.fromNamespaceAndPath(Constants.MOD_ID, path)
        );
    }

    public ResourceKey<LootTable> TableKey() {
        return tableKey;
    }
}
