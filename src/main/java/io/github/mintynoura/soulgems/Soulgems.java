package io.github.mintynoura.soulgems;

import io.github.mintynoura.soulgems.registry.*;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Soulgems implements ModInitializer {
	public static final String ID = "soulgems";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		//LOGGER.info("[Mod ID] pretty pink princess ponies prancing perpendicular");
		SoulgemsItems.initialize();
		SoulgemsComponents.initialize();
		SoulgemsEffects.initialize();
		SoulgemsLootEvents.initialize();
		SoulgemsSoundEvents.initialize();
		SoulgemsParticleTypes.initialize();
	}
}
