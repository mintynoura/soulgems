package io.github.mintynoura.soulgems.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.trading.VillagerTrade;

import java.util.concurrent.CompletableFuture;

public class SoulgemsTradeTagsProvider extends FabricTagsProvider<VillagerTrade> {
	public SoulgemsTradeTagsProvider(FabricPackOutput output, ResourceKey<? extends Registry<VillagerTrade>> registryKey, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, Registries.VILLAGER_TRADE, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider registries) {

	}
}
