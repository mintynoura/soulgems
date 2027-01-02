package io.github.mintynoura.soulgems;

import io.github.mintynoura.soulgems.registry.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.item.BrushItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gameevent.GameEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Soulgems implements ModInitializer {
	public static final String ID = "soulgems";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		SoulgemsItems.initialize();
		SoulgemsComponents.initialize();
		SoulgemsEffects.initialize();
		SoulgemsLootTables.initialize();
		SoulgemsSoundEvents.initialize();
		SoulgemsParticleTypes.initialize();

		// brushing allay for pixie dust
		UseEntityCallback.EVENT.register((player, level, hand, entity, _) -> {
			ItemStack itemStack = player.getItemInHand(hand);
			if (entity instanceof Allay allay && itemStack.getItem() instanceof BrushItem && player.isCrouching()) {
				itemStack.hurtAndBreak(16, player, hand.asEquipmentSlot());
				allay.playSound(SoulgemsSoundEvents.ALLAY_BRUSH);
				allay.gameEvent(GameEvent.ENTITY_INTERACT);
				if (level instanceof ServerLevel serverLevel) {
					allay.dropFromEntityInteractLootTable(serverLevel, SoulgemsLootTables.ALLAY_BRUSH, player, itemStack, allay::spawnAtLocation);
				}
				return InteractionResult.SUCCESS;
			} else return InteractionResult.PASS;
		});
	}
}
