package io.github.mintynoura.soulgems.util;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class SoulgemsConsumables {
	public static final FoodProperties STRENGTH_CANDY_FOOD = new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).build();
	public static final FoodProperties INVISIBILITY_CANDY_FOOD = new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).build();
	public static final FoodProperties RESISTANCE_CANDY_FOOD = new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).build();

	public static final Consumable STRENGTH_CANDY_EFFECT = Consumable.builder()
		.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.STRENGTH, 600, 0))).build();
	public static final Consumable INVISIBILITY_CANDY_EFFECT = Consumable.builder()
		.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 600, 0))).build();
	public static final Consumable RESISTANCE_CANDY_EFFECT = Consumable.builder()
		.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 600, 0))).build();
}
