package io.github.mintynoura.soulgems.mixin;

import io.github.mintynoura.soulgems.registry.SoulgemsLootTables;
import io.github.mintynoura.soulgems.registry.SoulgemsSoundEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Allay.class)
public abstract class AllayMixin extends PathfinderMob {
	protected AllayMixin(EntityType<? extends PathfinderMob> type, Level level) {
		super(type, level);
	}

	@Inject(method = "tick", at = @At("TAIL"))
	private void soulgems$allayShed(CallbackInfo ci) {
		if (this.level().getGameTime() % 6000 == 0 && this.level() instanceof ServerLevel serverLevel) {
			if (this.dropFromGiftLootTable(serverLevel, SoulgemsLootTables.ALLAY_SHED, this::spawnAtLocation)) {
				this.playSound(SoulgemsSoundEvents.ALLAY_SHED, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
				this.gameEvent(GameEvent.ENTITY_PLACE);
			}
		}
	}
}
