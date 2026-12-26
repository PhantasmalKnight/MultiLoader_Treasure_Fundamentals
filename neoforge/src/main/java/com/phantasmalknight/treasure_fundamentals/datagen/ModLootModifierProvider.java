package com.phantasmalknight.treasure_fundamentals.datagen;

import com.phantasmalknight.treasure_fundamentals.loot.PruneStandardizedLootModifier;
import com.phantasmalknight.treasure_fundamentals.loot.TreasureRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ModLootModifierProvider extends GlobalLootModifierProvider {
    public ModLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void start() {
        this.add("prune_standardized", new PruneStandardizedLootModifier(Optional.empty(), 2000));

        TreasureRegistry.CHEST_ENTRIES.forEach((targetTable, entry) -> {
            String baseName = targetTable.identifier().getPath().replace('/','_');
            var condition = Optional.of(Holder.direct(
                    LootTableIdCondition.builder(targetTable.identifier()).build()
            ));

            this.add(
                    "inject_" + baseName + "_" + entry.tier().name().toLowerCase(),
                    new AddTableLootModifier(condition, 0, entry.tier().tableKey())
            );

            for (var overlayKey : entry.overlays()) {
                String overlayName = overlayKey.identifier().getPath().replace('/','_');
                this.add(
                        "inject_" + baseName + "_" + overlayName,
                        new AddTableLootModifier(condition, 0, overlayKey)
                );
            }
        });
    }
}
