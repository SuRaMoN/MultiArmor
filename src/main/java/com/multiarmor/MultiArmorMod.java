package com.multiarmor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.api.ModInitializer;

import com.multiarmor.effect.ArmorSetEffects;
import com.multiarmor.item.ModItems;
import com.multiarmor.item.tool.ModTools;

public class MultiArmorMod implements ModInitializer {
	public static final String MOD_ID = "multiarmor";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing MultiArmor");

		ModItems.initialize();
		ModTools.initialize();
		ArmorSetEffects.initialize();
	}
}
