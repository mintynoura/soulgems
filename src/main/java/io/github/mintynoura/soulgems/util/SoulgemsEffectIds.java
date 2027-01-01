package io.github.mintynoura.soulgems.util;

import io.github.mintynoura.soulgems.Soulgems;
import net.minecraft.resources.Identifier;

public class SoulgemsEffectIds {
	public static Identifier HEALTH_REDUCTION = create("health_reduction");
	public static Identifier LOOTING = create("looting");
	public static Identifier STALWART = create("stalwart");

	public static Identifier create(String name) {
		return Identifier.fromNamespaceAndPath(Soulgems.ID, name);
	}
}
