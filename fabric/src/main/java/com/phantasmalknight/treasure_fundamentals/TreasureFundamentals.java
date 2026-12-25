package com.phantasmalknight.treasure_fundamentals;

import com.mojang.serialization.MapCodec;
import com.phantasmalknight.treasure_fundamentals.loot.LootTier;
import com.phantasmalknight.treasure_fundamentals.loot.TreasureRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;

public class TreasureFundamentals implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();

        LootTableEvents.REPLACE.register((key, original, source, holder) -> {
            if (!source.isBuiltin()) return null;

            var entry = TreasureRegistry.CHEST_ENTRIES.get(key);
            if (entry == null) return null;

            LootItemFunction stripVanilla = new LootItemFunction() {
                @Override
                public void validate(ValidationContext context) {
                }

                @Override
                public ItemStack apply(ItemStack stack, LootContext context) {
                    return TreasureRegistry.shouldStrip(entry.tier(), stack.getItem()) ? ItemStack.EMPTY : stack;
                }

                @Override
                public MapCodec<? extends LootItemFunction> codec() {
                    return null;
                }
            };

            for (LootPool pool : original.pools) {
                var existing = pool.modifier;
                LootItemFunction composed = new LootItemFunction() {
                    @Override
                    public void validate(ValidationContext context) {
                    }

                    @Override
                    public ItemStack apply(ItemStack stack, LootContext context) {
                        ItemStack processed = existing.isPresent() ? existing.get().value().apply(stack, context) : stack;
                        return stripVanilla.apply(processed, context);
                    }

                    @Override
                    public MapCodec<? extends LootItemFunction> codec() {
                        return null;
                    }
                };
                pool.modifier = java.util.Optional.of(net.minecraft.core.Holder.direct(composed));
            }

            var tableLookup = holder.lookupOrThrow(Registries.LOOT_TABLE);
            var updatedPools = new java.util.ArrayList<>(original.pools);
            updatedPools.add(
                    LootPool.lootPool().add(NestedLootTable.lootTableReference(tableLookup.getOrThrow(entry.tier().tableKey()))).build()
            );
            for (var overlayKey : entry.overlays()) {
                updatedPools.add(
                        LootPool.lootPool().add(NestedLootTable.lootTableReference(tableLookup.getOrThrow(overlayKey))).build()
                );
            }
            original.pools = java.util.List.copyOf(updatedPools);

            return original;
        });



    }
}
