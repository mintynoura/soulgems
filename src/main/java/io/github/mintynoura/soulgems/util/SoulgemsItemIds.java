package io.github.mintynoura.soulgems.util;

import io.github.mintynoura.soulgems.Soulgems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class SoulgemsItemIds {
	public static final ResourceKey<Item> SOULGEM = create("soulgem");
	public static final ResourceKey<Item> BRIGHT_SOULGEM = create("bright_soulgem");
	public static final ResourceKey<Item> GLEAMING_SOULGEM = create("gleaming_soulgem");
	public static final ResourceKey<Item> AMITY_SOULGEM = create("amity_soulgem");
	public static final ResourceKey<Item> LOOTER_COIN = create("looter_coin");
	public static final ResourceKey<Item> SHINY_LOOTER_COIN = create("shiny_looter_coin");
	public static final ResourceKey<Item> PIXIE_DUST = create("pixie_dust");
	public static final ResourceKey<Item> STRENGTH_CANDY = create("strength_candy");
	public static final ResourceKey<Item> STEALTH_CANDY = create("stealth_candy");
	public static final ResourceKey<Item> STALWART_CANDY = create("stalwart_candy");
	public static final ResourceKey<Item> RESISTANCE_CANDY = create("resistance_candy");
	public static final ResourceKey<Item> DAREDEVIL_CANDY = create("daredevil_candy");

	public static ResourceKey<Item> create(String name) {
		return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Soulgems.ID, name));
	}
}
