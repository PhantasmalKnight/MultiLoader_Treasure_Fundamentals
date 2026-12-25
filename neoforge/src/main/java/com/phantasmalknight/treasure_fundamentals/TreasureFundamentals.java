package com.phantasmalknight.treasure_fundamentals;

import com.mojang.serialization.MapCodec;
import com.phantasmalknight.treasure_fundamentals.datagen.ModLootModifierProvider;
import com.phantasmalknight.treasure_fundamentals.loot.PruneStandardizedLootModifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

@Mod(Constants.MOD_ID)
public class TreasureFundamentals {

    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Constants.MOD_ID);

    public static final Supplier<MapCodec<PruneStandardizedLootModifier>> PRUNE_STANDARDIZED =
            LOOT_MODIFIERS.register("prune_standardized", () -> PruneStandardizedLootModifier.CODEC);

    public TreasureFundamentals(IEventBus eventBus) {
        LOOT_MODIFIERS.register(eventBus);
        eventBus.addListener(this::gatherClientData);
        eventBus.addListener(this::gatherServerData);

        Constants.LOG.info("Hello NeoForge world!");
        CommonClass.init();
    }

    private void gatherServerData(net.neoforged.neoforge.data.event.GatherDataEvent.Server event) {
        event.addProvider(ModLootModifierProvider::new);
    }

    private void gatherClientData(net.neoforged.neoforge.data.event.GatherDataEvent.Client event) {
        event.addProvider(ModLootModifierProvider::new);
    }
}