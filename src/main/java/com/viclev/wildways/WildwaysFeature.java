package com.viclev.wildways;

import java.util.EnumSet;
import java.util.Set;
import net.minecraft.resources.Identifier;

/** Optional gameplay content. Registry entries are retained for existing saves. */
public enum WildwaysFeature {
	QUARTZ(WildwaysConfig.ENABLE_QUARTZ),
	AMETHYST(WildwaysConfig.ENABLE_AMETHYST),
	GOLD_REFINEMENT(WildwaysConfig.ENABLE_GOLD_REFINEMENT),
	DIAMOND_REFINEMENT(WildwaysConfig.ENABLE_DIAMOND_REFINEMENT),
	VOLCANITE(WildwaysConfig.ENABLE_VOLCANITE),
	BIOME_COMPASS(WildwaysConfig.ENABLE_BIOME_COMPASS),
	MAPS(WildwaysConfig.ENABLE_MAPS),
	QUARANTINE(WildwaysConfig.ENABLE_QUARANTINE),
	LIGHT_SENSOR(WildwaysConfig.ENABLE_LIGHT_SENSOR),
	BAIT(WildwaysConfig.ENABLE_BAIT),
	HORSETAIL(WildwaysConfig.ENABLE_HORSETAIL),
	COMPOST(WildwaysConfig.ENABLE_COMPOST),
	GOLD_RIPENING(WildwaysConfig.ENABLE_GOLD_RIPENING),
	ENCHANTING(WildwaysConfig.ENABLE_ENCHANTING),
	ARROWS(WildwaysConfig.ENABLE_ARROWS),
	SHELLS(WildwaysConfig.ENABLE_SHELLS),
	NEST(WildwaysConfig.ENABLE_NEST),
	BRICKS(WildwaysConfig.ENABLE_BRICKS),
	END(WildwaysConfig.ENABLE_END),
	WITHER_SKULLS(WildwaysConfig.ENABLE_WITHER_SKULLS),
	UNEASE(WildwaysConfig.ENABLE_UNEASE),
	SUPREME(WildwaysConfig.ENABLE_SUPREME),
	FATAL(WildwaysConfig.ENABLE_FATAL),
	WORKSTATION_STORAGE(WildwaysConfig.ENABLE_WORKSTATION_STORAGE),
	FLETCHING(WildwaysConfig.FLETCHING_TABLE);

	private final WildwaysConfig.Setting<Boolean> setting;
	private static volatile Set<WildwaysFeature> remoteFeatures;

	WildwaysFeature(WildwaysConfig.Setting<Boolean> setting) {
		this.setting = setting;
	}

	public boolean enabled() {
		var remote = remoteFeatures;
		return remote == null ? this.enabledLocally() : remote.contains(this);
	}

	private boolean enabledLocally() {
		return this.setting.get() && switch (this) {
			case NEST, BRICKS, UNEASE -> SHELLS.setting.get();
			default -> true;
		};
	}

	static int localMask() {
		int mask = 0;
		for (var feature : values()) {
			if (feature.enabledLocally()) mask |= 1 << feature.ordinal();
		}
		return mask;
	}

	public static void receiveServerFeatures(int mask) {
		Set<WildwaysFeature> enabled = EnumSet.noneOf(WildwaysFeature.class);
		for (var feature : values()) {
			if ((mask & (1 << feature.ordinal())) != 0) enabled.add(feature);
		}
		remoteFeatures = Set.copyOf(enabled);
	}

	public static void clearServerFeatures() {
		remoteFeatures = null;
	}

	public static boolean itemAvailable(Identifier id) {
		return !id.getNamespace().equals(Wildways.MOD_ID) || itemAvailable(id.getPath());
	}

	static boolean itemAvailable(String path) {
		if (path.equals("enchanted_eye")) return END.enabled() && ENCHANTING.enabled();
		if (path.equals("eye_of_endermites")) return END.enabled() && NEST.enabled();
		if (path.equals("eye_of_volcanite") || path.equals("attuned_eye_of_volcanite")) return END.enabled() && VOLCANITE.enabled();
		if (path.startsWith("eye_of_") || path.equals("lost_eye") || path.equals("awkward_eye") || path.equals("thick_eye")) {
			return END.enabled();
		}
		if (path.startsWith("quartz_")) return QUARTZ.enabled();
		if (path.equals("amethyst_blinker")) return BAIT.enabled();
		if (path.startsWith("amethyst_")) return AMETHYST.enabled();
		if (path.startsWith("volcanite") || path.startsWith("raw_volcanite")) return VOLCANITE.enabled();
		if (path.equals("endermite_shell")) return SHELLS.enabled();
		if (path.equals("endermite_box")) return NEST.enabled();
		if (path.startsWith("endermite_brick")) return BRICKS.enabled();
		if (path.equals("gold_refinement")) return GOLD_REFINEMENT.enabled();
		if (path.equals("diamond_refinement")) return DIAMOND_REFINEMENT.enabled();
		if (path.equals("biome_compass")) return BIOME_COMPASS.enabled();
		if (path.endsWith("_map")) return MAPS.enabled();
		if (path.equals("light_sensor")) return LIGHT_SENSOR.enabled();
		if (path.equals("beetroot_dough") || path.equals("candied_bait")) return BAIT.enabled();
		if (path.equals("horsetail")) return HORSETAIL.enabled();
		if (path.equals("compost") || path.equals("compost_farmland")) return COMPOST.enabled();
		if (path.startsWith("rune_") || path.equals("enchanting_catalyst")) return ENCHANTING.enabled();
		if (path.endsWith("_arrow")) return ARROWS.enabled();
		if (path.endsWith("wither_skull")) return WITHER_SKULLS.enabled();
		return true;
	}
}
