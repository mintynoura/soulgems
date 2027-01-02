package io.github.mintynoura.soulgems.datagen;

import io.github.mintynoura.soulgems.registry.SoulgemsItems;
import io.github.mintynoura.soulgems.registry.SoulgemsLootTables;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class SoulgemsLootTableProvider extends SimpleFabricLootTableSubProvider {
	public SoulgemsLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture, LootContextParamSets.ENTITY);
	}

	@Override
	public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> biConsumer) {
		biConsumer.accept(SoulgemsLootTables.ALLAY_BRUSH, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.setRolls(ContextIntProviders.exactly(1))
				.add(LootItem.lootTableItem(SoulgemsItems.PIXIE_DUST)
					.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))))));
		biConsumer.accept(SoulgemsLootTables.ALLAY_SHED, LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.setRolls(ContextIntProviders.exactly(1))
				.add(LootItem.lootTableItem(SoulgemsItems.PIXIE_DUST)
					.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2))))));
	}

	@Override
	public void run() {
		this.generate((lootTableResourceKey, builder) -> {});
	}
}
