package io.github.mintynoura.soulgems.datagen;

import io.github.mintynoura.soulgems.registry.SoulgemsItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class SoulgemsModelProvider extends FabricModelProvider {
	public SoulgemsModelProvider(FabricPackOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

	}

	@Override
	public void generateItemModels(ItemModelGenerators itemModelGenerators) {
		itemModelGenerators.generateFlatItem(SoulgemsItems.SOULGEM, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.BRIGHT_SOULGEM, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.GLEAMING_SOULGEM, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.AMITY_SOULGEM, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.LOOTER_COIN, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.SHINY_LOOTER_COIN, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.PIXIE_DUST, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.STRENGTH_CANDY, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.STEALTH_CANDY, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.STALWART_CANDY, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.RESISTANCE_CANDY, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(SoulgemsItems.DAREDEVIL_CANDY, ModelTemplates.FLAT_ITEM);
	}
}
