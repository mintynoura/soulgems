package io.github.mintynoura.soulgems.util;

import io.github.mintynoura.soulgems.Soulgems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class SoulgemsItemIds {
	public static ResourceKey<Item> create(String name) {
		return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Soulgems.ID, name));
	}
}
