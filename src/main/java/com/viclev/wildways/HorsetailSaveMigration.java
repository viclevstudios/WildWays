package com.viclev.wildways;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.resources.Identifier;

/** Reads the previous crop name from saves and settings. New data uses horsetail. */
public final class HorsetailSaveMigration {
	public static final String LEGACY_NAME = "cycad";
	public static final Identifier LEGACY_ID = Wildways.id(LEGACY_NAME);
	public static final Identifier ID = Wildways.id("horsetail");

	private HorsetailSaveMigration() {
	}

	static void renameConfigKey(JsonObject config) {
		if (config.get("features") instanceof JsonObject features) {
			rename(features, LEGACY_NAME, "horsetail");
		}
	}

	public static void renameAdvancements(JsonElement data) {
		if (!(data instanceof JsonObject advancements)) return;
		renameAdvancement(advancements, "find_");
		renameAdvancement(advancements, "compost_");
	}

	private static void renameAdvancement(JsonObject advancements, String prefix) {
		var legacy = advancements.remove(Wildways.id("quests/" + prefix + LEGACY_NAME).toString());
		if (!(legacy instanceof JsonObject progress)) return;
		var newKey = Wildways.id("quests/" + prefix + "horsetail").toString();
		if (progress.get("criteria") instanceof JsonObject criteria) {
			rename(criteria, "use_" + LEGACY_NAME, "use_horsetail");
			if (advancements.get(newKey) instanceof JsonObject current
				&& current.get("criteria") instanceof JsonObject currentCriteria) {
				criteria.asMap().forEach(currentCriteria.asMap()::putIfAbsent);
				return;
			}
		}
		if (!advancements.has(newKey)) advancements.add(newKey, progress);
	}

	private static void rename(JsonObject object, String oldKey, String newKey) {
		var legacy = object.remove(oldKey);
		if (legacy != null && !object.has(newKey)) object.add(newKey, legacy);
	}
}
