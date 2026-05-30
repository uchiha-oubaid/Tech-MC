package com.lo.emod;

import com.lo.emod.block.ModBlocks;
import com.lo.emod.block.entity.ModBlockEntities;
import com.lo.emod.item.ModItemGroups;
import com.lo.emod.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EverythingMod implements ModInitializer {
	public static final String MOD_ID = "everythingmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Starting the mod now...");
		ModItems.onItemInitialize();
		ModBlocks.onBlockInitialize();
		ModBlockEntities.onBlockEntityInitialize();
		ModItemGroups.onItemGroupsInitialize();
	}
}