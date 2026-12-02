package com.viclev.wildways;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;

public final class ModLootTables {
	private static final ResourceKey<LootTable> PIGLIN_BRUTE = vanilla("entities/piglin_brute");
	private static final ResourceKey<LootTable> BASTION_TREASURE = vanilla("chests/bastion_treasure");
	private static final ResourceKey<LootTable> BASTION_OTHER = vanilla("chests/bastion_other");
	private static final ResourceKey<LootTable> TRAIL_RUINS_COMMON = vanilla("archaeology/trail_ruins_common");
	private static final java.util.Set<ResourceKey<LootTable>> BASTION_CHESTS = java.util.Set.of(
		vanilla("chests/bastion_bridge"), vanilla("chests/bastion_hoglin_stable"),
		BASTION_TREASURE
	);

	private ModLootTables() {
	}

	public static void initialize() {
		LootTableEvents.MODIFY_DROPS.register((table, context, drops) -> {
			var id = table.unwrapKey().map(ResourceKey::identifier).orElse(null);
			if (id == null) return;
			String path = id.getPath();
			if (path.equals("chests/bastion_other") && !WildwaysConfig.VOLCANITE_BASTION_LOOT.get()) {
				drops.removeIf(stack -> stack.is(ModItems.VOLCANITE));
			}
			if (table.is(TRAIL_RUINS_COMMON) && !drops.isEmpty()) {
				if (!WildwaysFeature.END.enabled() && drops.getFirst().is(ModItems.LOST_EYE)) {
					drops.set(0, new net.minecraft.world.item.ItemStack(Items.EMERALD));
				} else if (WildwaysFeature.END.enabled() && !WildwaysFeature.ENCHANTING.enabled()
					&& context.getRandom().nextFloat() < 2.0F / 47) {
					drops.set(0, new net.minecraft.world.item.ItemStack(ModItems.LOST_EYE));
				}
			}
			if (id.getNamespace().equals("minecraft") || path.startsWith("chests/")) {
				drops.removeIf(stack -> !FeatureState.itemAvailable(stack) && !path.startsWith("blocks/"));
			}
			if (id.getNamespace().equals("minecraft") && path.startsWith("chests/")) {
				drops.removeIf(stack -> (ProgressionItems.GOLD_SET.contains(stack.getItem())
					|| ProgressionItems.GOLD_TOOLS.contains(stack.getItem()) || stack.is(Items.GOLDEN_SPEAR))
					&& context.getRandom().nextBoolean());
			}
			if (!WildwaysFeature.ENCHANTING.enabled() && id.getNamespace().equals(Wildways.MOD_ID)
				&& (path.startsWith("chests/dungeon_")
				|| path.equals("chests/monument_supply"))) {
				drops.removeIf(stack -> stack.is(Items.ENCHANTED_BOOK));
			}
		});
		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			// The vanilla trade rebalance pack supplies this table as a datapack.
			if (WildwaysFeature.END.enabled() && key.equals(BuiltInLootTables.JUNGLE_TEMPLE)) {
				tableBuilder.withPool(chancePool(ModItems.EYE_OF_THE_TIGER, 1, 1));
			}
			if (!source.isBuiltin()) {
				return;
			}

			if (WildwaysFeature.ENCHANTING.enabled() && WildwaysConfig.TRIAL_VAULT_BOOK_LOOT.get() && isTrialVault(key)) {
				tableBuilder.withPool(LootPool.lootPool()
					.add(LootItem.lootTableItem(Items.BOOK).setWeight(1)
						.apply(EnchantRandomlyFunction.randomApplicableEnchantment(registries.lookupOrThrow(Registries.ENCHANTMENT))))
					.add(EmptyLootItem.emptyItem().setWeight(9)));
			}

			if (WildwaysFeature.END.enabled() && key.equals(PIGLIN_BRUTE)) {
				tableBuilder.withPool(chancePool(ModItems.EYE_OF_THE_BRUTE, 1, 2));
			}
			if (WildwaysFeature.END.enabled() && !WildwaysFeature.ENCHANTING.enabled()) {
				if (key.equals(BuiltInLootTables.IGLOO_CHEST)) {
					tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.EYE_OF_ICE)));
				} else if (key.equals(BuiltInLootTables.VILLAGE_SNOWY_HOUSE)) {
					tableBuilder.withPool(chancePool(ModItems.EYE_OF_ICE, 1, 9));
				}
			}

			if (WildwaysFeature.VOLCANITE.enabled() && WildwaysConfig.VOLCANITE_BASTION_LOOT.get()
				&& (BASTION_CHESTS.contains(key) || key.equals(BASTION_OTHER) && !WildwaysFeature.ENCHANTING.enabled())) {
				boolean treasure = key.equals(BASTION_TREASURE);
				tableBuilder.withPool(LootPool.lootPool()
					.add(LootItem.lootTableItem(ModItems.VOLCANITE)
						.setWeight(treasure ? 3 : 1)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))))
					.add(EmptyLootItem.emptyItem().setWeight(treasure ? 17 : 19)));
			}
		});
	}

	private static boolean isTrialVault(ResourceKey<LootTable> key) {
		String path = key.identifier().getPath();
		return path.equals("chests/trial_chambers/reward_common")
			|| path.equals("chests/trial_chambers/reward_ominous_common");
	}

	private static LootPool.Builder chancePool(net.minecraft.world.item.Item item, int itemWeight, int emptyWeight) {
		return LootPool.lootPool()
			.add(LootItem.lootTableItem(item).setWeight(itemWeight))
			.add(EmptyLootItem.emptyItem().setWeight(emptyWeight));
	}

	private static ResourceKey<LootTable> vanilla(String path) {
		return ResourceKey.create(Registries.LOOT_TABLE, Identifier.withDefaultNamespace(path));
	}
}
