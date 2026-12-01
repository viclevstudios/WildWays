package com.viclev.wildways;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.fabricmc.loader.api.FabricLoader;

/** Instance-wide settings. Also safe to read from a mixin during vanilla bootstrap. */
public final class WildwaysConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final List<Setting<?>> SETTINGS = new ArrayList<>();
	public static final Setting<Boolean> ENABLE_QUARTZ = booleanSetting("features", "quartzEquipment", true);
	public static final Setting<Boolean> ENABLE_AMETHYST = booleanSetting("features", "amethystEquipment", true);
	public static final Setting<Boolean> ENABLE_GOLD_REFINEMENT = booleanSetting("features", "goldRefinement", true);
	public static final Setting<Boolean> ENABLE_DIAMOND_REFINEMENT = booleanSetting("features", "diamondRefinement", true);
	public static final Setting<Boolean> ENABLE_VOLCANITE = booleanSetting("features", "volcanite", true);
	public static final Setting<Boolean> ENABLE_BIOME_COMPASS = booleanSetting("features", "biomeCompass", true);
	public static final Setting<Boolean> ENABLE_MAPS = booleanSetting("features", "explorerMaps", true);
	public static final Setting<Boolean> ENABLE_QUARANTINE = booleanSetting("features", "quarantineGrounds", true);
	public static final Setting<Boolean> ENABLE_LIGHT_SENSOR = booleanSetting("features", "lightSensor", true);
	public static final Setting<Boolean> ENABLE_BAIT = booleanSetting("features", "fishingBait", true);
	public static final Setting<Boolean> ENABLE_HORSETAIL = booleanSetting("features", "horsetail", true);
	public static final Setting<Boolean> ENABLE_COMPOST = booleanSetting("features", "compost", true);
	public static final Setting<Boolean> ENABLE_GOLD_RIPENING = booleanSetting("features", "goldRipening", true);
	public static final Setting<Boolean> ENABLE_ENCHANTING = booleanSetting("features", "runeEnchanting", true);
	public static final Setting<Boolean> ENABLE_ARROWS = booleanSetting("features", "specialArrows", true);
	public static final Setting<Boolean> ENABLE_SHELLS = booleanSetting("features", "endermiteShells", true);
	public static final Setting<Boolean> ENABLE_NEST = booleanSetting("features", "endermiteNest", true);
	public static final Setting<Boolean> ENABLE_BRICKS = booleanSetting("features", "endermiteBricks", true);
	public static final Setting<Boolean> ENABLE_END = booleanSetting("features", "endProgression", true);
	public static final Setting<Boolean> ENABLE_WITHER_SKULLS = booleanSetting("features", "witherSkulls", true);
	public static final Setting<Boolean> ENABLE_UNEASE = booleanSetting("features", "unease", true);
	public static final Setting<Boolean> ENABLE_SUPREME = booleanSetting("features", "supremePotions", true);
	public static final Setting<Boolean> ENABLE_FATAL = booleanSetting("features", "fatalPotions", true);
	public static final Setting<Boolean> ENABLE_WORKSTATION_STORAGE = booleanSetting("features", "workstationStorage", true);

	public static final Setting<Boolean> COMPASS_HUD =
		booleanSetting("client", "compassHud", true);
	public static final Setting<Boolean> CLOCK_HUD =
		booleanSetting("client", "clockHud", true);
	public static final Setting<Boolean> LIGHT_SENSOR_HUD =
		booleanSetting("client", "lightSensorHud", true);

	public static final Setting<Boolean> GOLD_TOOLS_AND_SPEAR =
		booleanSetting("equipment", "goldToolsAndSpear", true);
	public static final Setting<Boolean> GOLD_ARMOR =
		booleanSetting("equipment", "goldArmor", true);
	public static final Setting<Boolean> COPPER_TOOLS =
		booleanSetting("equipment", "copperTools", true);
	public static final Setting<Integer> QUARTZ_TOOL_DURABILITY =
		integerSetting("equipment", "quartzToolDurability", 700, 1, 10000);
	public static final Setting<Integer> AMETHYST_TOOL_DURABILITY =
		integerSetting("equipment", "amethystToolDurability", 250, 1, 10000);
	public static final Setting<Float> QUARTZ_HERITAGE_MULTIPLIER =
		floatSetting("equipment", "quartzHeritageMultiplier", 1.25F, 1, 3);

	public static final Setting<Boolean> STRUCTURE_MAP_LOOT =
		booleanSetting("exploration", "structureMapLoot", true);
	public static final Setting<Boolean> TRADER_EXPLORATION_OFFERS =
		booleanSetting("exploration", "traderExplorationOffers", true);
	public static final Setting<Boolean> VILLAGE_TRADER =
		booleanSetting("exploration", "villageTrader", true);

	public static final Setting<Boolean> FISHING_MINIGAME =
		booleanSetting("fishing", "minigame", true);
	public static final Setting<Float> FISHING_WAIT_MULTIPLIER =
		floatSetting("fishing", "waitMultiplier", 0.75F, 0.25, 4);
	public static final Setting<Float> FISHING_BITE_WINDOW_MULTIPLIER =
		floatSetting("fishing", "biteWindowMultiplier", 1.5F, 0.25, 4);
	public static final Setting<Boolean> BAIT_EFFECTS =
		booleanSetting("fishing", "baitEffects", true);

	public static final Setting<Boolean> HOE_GROWTH_BONUSES =
		booleanSetting("farming", "hoeGrowthBonuses", true);
	public static final Setting<Float> GOLD_RIPENING_CHANCE =
		floatSetting("farming", "goldRipeningChance", 0.025F, 0, 1);
	public static final Setting<Float> COMPOST_GOLD_RIPENING_CHANCE =
		floatSetting("farming", "compostGoldRipeningChance", 0.04F, 0, 1);
	public static final Setting<Boolean> PITCHER_IRRIGATION =
		booleanSetting("farming", "pitcherIrrigation", true);
	public static final Setting<Boolean> TORCHFLOWER_GROWS_IN_DARKNESS =
		booleanSetting("farming", "torchflowerGrowsInDarkness", true);
	public static final Setting<Integer> TORCHFLOWER_LIGHT =
		integerSetting("farming", "torchflowerLight", 9, 0, 15);
	public static final Setting<Boolean> SNIFFER_COMPOST =
		booleanSetting("farming", "snifferCompost", true);

	public static final Setting<Boolean> VOLCANITE_ORE_GENERATION =
		booleanSetting("volcanite", "oreGeneration", true);
	public static final Setting<Boolean> VOLCANITE_BASTION_LOOT =
		booleanSetting("volcanite", "bastionLoot", true);
	public static final Setting<Integer> VOLCANITE_TOOL_DURABILITY =
		integerSetting("volcanite", "toolDurability", 1400, 1, 10000);

	public static final Setting<Integer> SHELVES_PER_TIER =
		integerSetting("enchanting", "shelvesPerTier", 5, 0, 8);
	public static final Setting<Boolean> BOOKSHELF_GAPS =
		booleanSetting("enchanting", "bookshelfGaps", true);
	public static final Setting<Float> CATALYST_DISCOUNT =
		floatSetting("enchanting", "catalystDiscount", 0.5F, 0, 1);
	public static final Setting<Boolean> FREE_ANVIL_RENAMES =
		booleanSetting("enchanting", "freeAnvilRenames", true);
	public static final Setting<Boolean> RELAXED_ANVIL_COSTS =
		booleanSetting("enchanting", "relaxedAnvilCosts", true);
	public static final Setting<Boolean> TRIAL_VAULT_BOOK_LOOT =
		booleanSetting("enchanting", "trialVaultBookLoot", true);
	public static final Setting<Boolean> BONUS_BOOK_TRADES =
		booleanSetting("enchanting", "bonusBookTrades", true);
	public static final Setting<Boolean> SPECIAL_MOB_BOOK_DROPS =
		booleanSetting("enchanting", "specialMobBookDrops", true);

	public static final Setting<Boolean> FLETCHING_TABLE =
		booleanSetting("fletching", "table", true);
	public static final Setting<Integer> REGULAR_ARROW_YIELD =
		integerSetting("fletching", "regularArrowYield", 5, 1, 64);
	public static final Setting<Integer> TIPPED_ARROW_LIMIT =
		integerSetting("fletching", "tippedArrowLimit", 8, 1, 64);
	public static final Setting<Integer> LINGERING_ARROW_LIMIT =
		integerSetting("fletching", "lingeringArrowLimit", 64, 1, 64);
	public static final Setting<Float> TURTLE_DAMAGE_MULTIPLIER =
		floatSetting("fletching", "turtleDamageMultiplier", 1.5F, 0.25, 5);
	public static final Setting<Float> RANGE_SPEED_MULTIPLIER =
		floatSetting("fletching", "rangeSpeedMultiplier", 1.5F, 0.5, 3);
	public static final Setting<Float> ARROW_EXPLOSION_POWER =
		floatSetting("fletching", "explosionPower", 1.5F, 0, 5);

	public static final Setting<Boolean> PERSISTENT_ENDERMITES =
		booleanSetting("endermites", "persistent", true);
	public static final Setting<Float> NEST_SPAWN_CHANCE =
		floatSetting("endermites", "nestSpawnChance", 0.05F, 0, 1);
	public static final Setting<Integer> NEST_EYE_AVERAGE_TICKS =
		integerSetting("endermites", "nestEyeAverageTicks", 12000, 0, 1200000);

	public static final Setting<Boolean> DISTINCT_PORTAL_EYES =
		booleanSetting("endPortal", "distinctEyes", true);
	public static final Setting<Float> CREAKING_EYE_CHANCE =
		floatSetting("endPortal", "creakingEyeChance", 0.05F, 0, 1);

	public static final Setting<Boolean> ANCIENT_CITY_SKULLS =
		booleanSetting("wither", "ancientCitySkulls", true);
	public static final Setting<Boolean> BASTION_SKULLS =
		booleanSetting("wither", "bastionSkulls", true);
	public static final Setting<Boolean> WITHER_DIVE =
		booleanSetting("wither", "dive", true);
	public static final Setting<Boolean> WITHER_SPAWN_EXPLOSION =
		booleanSetting("wither", "enhancedSpawnExplosion", true);

	public static final Setting<Integer> POTION_STACK_SIZE =
		integerSetting("potions", "stackSize", 8, 1, 64);
	public static final Setting<Float> UNEASE_SPAWN_CHANCE =
		floatSetting("potions", "uneaseSpawnChance", 0.1F, 0, 1);

	public static final Setting<Float> BOAT_WATER_ACCELERATION =
		floatSetting("travel", "boatWaterAcceleration", 0.05F, 0.01, 0.2);
	public static final Setting<Boolean> BETTER_HORSE_BREEDING =
		booleanSetting("travel", "betterHorseBreeding", true);
	public static final Setting<Boolean> ELYTRA_LAST_POINT_PROTECTION =
		booleanSetting("travel", "elytraLastPointProtection", true);
	public static final Setting<Integer> ELYTRA_ROCKET_DAMAGE =
		integerSetting("travel", "elytraRocketDamage", 5, 0, 100);

	public static final Setting<Boolean> SURVIVAL_XP_BONUSES =
		booleanSetting("experience", "survivalBonuses", true);
	public static final Setting<Boolean> DOUBLE_ADVANCEMENT_XP =
		booleanSetting("experience", "doubleAdvancements", true);
	public static final Setting<Boolean> DOUBLE_EXPERIENCE_BOTTLES =
		booleanSetting("experience", "doubleExperienceBottles", true);

	private WildwaysConfig() {
	}

	static void initialize() {
		Loaded.initialize();
	}

	private static final class Loaded {
		private static final Map<Setting<?>, Object> VALUES = read(path());

		private static void initialize() {
			// Trigger loading even when all settings are first read later.
		}
	}

	private static Path path() {
		return FabricLoader.getInstance().getConfigDir().resolve("wildways.json");
	}

	public static List<Setting<?>> settings() {
		return List.copyOf(SETTINGS);
	}

	public static Map<Setting<?>, String> editValues() throws IOException {
		var parsed = parse(readObject(path()));
		Map<Setting<?>, String> values = new LinkedHashMap<>();
		for (Setting<?> setting : SETTINGS) {
			values.put(setting, parsed.getOrDefault(setting, setting.fallback).toString());
		}
		return values;
	}

	public static void saveChanges(Map<Setting<?>, String> changes) throws IOException {
		if (changes.isEmpty()) return;
		Path path = path();
		JsonObject root = readObject(path);
		for (var entry : changes.entrySet()) {
			var setting = entry.getKey();
			JsonElement section = root.get(setting.group);
			if (section == null || !section.isJsonObject()) {
				section = new JsonObject();
				root.add(setting.group, section);
			}
			section.getAsJsonObject().add(setting.key, setting.parseText(entry.getValue()));
		}
		Files.createDirectories(path.getParent());
		Path temporary = Files.createTempFile(path.getParent(), "wildways-", ".json");
		try {
			Files.writeString(temporary, GSON.toJson(root) + "\n");
			try {
				Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
			} catch (java.nio.file.AtomicMoveNotSupportedException exception) {
				Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
			}
		} finally {
			Files.deleteIfExists(temporary);
		}
	}

	private static JsonObject readObject(Path path) throws IOException {
		if (Files.notExists(path)) return defaults();
		try (var reader = Files.newBufferedReader(path)) {
			JsonElement root = JsonParser.parseReader(reader);
			if (root instanceof JsonObject config) {
				HorsetailSaveMigration.renameConfigKey(config);
				return config;
			}
			throw new IOException("Expected a JSON object in " + path);
		} catch (JsonParseException exception) {
			throw new IOException("Invalid JSON in " + path, exception);
		}
	}

	private static Map<Setting<?>, Object> read(Path path) {
		try {
			if (Files.notExists(path)) {
				Files.createDirectories(path.getParent());
				Files.writeString(path, GSON.toJson(defaults()) + "\n", StandardOpenOption.CREATE_NEW);
				return Map.of();
			}
			return parse(readObject(path));
		} catch (IOException exception) {
			Wildways.LOGGER.warn("Could not read or create {}; using default settings", path, exception);
			return Map.of();
		}
	}

	private static JsonObject defaults() {
		JsonObject defaults = new JsonObject();
		for (Setting<?> setting : SETTINGS) {
			if (!defaults.has(setting.group)) {
				defaults.add(setting.group, new JsonObject());
			}
			defaults.getAsJsonObject(setting.group).add(setting.key, setting.defaultJson);
		}
		return defaults;
	}

	private static Map<Setting<?>, Object> parse(JsonObject root) {
		Map<Setting<?>, Object> values = new HashMap<>();
		for (String group : defaults().keySet()) {
			if (root.has(group) && !root.get(group).isJsonObject()) {
				Wildways.LOGGER.warn("wildways.json: {} must be an object; using default settings in that section", group);
			}
		}
		for (Setting<?> setting : SETTINGS) {
			JsonElement group = root.get(setting.group);
			if (group == null || !group.isJsonObject()) {
				continue;
			}
			JsonElement value = group.getAsJsonObject().get(setting.key);
			if (value != null) {
				setting.read(value, values);
			}
		}
		return Map.copyOf(values);
	}

	public static final class Setting<T> {
		private final String group;
		private final String key;
		private final T fallback;
		private final JsonPrimitive defaultJson;
		private final Function<JsonPrimitive, T> parse;

		private Setting(String group, String key, T fallback, JsonPrimitive defaultJson,
			Function<JsonPrimitive, T> parse) {
			this.group = group;
			this.key = key;
			this.fallback = fallback;
			this.defaultJson = defaultJson;
			this.parse = parse;
			SETTINGS.add(this);
		}

		@SuppressWarnings("unchecked")
		public T get() {
			return (T) Loaded.VALUES.getOrDefault(this, this.fallback);
		}

		public String group() { return this.group; }
		public String key() { return this.key; }
		public boolean isBoolean() { return this.defaultJson.isBoolean(); }
		public String defaultText() { return this.fallback.toString(); }

		public boolean accepts(String text) {
			try {
				this.parseText(text);
				return true;
			} catch (IllegalArgumentException | JsonParseException exception) {
				return false;
			}
		}

		private JsonPrimitive parseText(String text) {
			JsonElement element = JsonParser.parseString(text);
			if (!element.isJsonPrimitive()) throw new IllegalArgumentException(this.group + "." + this.key);
			this.parse.apply(element.getAsJsonPrimitive());
			return element.getAsJsonPrimitive();
		}

		private void read(JsonElement json, Map<Setting<?>, Object> values) {
			try {
				if (json.isJsonPrimitive()) {
					values.put(this, this.parse.apply(json.getAsJsonPrimitive()));
					return;
				}
			} catch (IllegalArgumentException ignored) {
				// Only the invalid value falls back to its default.
			}
			Wildways.LOGGER.warn("wildways.json: invalid value for {}.{}; using {}", this.group, this.key, this.fallback);
		}
	}

	private static Setting<Boolean> booleanSetting(String group, String key, boolean value) {
		return new Setting<>(group, key, value, new JsonPrimitive(value), input -> {
			if (!input.isBoolean()) {
				throw new IllegalArgumentException();
			}
			return input.getAsBoolean();
		});
	}

	private static Setting<Integer> integerSetting(String group, String key, int value, int min, int max) {
		return new Setting<>(group, key, value, new JsonPrimitive(value), input -> {
			double number = numberInRange(input, min, max);
			if (number != Math.rint(number)) {
				throw new IllegalArgumentException();
			}
			return (int) number;
		});
	}

	private static Setting<Float> floatSetting(String group, String key, float value, double min, double max) {
		return new Setting<>(group, key, value, new JsonPrimitive(value),
			input -> (float) numberInRange(input, min, max));
	}

	private static double numberInRange(JsonPrimitive input, double min, double max) {
		if (!input.isNumber()) {
			throw new IllegalArgumentException();
		}
		double parsed = input.getAsDouble();
		if (!Double.isFinite(parsed) || parsed < min || parsed > max) {
			throw new IllegalArgumentException();
		}
		return parsed;
	}
}
