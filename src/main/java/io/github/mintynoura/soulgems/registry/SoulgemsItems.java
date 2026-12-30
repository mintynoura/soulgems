package io.github.mintynoura.soulgems.registry;

import io.github.mintynoura.soulgems.item.component.UseSoulgemComponent;
import io.github.mintynoura.soulgems.util.SoulgemsConsumables;
import io.github.mintynoura.soulgems.util.SoulgemsItemIds;
import net.fabricmc.fabric.api.event.player.ItemEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.function.Function;

public class SoulgemsItems {
	public static final Item SOULGEM = register(SoulgemsItemIds.SOULGEM, Item::new,new Item.Properties()
		.component(SoulgemsComponents.USE_SOULGEM, UseSoulgemComponent.builder().consumeEffect(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0))).build()));
	public static final Item BRIGHT_SOULGEM = register(SoulgemsItemIds.BRIGHT_SOULGEM, Item::new,new Item.Properties()
		.component(SoulgemsComponents.USE_SOULGEM, UseSoulgemComponent.builder().consumeEffect(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 0))).build()));
	public static final Item GLEAMING_SOULGEM = register(SoulgemsItemIds.GLEAMING_SOULGEM, Item::new,new Item.Properties()
		.component(SoulgemsComponents.USE_SOULGEM, UseSoulgemComponent.builder().consumeEffect(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 1))).build()));
	public static final Item AMITY_SOULGEM = register(SoulgemsItemIds.AMITY_SOULGEM, Item::new,new Item.Properties()
		.component(SoulgemsComponents.USE_SOULGEM, UseSoulgemComponent.builder().consumeEffect(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0))).ranged().radius(7.0f).build()));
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
