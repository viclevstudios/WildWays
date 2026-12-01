package com.viclev.wildways;

import static com.viclev.wildways.WildwaysFeature.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.IoSupplier;

/** Selects optional data from WildWays' built-in pack before Minecraft resolves pack priority. */
public final class FeatureData {
	private FeatureData() {
	}

	public static boolean available(Identifier id) {
		String path = id.getPath();
		if (!path.endsWith(".json")) return true;
		if (id.getNamespace().equals(Wildways.MOD_ID)) {
			if (path.equals("worldgen/structure_set/quarantine_grounds.json")) return QUARANTINE.enabled();
			if (path.startsWith("recipe/")) return recipeAvailable(path.substring(7, path.length() - 5));
			if (path.startsWith("advancement/recipes/")) {
				return recipeAvailable(path.substring(path.lastIndexOf('/') + 1, path.length() - 5));
			}
		}
		if (id.getNamespace().equals("minecraft")) return vanillaOverrideAvailable(path);
		return true;
	}

	public static IoSupplier<InputStream> filterAdvancementRecipes(Identifier id, IoSupplier<InputStream> input) {
		if (input == null || !id.getNamespace().equals(Wildways.MOD_ID)
			|| !id.getPath().startsWith("advancement/") || !id.getPath().endsWith(".json")) return input;
		return () -> {
			try (var stream = input.get(); var reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
				var quest = JsonParser.parseReader(reader).getAsJsonObject();
				JsonObject criteria = quest.getAsJsonObject("criteria");
				if (criteria != null) {
					for (var entry : criteria.entrySet()) {
						JsonObject criterion = entry.getValue().getAsJsonObject();
						if (!"minecraft:recipe_crafted".equals(criterion.get("trigger").getAsString())) continue;
						var conditions = criterion.getAsJsonObject("conditions");
						if (conditions == null || !conditions.has("recipes")) continue;
						JsonElement recipes = conditions.get("recipes");
						if (recipes.isJsonArray()) {
							var available = new JsonArray();
							for (JsonElement recipe : recipes.getAsJsonArray()) {
								if (craftingCriterionAvailable(recipe)) available.add(recipe);
							}
							if (available.isEmpty()) entry.setValue(impossibleCriterion());
							else conditions.add("recipes", available);
						} else if (!craftingCriterionAvailable(recipes)) {
							entry.setValue(impossibleCriterion());
						}
					}
				}
				return new ByteArrayInputStream(quest.toString().getBytes(StandardCharsets.UTF_8));
			}
		};
	}

	private static boolean craftingCriterionAvailable(JsonElement recipe) {
		if (!recipe.isJsonPrimitive() || !recipe.getAsJsonPrimitive().isString()) return true;
		var id = Identifier.tryParse(recipe.getAsString());
		return id == null || !id.getNamespace().equals(Wildways.MOD_ID) || recipeAvailable(id.getPath());
	}

	private static JsonObject impossibleCriterion() {
		var criterion = new JsonObject();
		criterion.addProperty("trigger", "minecraft:impossible");
		return criterion;
	}

	private static boolean recipeAvailable(String recipe) {
		if (recipe.startsWith("book_")) return ENCHANTING.enabled();
		if (recipe.startsWith("brewing/")) {
			String name = recipe.substring(8);
			if (name.startsWith("supreme_")) return SUPREME.enabled();
			if (name.startsWith("fatal_")) return FATAL.enabled();
			if (name.startsWith("unease_") || name.startsWith("strong_unease_")) return UNEASE.enabled();
			return WildwaysFeature.itemAvailable(name);
		}
		if (recipe.startsWith("supreme_")) return SUPREME.enabled();
		if (recipe.startsWith("fatal_")) return FATAL.enabled();
		if (recipe.startsWith("unease_") || recipe.startsWith("strong_unease_")) return UNEASE.enabled();
		if (recipe.equals("load_beetroot_dough") || recipe.equals("load_candied_bait") || recipe.equals("load_amethyst_blinker")) return BAIT.enabled();
		if (recipe.equals("rune_5_from_echo_shards") || recipe.equals("rune_5_from_shulker_shells")) {
			return ENCHANTING.enabled() && VOLCANITE.enabled();
		}
		if (recipe.startsWith("diamond_")) return DIAMOND_REFINEMENT.enabled();
		return WildwaysFeature.itemAvailable(recipe);
	}

	private static boolean vanillaOverrideAvailable(String path) {
		if (path.startsWith("recipe/golden_")) return GOLD_REFINEMENT.enabled();
		if (path.equals("enchantment/mending.json") || path.equals("tags/enchantment/in_enchanting_table.json")) return ENCHANTING.enabled();
		if (path.startsWith("trade_set/librarian/")) return ENCHANTING.enabled();
		if (path.startsWith("trade_set/armorer/") || (path.startsWith("villager_trade/") && path.contains("_diamond_"))) {
			return AMETHYST.enabled();
		}
		if (path.equals("loot_table/gameplay/sniffer_digging.json")) return HORSETAIL.enabled();
		if (path.equals("loot_table/entities/endermite.json")) return SHELLS.enabled();
		if (path.equals("loot_table/chests/jungle_temple_dispenser.json")) return ARROWS.enabled();
		if (path.startsWith("loot_table/blocks/") || path.startsWith("loot_table/harvest/")) {
			return GOLD_RIPENING.enabled() || COMPOST.enabled();
		}
		if (path.startsWith("loot_table/gameplay/hero_of_the_village/")) return AMETHYST.enabled();
		if (path.startsWith("loot_table/")) return ENCHANTING.enabled();
		return true;
	}
}
