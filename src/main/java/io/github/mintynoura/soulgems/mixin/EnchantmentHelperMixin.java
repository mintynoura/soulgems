package io.github.mintynoura.soulgems.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import io.github.mintynoura.soulgems.registry.SoulgemsEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperMixin {
	// increasing equipment drop chance
	@Definition(id = "level", local = @Local(type = int.class, name = "level", argsOnly = true))
	@Expression("level")
	@ModifyExpressionValue(method = "processEquipmentDropChance -> Lnet/minecraft/world/item/enchantment/EnchantmentHelper$EnchantmentInSlotVisitor;", at = @At(value = "MIXINEXTRAS:EXPRESSION", ordinal = 1))
	private static int soulgems$lootingEffect(int original, @Local(name = "entity", argsOnly = true) LivingEntity entity) {
		if (entity.hasEffect(SoulgemsEffects.LOOTING)) {
			return original + entity.getEffect(SoulgemsEffects.LOOTING).getAmplifier() + 1;
		}
		return original;
	}
}
