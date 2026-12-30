package io.github.mintynoura.soulgems.client;

import io.github.mintynoura.soulgems.registry.SoulgemsParticleTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.SpellParticle;

public class SoulgemsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ParticleProviderRegistry.getInstance().register(SoulgemsParticleTypes.SOULGEM_SHINE, SpellParticle.Provider::new);
	}
}
