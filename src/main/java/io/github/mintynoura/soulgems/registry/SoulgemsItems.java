package io.github.mintynoura.soulgems.registry;

import io.github.mintynoura.soulgems.Soulgems;
import io.github.mintynoura.soulgems.util.SoulgemsConsumables;
import io.github.mintynoura.soulgems.util.SoulgemsItemIds;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class SoulgemsItems {
	public static final Item SOULGEM = register(SoulgemsItemIds.SOULGEM, Item::new,new Item.Properties());
	public static final Item STRENGTH_CANDY = register(SoulgemsItemIds.STRENGTH_CANDY, Item::new,new Item.Properties()
		.food(SoulgemsConsumables.STRENGTH_CANDY_FOOD, SoulgemsConsumables.STRENGTH_CANDY_EFFECT));
	public static final Item INVISIBILITY_CANDY = register(SoulgemsItemIds.INVISIBILITY_CANDY, Item::new,new Item.Properties()
		.food(SoulgemsConsumables.INVISIBILITY_CANDY_FOOD, SoulgemsConsumables.INVISIBILITY_CANDY_EFFECT));
	public static final Item RESISTANCE_CANDY = register(SoulgemsItemIds.RESISTANCE_CANDY, Item::new,new Item.Properties()
		.food(SoulgemsConsumables.RESISTANCE_CANDY_FOOD, SoulgemsConsumables.RESISTANCE_CANDY_EFFECT));

	public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties properties) {
		Item item = itemFactory.apply(properties.setId(itemKey));
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);
		return item;
	}

	public static void initialize() {}
}
