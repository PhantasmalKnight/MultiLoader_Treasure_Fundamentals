package com.phantasmalknight.treasure_fundamentals.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

import java.util.Optional;

public class PruneStandardizedLootModifier extends LootModifier {
    public static final MapCodec<PruneStandardizedLootModifier> CODEC =
            RecordCodecBuilder.mapCodec(inst ->
                    codecStart(inst).apply(inst, PruneStandardizedLootModifier::new)
            );

    public PruneStandardizedLootModifier(Optional<Holder<LootItemCondition>> condition, int priority) {
        super(condition, priority);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        var tableKey = ResourceKey.create(Registries.LOOT_TABLE, context.getQueriedLootTableId());
        var entry = TreasureRegistry.CHEST_ENTRIES.get(tableKey);
        if (entry != null) {
            generatedLoot.removeIf(stack -> TreasureRegistry.shouldStrip(entry.tier(), stack.getItem()));
        }
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
