package io.github.mintynoura.soulgems.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.mintynoura.soulgems.registry.SoulgemsEffects;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithEnchantedBonusCondition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LootItemRandomChanceWithEnchantedBonusCondition.class)
public class LootItemRandomChanceWithEnchantedBonusConditionMixin {
	// increasing item drop chance
	@WrapOperation(method = "test(Lnet/minecraft/world/level/storage/loot/LootContext;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getEnchantmentLevel(Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/LivingEntity;)I"))
	private static int soulgems$lootingEffect(Holder<Enchantment> enchantment, LivingEntity livingKiller, Operation<Integer> original) {
		if (livingKiller.hasEffect(SoulgemsEffects.LOOTING)) {
			return original.call(enchantment, livingKiller) + livingKiller.getEffect(SoulgemsEffects.LOOTING).getAmplifier() + 1;
		}
		return original.call(enchantment, livingKiller);
	}
}
