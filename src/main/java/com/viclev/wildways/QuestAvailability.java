package com.viclev.wildways;

import static com.viclev.wildways.WildwaysFeature.*;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.structure.Structure;

final class QuestAvailability {
	private static final ResourceKey<Structure> QUARANTINE_GROUNDS =
		ResourceKey.create(Registries.STRUCTURE, Wildways.id("quarantine_grounds"));

	private QuestAvailability() {
	}

	static boolean available(QuestGuide.Quest quest, ServerLevel level) {
		boolean volcaniteSource = VOLCANITE.enabled() && (WildwaysConfig.VOLCANITE_ORE_GENERATION.get()
			|| WildwaysConfig.VOLCANITE_BASTION_LOOT.get());
		boolean fletching = FLETCHING.enabled();
		boolean mapLoot = MAPS.enabled() && WildwaysConfig.STRUCTURE_MAP_LOOT.get();
		boolean tradeMaps = MAPS.enabled() && WildwaysConfig.TRADER_EXPLORATION_OFFERS.get();

		if (!WildwaysFeature.itemAvailable(net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(quest.icon()))) return false;
		return switch (quest.id()) {
			case "quarantine_grounds" -> QUARANTINE.enabled()
				&& level.registryAccess().lookupOrThrow(Registries.STRUCTURE).get(QUARANTINE_GROUNDS)
					.map(structure -> structure.value().biomes().size() > 0).orElse(false);
			case "packed_nest" -> NEST.enabled();
			case "endermite_eye" -> PortalEyeManager.eyeAvailable(ModItems.EYE_OF_ENDERMITES);
			case "brew_unease" -> UNEASE.enabled();
			case "biome_compass", "locate_biome" -> BIOME_COMPASS.enabled() && WildwaysConfig.TRADER_EXPLORATION_OFFERS.get();
			case "structure_map" -> mapLoot || tradeMaps;
			case "trade_structure_map" -> tradeMaps;
			case "igloo_map", "dungeon_map", "mineshaft_map", "trail_ruins_map", "pillager_outpost_map",
				"jungle_temple_map", "desert_temple_map", "swamp_hut_map", "ancient_city_map" -> mapLoot || tradeMaps;
			case "land_with_worn_elytra" -> WildwaysConfig.ELYTRA_LAST_POINT_PROTECTION.get();
			case "refine_iron" -> GOLD_REFINEMENT.enabled() || QUARTZ.enabled() || AMETHYST.enabled();
			case "refine_gold" -> GOLD_REFINEMENT.enabled();
			case "find_raw_volcanite" -> VOLCANITE.enabled() && WildwaysConfig.VOLCANITE_ORE_GENERATION.get();
			case "craft_volcanite_refinement", "volcanite_tool", "wear_volcanite_armor" -> volcaniteSource;
			case "refine_diamond" -> DIAMOND_REFINEMENT.enabled();
			case "fletch_arrows", "tip_eight_arrows", "tip_stack_arrows" -> fletching;
			case "fletch_turtle_arrow", "fletch_range_arrow", "fletch_explosive_arrow" -> fletching && ARROWS.enabled();
			case "rune_enchanting", "craft_enchanting_catalyst", "mending", "repair_mending_item" -> ENCHANTING.enabled();
			case "use_enchanting_catalyst" -> ENCHANTING.enabled() && WildwaysConfig.CATALYST_DISCOUNT.get() > 0;
			case "enchant_level_five" -> ENCHANTING.enabled() && volcaniteSource;
			case "stack_potions" -> WildwaysConfig.POTION_STACK_SIZE.get() >= 8;
			case "brew_supreme", "drink_supreme" -> SUPREME.enabled();
			case "brew_fatal", "use_fatal" -> FATAL.enabled();
			case "eye_of_volcanite", "attuned_eye_of_volcanite" -> PortalEyeManager.eyeAvailable(ModItems.ATTUNED_EYE_OF_VOLCANITE);
			case "eye_of_the_creaking" -> PortalEyeManager.eyeAvailable(ModItems.EYE_OF_THE_CREAKING);
			case "collect_portal_eyes", "activate_end_portal" -> END.enabled();
			case "find_sculk_wither_skull" -> WITHER_SKULLS.enabled() && WildwaysConfig.ANCIENT_CITY_SKULLS.get();
			case "find_gold_wither_skull" -> WITHER_SKULLS.enabled() && WildwaysConfig.BASTION_SKULLS.get();
			case "till_fast_farmland", "till_netherite_farmland" -> WildwaysConfig.HOE_GROWTH_BONUSES.get();
			case "compost_horsetail" -> HORSETAIL.enabled() && COMPOST.enabled() && WildwaysConfig.SNIFFER_COMPOST.get();
			case "till_compost" -> COMPOST.enabled() && WildwaysConfig.SNIFFER_COMPOST.get();
			case "pitcher_irrigation" -> WildwaysConfig.PITCHER_IRRIGATION.get();
			case "torchflower_light" -> WildwaysConfig.TORCHFLOWER_LIGHT.get() > 0;
			case "gold_ripen", "eat_gold_ripened_stew" -> GOLD_RIPENING.enabled()
				&& (WildwaysConfig.GOLD_RIPENING_CHANCE.get() > 0 || compostRipening());
			case "gold_ripen_compost" -> GOLD_RIPENING.enabled() && compostRipening();
			case "rich_fish" -> BAIT.enabled() && WildwaysConfig.BAIT_EFFECTS.get();
			case "load_fishing_bait" -> BAIT.enabled();
			default -> true;
		};
	}

	private static boolean compostRipening() {
		return COMPOST.enabled() && WildwaysConfig.SNIFFER_COMPOST.get() && WildwaysConfig.COMPOST_GOLD_RIPENING_CHANCE.get() > 0;
	}
}
