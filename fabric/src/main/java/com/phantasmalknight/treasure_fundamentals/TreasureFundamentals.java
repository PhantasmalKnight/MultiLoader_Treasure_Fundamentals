package com.phantasmalknight.treasure_fundamentals;

import com.phantasmalknight.treasure_fundamentals.loot.LootTier;
import com.phantasmalknight.treasure_fundamentals.loot.TreasureRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;

public class TreasureFundamentals implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();

        LootTableEvents.REPLACE.register(
                (key, original, source, holder) -> {
                    if (!source.isBuiltin()) return null;

                    var entry = TreasureRegistry.CHEST_ENTRIES.get(key);
                    if (entry == null) return null;

                    for (LootPool pool : original.pools) {
                        var filtered = new java.util.ArrayList<>(pool.entries);
                        filtered.removeIf(poolEntry ->
                                poolEntry instanceof LootItem lootItem &&
                                        TreasureRegistry.shouldStrip(entry.tier(), lootItem.item.value())
                        );
                        pool.entries = java.util.List.copyOf(filtered);
                    }

                    var lookup = holder.lookupOrThrow(Registries.LOOT_TABLE);
                    var updatedPools = new java.util.ArrayList<>(original.pools);
                    updatedPools.add(
                            LootPool.lootPool().add(NestedLootTable.lootTableReference(
                                    lookup.getOrThrow(entry.tier().tableKey()))).build()
                    );
                    for (var overlayKey : entry.overlays()) {
                        updatedPools.add(
                                LootPool.lootPool().add(NestedLootTable.lootTableReference(
                                        lookup.getOrThrow(overlayKey))).build()
                        );
                    }

                    original.pools = java.util.List.copyOf(updatedPools);
                    return original;
                });
    }
}
