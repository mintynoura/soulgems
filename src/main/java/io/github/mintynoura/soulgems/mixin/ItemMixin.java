package io.github.mintynoura.soulgems.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import io.github.mintynoura.soulgems.registry.SoulgemsComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Item.class)
public class ItemMixin {
	@ModifyReturnValue(method = "getUseDuration", at = @At("RETURN"))
	private static int soulgems$soulgemUseDuration(int original, @Local(argsOnly = true, name = "itemStack") ItemStack itemStack) {
		if (itemStack.has(SoulgemsComponents.USE_SOULGEM)) {
			return itemStack.get(SoulgemsComponents.USE_SOULGEM).duration();
		}
		return original;
	}

	@ModifyReturnValue(method = "getUseAnimation", at = @At("RETURN"))
	private static ItemUseAnimation soulgems$soulgemUseAnimation(ItemUseAnimation original, @Local(argsOnly = true, name = "itemStack") ItemStack itemStack) {
		if (itemStack.has(SoulgemsComponents.USE_SOULGEM)) {
			return ItemUseAnimation.BOW;
		}
		return original;
	}

	@ModifyReturnValue(method = "finishUsingItem", at = @At("RETURN"))
	private static ItemStack soulgems$soulgemFinishUsing(ItemStack original, @Local(argsOnly = true, name = "itemStack") ItemStack itemStack, @Local(argsOnly = true, name = "level") Level level, @Local(argsOnly = true, name = "entity") LivingEntity entity) {
		if (itemStack.has(SoulgemsComponents.USE_SOULGEM)) {
			return itemStack.get(SoulgemsComponents.USE_SOULGEM).onUse(level, entity, itemStack);
		}
		return original;
	}
}
