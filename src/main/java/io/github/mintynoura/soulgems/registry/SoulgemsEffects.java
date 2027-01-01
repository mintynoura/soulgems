package io.github.mintynoura.soulgems.registry;

import io.github.mintynoura.soulgems.effect.SoulgemEffect;
import io.github.mintynoura.soulgems.util.SoulgemsEffectIds;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class SoulgemsEffects {
	public static final Holder<MobEffect> HEALTH_REDUCTION = register(SoulgemsEffectIds.HEALTH_REDUCTION, new SoulgemEffect(MobEffectCategory.HARMFUL, 5507078)
		.addAttributeModifier(Attributes.MAX_HEALTH, Identifier.withDefaultNamespace("effect.health_reduction"), -4.0, AttributeModifier.Operation.ADD_VALUE)
	);
	public static final Holder<MobEffect> LOOTING = register(SoulgemsEffectIds.LOOTING, new SoulgemEffect(MobEffectCategory.BENEFICIAL, 2532902));
	public static final Holder<MobEffect> STALWART = register(SoulgemsEffectIds.STALWART, new SoulgemEffect(MobEffectCategory.BENEFICIAL, 5396065)
		.addAttributeModifier(Attributes.KNOCKBACK_RESISTANCE, Identifier.withDefaultNamespace("effect.stalwart"), 0.15, AttributeModifier.Operation.ADD_VALUE)
	);

	public static Holder<MobEffect> register(Identifier identifier, MobEffect effect) {
		return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, identifier, effect);
	}

	public static void initialize() {}
}
