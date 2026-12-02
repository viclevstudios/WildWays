package com.viclev.wildways;

import java.util.Collections;
import java.util.List;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

/** Checks storage-block registration and both packing and unpacking recipes. */
public class VolcaniteGameTests {
	@GameTest
	public void oreFortuneMatchesDiamond(GameTestHelper helper) {
		var level = helper.getLevel();
		var tables = level.getServer().reloadableRegistries();
		var diamond = tables.getLootTable(ResourceKey.create(Registries.LOOT_TABLE, Identifier.withDefaultNamespace("blocks/diamond_ore")));
		var volcanite = tables.getLootTable(ResourceKey.create(Registries.LOOT_TABLE, Wildways.id("blocks/volcanite_ore")));
		var fortune = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);
		var tool = new ItemStack(Items.DIAMOND_PICKAXE);
		for (int tier = 0; tier <= 3; tier++) {
			if (tier > 0) tool.enchant(fortune, tier);
			var diamondContext = oreLoot(helper, Blocks.DIAMOND_ORE.defaultBlockState(), tool);
			var volcaniteContext = oreLoot(helper, ModBlocks.VOLCANITE_ORE.defaultBlockState(), tool);
			var diamondRandom = RandomSource.create(42);
			var volcaniteRandom = RandomSource.create(42);
			for (int roll = 0; roll < 64; roll++) {
				int expected = diamond.getRandomItems(diamondContext, diamondRandom).stream().mapToInt(ItemStack::getCount).sum();
				int actual = volcanite.getRandomItems(volcaniteContext, volcaniteRandom).stream().filter(stack -> stack.is(ModItems.RAW_VOLCANITE))
					.mapToInt(ItemStack::getCount).sum();
				helper.assertValueEqual(actual, expected, "Volcanite must match diamond at Fortune tier " + tier);
			}
		}
		helper.succeed();
	}

	private static LootParams oreLoot(GameTestHelper helper, BlockState state, ItemStack tool) {
		return new LootParams.Builder(helper.getLevel())
			.withParameter(LootContextParams.BLOCK_STATE, state)
			.withParameter(LootContextParams.TOOL, tool)
			.withParameter(LootContextParams.ORIGIN, Vec3.ZERO)
			.create(LootContextParamSets.BLOCK);
	}

	@GameTest
	public void storageBlocksPackAndUnpackWithoutMaterialLoss(GameTestHelper helper) {
		helper.assertTrue(ModBlocks.RAW_VOLCANITE_BLOCK.defaultBlockState().is(BlockTags.MINEABLE_WITH_PICKAXE)
			&& ModBlocks.RAW_VOLCANITE_BLOCK.defaultBlockState().is(BlockTags.NEEDS_IRON_TOOL),
			"Raw Volcanite Block must require an iron-tier pickaxe");
		helper.assertTrue(ModBlocks.VOLCANITE_BLOCK.defaultBlockState().is(BlockTags.MINEABLE_WITH_PICKAXE)
			&& ModBlocks.VOLCANITE_BLOCK.defaultBlockState().is(BlockTags.NEEDS_IRON_TOOL),
			"Volcanite Block must require an iron-tier pickaxe");
		this.assertRecipe(helper, CraftingInput.of(3, 3, Collections.nCopies(9, new ItemStack(ModItems.RAW_VOLCANITE))),
			ModBlocks.RAW_VOLCANITE_BLOCK.asItem(), 1);
		this.assertRecipe(helper, CraftingInput.of(1, 1, List.of(new ItemStack(ModBlocks.RAW_VOLCANITE_BLOCK))),
			ModItems.RAW_VOLCANITE, 9);
		this.assertRecipe(helper, CraftingInput.of(3, 3, Collections.nCopies(9, new ItemStack(ModItems.VOLCANITE))),
			ModBlocks.VOLCANITE_BLOCK.asItem(), 1);
		this.assertRecipe(helper, CraftingInput.of(1, 1, List.of(new ItemStack(ModBlocks.VOLCANITE_BLOCK))),
			ModItems.VOLCANITE, 9);
		helper.succeed();
	}

	private void assertRecipe(GameTestHelper helper, CraftingInput input, Item expected, int count) {
		var recipe = helper.getLevel().recipeAccess().getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel());
		helper.assertTrue(recipe.isPresent(), "Storage recipe must be loaded");
		ItemStack result = recipe.orElseThrow().value().assemble(input);
		helper.assertTrue(result.is(expected) && result.getCount() == count,
			"Storage recipe must give the correct item count");
	}
}
