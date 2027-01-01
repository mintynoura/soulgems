package io.github.mintynoura.soulgems.util;

import io.github.mintynoura.soulgems.registry.SoulgemsEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ConsumeEffect;

public class SoulgemsConsumables {
	public static final FoodProperties STRENGTH_CANDY_FOOD = candyFood();
	public static final FoodProperties STEALTH_CANDY_FOOD = candyFood();
	public static final FoodProperties STALWART_CANDY_FOOD = candyFood();
	public static final FoodProperties RESISTANCE_CANDY_FOOD = candyFood();
	public static final FoodProperties DAREDEVIL_CANDY_FOOD = candyFood();

	private static FoodProperties candyFood() {
		return new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).alwaysEdible().build();
	}

	public static final ConsumeEffect SOULGEM_EFFECT = new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0));
	public static final ConsumeEffect BRIGHT_SOULGEM_EFFECT = new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 0));
	public static final ConsumeEffect GLEAMING_SOULGEM_EFFECT = new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 1));
	public static final ConsumeEffect AMITY_SOULGEM_EFFECT = new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0));
	public static final ConsumeEffect LOOTER_COIN_EFFECT = new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(SoulgemsEffects.LOOTING, 1200, 0));
	public static final ConsumeEffect SHINY_LOOTER_COIN_EFFECT = new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(SoulgemsEffects.LOOTING, 1200, 1));

	public static final Consumable STRENGTH_CANDY_EFFECT = Consumable.builder()
		.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.STRENGTH, 600, 0))).build();
	public static final Consumable STEALTH_CANDY_EFFECT = Consumable.builder()
		.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 600, 0))).build();
	public static final Consumable STALWART_CANDY_EFFECT = Consumable.builder()
		.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(SoulgemsEffects.STALWART, 600, 0))).build();
	public static final Consumable RESISTANCE_CANDY_EFFECT = Consumable.builder()
		.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 600, 0))).build();
	public static final Consumable DAREDEVIL_CANDY_EFFECT = Consumable.builder()
		.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.STRENGTH, 400, 1)))
		.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(SoulgemsEffects.HEALTH_REDUCTION, 400, 0))).build();
}
