package io.github.mintynoura.soulgems.registry;

import io.github.mintynoura.soulgems.Soulgems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class SoulgemsLootTables {
	public static final ResourceKey<LootTable> ALLAY_BRUSH = create("allay_brush");
	public static final ResourceKey<LootTable> ALLAY_SHED = create("allay_shed");

	public static ResourceKey<LootTable> create(String name) {
		return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(Soulgems.ID, name));
	}
	public static void initialize() {}
}
