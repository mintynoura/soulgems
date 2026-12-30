package io.github.mintynoura.soulgems.registry;

import io.github.mintynoura.soulgems.Soulgems;
import io.github.mintynoura.soulgems.item.component.UseSoulgemComponent;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import java.util.function.UnaryOperator;

public class SoulgemsComponents {
	public static final DataComponentType<UseSoulgemComponent> USE_SOULGEM = register("use_soulgem", b ->
		b.persistent(UseSoulgemComponent.CODEC).networkSynchronized(UseSoulgemComponent.STREAM_CODEC));

	public static <T> DataComponentType<T> register(String name, UnaryOperator<DataComponentType.Builder<T>> builder) {
		return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, Identifier.fromNamespaceAndPath(Soulgems.ID, name), builder.apply(DataComponentType.builder()).build());
	}

	public static void initialize() {}
}
