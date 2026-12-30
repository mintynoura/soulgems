package io.github.mintynoura.soulgems.registry;

import io.github.mintynoura.soulgems.Soulgems;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class SoulgemsParticleTypes {
	public static final SimpleParticleType SOULGEM_SHINE = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(Soulgems.ID, "soulgem_shine"), FabricParticleTypes.simple());

	public static void initialize() {}
}
