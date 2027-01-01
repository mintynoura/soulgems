package io.github.mintynoura.soulgems.registry;

import io.github.mintynoura.soulgems.item.component.UseSoulgemComponent;
import io.github.mintynoura.soulgems.util.SoulgemsConsumables;
import io.github.mintynoura.soulgems.util.SoulgemsItemIds;
import net.fabricmc.fabric.api.event.player.ItemEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.Function;

public class SoulgemsItems {
	public static final Item SOULGEM = register(SoulgemsItemIds.SOULGEM, Item::new,new Item.Properties()
		.component(SoulgemsComponents.USE_SOULGEM, UseSoulgemComponent.builder().consumeEffect(SoulgemsConsumables.SOULGEM_EFFECT).build()));
	public static final Item BRIGHT_SOULGEM = register(SoulgemsItemIds.BRIGHT_SOULGEM, Item::new,new Item.Properties()
		.component(SoulgemsComponents.USE_SOULGEM, UseSoulgemComponent.builder().consumeEffect(SoulgemsConsumables.BRIGHT_SOULGEM_EFFECT).build()));
	public static final Item GLEAMING_SOULGEM = register(SoulgemsItemIds.GLEAMING_SOULGEM, Item::new,new Item.Properties()
		.component(SoulgemsComponents.USE_SOULGEM, UseSoulgemComponent.builder().consumeEffect(SoulgemsConsumables.GLEAMING_SOULGEM_EFFECT).build()));
	public static final Item AMITY_SOULGEM = register(SoulgemsItemIds.AMITY_SOULGEM, Item::new,new Item.Properties()
		.component(SoulgemsComponents.USE_SOULGEM, UseSoulgemComponent.builder().consumeEffect(SoulgemsConsumables.AMITY_SOULGEM_EFFECT).ranged().radius(7.0f).build()));
	public static final Item LOOTER_COIN = register(SoulgemsItemIds.LOOTER_COIN, Item::new, new Item.Properties()
		.component(SoulgemsComponents.USE_SOULGEM, UseSoulgemComponent.builder().duration(20).sound(Holder.direct(SoulgemsSoundEvents.LOOTER_COIN_USE)).consumeEffect(SoulgemsConsumables.LOOTER_COIN_EFFECT).build()));
	public static final Item SHINY_LOOTER_COIN = register(SoulgemsItemIds.SHINY_LOOTER_COIN, Item::new, new Item.Properties()
		.component(SoulgemsComponents.USE_SOULGEM, UseSoulgemComponent.builder().duration(20).sound(Holder.direct(SoulgemsSoundEvents.LOOTER_COIN_USE)).consumeEffect(SoulgemsConsumables.SHINY_LOOTER_COIN_EFFECT).build()));
	public static final Item PIXIE_DUST = register(SoulgemsItemIds.PIXIE_DUST, Item::new, new Item.Properties());
	public static final Item STRENGTH_CANDY = register(SoulgemsItemIds.STRENGTH_CANDY, Item::new,new Item.Properties()
		.food(SoulgemsConsumables.STRENGTH_CANDY_FOOD, SoulgemsConsumables.STRENGTH_CANDY_EFFECT));
	public static final Item STEALTH_CANDY = register(SoulgemsItemIds.STEALTH_CANDY, Item::new,new Item.Properties()
		.food(SoulgemsConsumables.STEALTH_CANDY_FOOD, SoulgemsConsumables.STEALTH_CANDY_EFFECT));
	public static final Item STALWART_CANDY = register(SoulgemsItemIds.STALWART_CANDY, Item::new,new Item.Properties()
		.food(SoulgemsConsumables.STALWART_CANDY_FOOD, SoulgemsConsumables.STALWART_CANDY_EFFECT));
	public static final Item RESISTANCE_CANDY = register(SoulgemsItemIds.RESISTANCE_CANDY, Item::new,new Item.Properties()
		.food(SoulgemsConsumables.RESISTANCE_CANDY_FOOD, SoulgemsConsumables.RESISTANCE_CANDY_EFFECT));
	public static final Item DAREDEVIL_CANDY = register(SoulgemsItemIds.DAREDEVIL_CANDY, Item::new,new Item.Properties()
		.food(SoulgemsConsumables.DAREDEVIL_CANDY_FOOD, SoulgemsConsumables.DAREDEVIL_CANDY_EFFECT));

	public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties properties) {
		Item item = itemFactory.apply(properties.setId(itemKey));
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);
		return item;
	}

	public static void initialize() {
		ItemEvents.USE.register((_, player, interactionHand) -> {
			ItemStack itemStack = player.getItemInHand(interactionHand);
			if (itemStack.has(SoulgemsComponents.USE_SOULGEM)) {
				return itemStack.get(SoulgemsComponents.USE_SOULGEM).startUsing(player, itemStack, interactionHand);
			}
			return null;
		});
	}
}
