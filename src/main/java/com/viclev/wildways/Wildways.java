package com.viclev.wildways;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Wildways implements ModInitializer {
	public static final String MOD_ID = "wildways";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		WildwaysConfig.initialize();
		FeatureState.initialize();
		ModEntityTypes.initialize();
		ModBlocks.initialize();
		WitherSkulls.initialize();
		ModBlockEntities.initialize();
		ModMenuTypes.initialize();
		ModItems.initialize();
		ProgressionItems.initialize();
		GoldToolStats.initialize();
		ProgressionSpears.initialize();
		EnchantingItems.initialize();
		EnchantingTableInteraction.initialize();
		LibrarianEnchantingTrades.initialize();
		EnchantedBookTrades.initialize();
		VolcaniteWorldGeneration.initialize();
		ModEffects.initialize();
		ModPotions.initialize();
		FletchingTableInteraction.initialize();
		ModStructureProcessors.initialize();
		UneaseBlockBreakHandler.initialize();
		PortalEyeManager.initialize();
		ModLootTables.initialize();
		StructureMaps.initialize();
		EnchantedBookDrops.initialize();
		EyeTransformations.initialize();
		BiomeCompassSearch.initialize();
		XpProgression.initialize();
		FishingBait.initialize();
		FishingMinigame.initialize();
		PlantBlocks.initialize();
		PlantQuality.initialize();
		QuestBookItem.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
