package io.github.mintynoura.soulgems.registry;

import io.github.mintynoura.soulgems.Soulgems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class SoulgemsSoundEvents {
	public static final SoundEvent SOULGEM_USE = register("item.soulgem.use");
	public static final SoundEvent LOOTER_COIN_USE = register("item.looter_coin.use");
	public static final SoundEvent ALLAY_BRUSH = register("entity.allay.brush");
	public static final SoundEvent ALLAY_SHED = register("entity.allay.shed");

	public static SoundEvent register(String name) {
		return Registry.register(BuiltInRegistries.SOUND_EVENT, Identifier.fromNamespaceAndPath(Soulgems.ID, name), SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Soulgems.ID, name)));
	}

	public static void initialize() {}
}
