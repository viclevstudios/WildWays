package com.viclev.wildways;

import java.util.Map;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.SmithingTransformRecipe;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EndPortalFrameBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class FeatureConfigGameTests {
	@GameTest
	public void featureSettingsControlLoadedResourcesAndGuide(GameTestHelper helper) {
		var level = helper.getLevel();
		if (Boolean.getBoolean("wildways.test.allFeaturesDisabled")) {
			for (var feature : WildwaysFeature.values()) {
				helper.assertFalse(feature.enabled(), "The disabled test profile must apply to " + feature.name());
			}
		}
		checkRecipe(helper, "light_sensor", WildwaysFeature.LIGHT_SENSOR.enabled());
		checkRecipe(helper, "load_candied_bait", WildwaysFeature.BAIT.enabled());
		checkRecipe(helper, "rune_1", WildwaysFeature.ENCHANTING.enabled());
		checkRecipe(helper, "endermite_box", WildwaysFeature.NEST.enabled());
		checkRecipe(helper, "endermite_bricks", WildwaysFeature.BRICKS.enabled());
		checkRecipe(helper, "eye_of_volcanite", WildwaysFeature.END.enabled() && WildwaysFeature.VOLCANITE.enabled());
		var goldRecipe = level.getServer().getRecipeManager().byKey(ResourceKey.create(Registries.RECIPE,
			Identifier.withDefaultNamespace("golden_pickaxe"))).orElseThrow();
		helper.assertTrue((goldRecipe.value() instanceof SmithingTransformRecipe) == WildwaysFeature.GOLD_REFINEMENT.enabled(),
			"Disabling Gold Refinement must expose the vanilla Golden Pickaxe recipe");
		var structureSets = level.registryAccess().lookupOrThrow(Registries.STRUCTURE_SET);
		helper.assertTrue(structureSets.get(ResourceKey.create(Registries.STRUCTURE_SET, Wildways.id("quarantine_grounds"))).isPresent()
			== WildwaysFeature.QUARANTINE.enabled(), "Quarantine structure starts must follow the feature setting");

		var player = helper.makeMockServerPlayerInLevel();
		var quests = QuestBookItem.readProgress(player);
		helper.assertTrue(quests.containsKey(Wildways.id("quests/read_light_sensor")) == WildwaysFeature.LIGHT_SENSOR.enabled(),
			"The guide must follow the server's light sensor setting");
		helper.assertTrue(quests.containsKey(Wildways.id("quests/fletch_arrows")) == WildwaysFeature.FLETCHING.enabled(),
			"The guide must follow the server's fletching setting");
		helper.assertTrue(quests.containsKey(Wildways.id("quests/activate_end_portal")) == WildwaysFeature.END.enabled(),
			"The guide must follow the server's End setting");
		helper.assertTrue(FeatureState.itemAvailable(new ItemStack(ModItems.BIOME_COMPASS)) == WildwaysFeature.BIOME_COMPASS.enabled(),
			"An existing biome compass must follow the item availability setting");
		BlockPos frame = new BlockPos(1, 1, 1);
		helper.setBlock(frame, Blocks.END_PORTAL_FRAME);
		BlockPos pos = helper.absolutePos(frame);
		var eye = new ItemStack(Items.ENDER_EYE);
		player.setItemInHand(InteractionHand.MAIN_HAND, eye);
		player.gameMode.useItemOn(player, level, eye, InteractionHand.MAIN_HAND,
			new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, false));
		helper.assertBlockProperty(frame, EndPortalFrameBlock.HAS_EYE, !WildwaysFeature.END.enabled());
		helper.succeed();
	}

	@GameTest
	public void guideReconnectsVisibleQuestsAfterRemovingTheirParent(GameTestHelper helper) {
		var visible = QuestGuide.visibleGroups(Map.of(
			Wildways.id("quests/plant_seed"), new QuestGuide.Progress(1, 1),
			Wildways.id("quests/till_compost"), new QuestGuide.Progress(0, 1)));
		helper.assertValueEqual(visible.size(), 1, "Visible chapters");
		var quests = visible.getFirst().quests();
		helper.assertValueEqual(quests.size(), 2, "Visible quests");
		helper.assertValueEqual(quests.getLast().parent(), "plant_seed", "Nearest visible parent");
		helper.succeed();
	}

	private static void checkRecipe(GameTestHelper helper, String name, boolean expected) {
		ResourceKey<Recipe<?>> key = ResourceKey.create(Registries.RECIPE, Wildways.id(name));
		helper.assertTrue(helper.getLevel().getServer().getRecipeManager().byKey(key).isPresent() == expected,
			"Recipe availability must follow the feature setting: " + name);
	}
}
