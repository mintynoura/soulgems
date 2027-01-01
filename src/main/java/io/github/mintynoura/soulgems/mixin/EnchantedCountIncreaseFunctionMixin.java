package io.github.mintynoura.soulgems.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.mintynoura.soulgems.registry.SoulgemsEffects;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EnchantedCountIncreaseFunction.class)
public class EnchantedCountIncreaseFunctionMixin {
	// increasing item drop counts
	@WrapOperation(method = "run", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getEnchantmentLevel(Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/LivingEntity;)I"))
	private static int soulgems$lootingEffect(Holder<Enchantment> enchantment, LivingEntity entity, Operation<Integer> original) {
		if (entity.hasEffect(SoulgemsEffects.LOOTING)) {
			return original.call(enchantment, entity) + entity.getEffect(SoulgemsEffects.LOOTING).getAmplifier() + 1;
		}
		return original.call(enchantment, entity);
	}
}
