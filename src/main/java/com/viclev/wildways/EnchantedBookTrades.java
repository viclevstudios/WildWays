package com.viclev.wildways;

import java.util.Optional;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.entity.npc.wanderingtrader.WanderingTrader;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;

/** Adds the planned master books and the wandering trader's Wildways offers. */
public final class EnchantedBookTrades {
	private static final String MASTER_MARKER = "wildways:master_book_offer";
	private static final String TRADER_MARKER = "wildways:wandering_book_offer";

	private EnchantedBookTrades() {
	}

	public static void initialize() {
		UseEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
			if (!(world instanceof ServerLevel level) || player.isSpectator() || !entity.isAlive()) {
				return InteractionResult.PASS;
			}
			if (entity instanceof WanderingTrader trader) {
				MerchantOffers offers = trader.getOffers();
				if (WildwaysFeature.ENCHANTING.enabled() && WildwaysConfig.BONUS_BOOK_TRADES.get() && !trader.entityTags().contains(TRADER_MARKER)) {
					ItemStack book = EnchantedBookSources.randomBook(level, trader.getRandom());
					if (!book.isEmpty()) {
						offers.add(offer(book, 20));
						trader.addTag(TRADER_MARKER);
					}
				}
				if (WildwaysConfig.TRADER_EXPLORATION_OFFERS.get()) {
					ensureExplorationOffer(level, trader, offers);
				}
			} else if (entity instanceof Villager villager && !villager.isBaby() && !villager.isTrading()) {
				boolean masterBookAdded = villager.entityTags().contains(MASTER_MARKER);
				AmethystEquipmentTrades.update(level, villager, masterBookAdded);
				if (WildwaysFeature.ENCHANTING.enabled() && WildwaysConfig.BONUS_BOOK_TRADES.get() && villager.getVillagerData().level() >= 5 && !masterBookAdded) {
					addMasterBook(level, villager);
				}
			}
			return InteractionResult.PASS;
		});
	}

	private static void addMasterBook(ServerLevel level, Villager villager) {
		ResourceKey<Enchantment> enchantment = masterBook(villager);
		if (enchantment != null) {
			MerchantOffers offers = villager.getOffers();
			// Toolsmiths and weaponsmiths have one vanilla master offer. Keep it alongside the book.
			if (!offers.isEmpty() && AmethystEquipmentTrades.masterEquipment(villager) == null) {
				offers.removeLast();
			}
			offers.add(offer(EnchantedBookSources.book(level, enchantment), price(enchantment)));
		}
		villager.addTag(MASTER_MARKER);
	}

	private static void ensureExplorationOffer(ServerLevel level, WanderingTrader trader, MerchantOffers offers) {
		for (int index = 0; index < offers.size(); index++) {
			MerchantOffer existing = offers.get(index);
			if (WildwaysFeature.BIOME_COMPASS.enabled() && existing.getResult().is(ModItems.BIOME_COMPASS)) {
				if (existing.getMaxUses() != 1) {
					offers.set(index, explorationOffer(existing.getResult(), 20, Math.min(existing.getUses(), 1)));
				}
				return;
			}
			if (WildwaysFeature.MAPS.enabled() && StructureMaps.isTradeMap(existing.getResult())) {
				return;
			}
		}

		var random = trader.getRandom();
		if (WildwaysFeature.MAPS.enabled() && (!WildwaysFeature.BIOME_COMPASS.enabled() || random.nextBoolean())) {
			ItemStack map = StructureMaps.createTradeMap(level, trader.position(), random);
			if (!map.isEmpty()) {
				offers.add(explorationOffer(map, 12 + random.nextInt(9), 0));
				return;
			}
		}
		if (WildwaysFeature.BIOME_COMPASS.enabled()) offers.add(explorationOffer(new ItemStack(ModItems.BIOME_COMPASS), 20, 0));
	}

	private static MerchantOffer explorationOffer(ItemStack result, int emeralds, int uses) {
		return new MerchantOffer(new ItemCost(Items.EMERALD, emeralds), Optional.empty(), result, uses, 1, 10, 0.0F);
	}

	private static ResourceKey<Enchantment> masterBook(Villager villager) {
		var profession = villager.getVillagerData().profession();
		if (profession.is(VillagerProfession.TOOLSMITH)) {
			return Enchantments.FORTUNE;
		}
		if (profession.is(VillagerProfession.MASON)) {
			return Enchantments.SILK_TOUCH;
		}
		if (profession.is(VillagerProfession.WEAPONSMITH)) {
			return Enchantments.LOOTING;
		}
		if (profession.is(VillagerProfession.FLETCHER)) {
			return Enchantments.INFINITY;
		}
		if (profession.is(VillagerProfession.FISHERMAN)) {
			return villager.getRandom().nextBoolean() ? Enchantments.LUCK_OF_THE_SEA : Enchantments.LURE;
		}
		return null;
	}

	private static int price(ResourceKey<Enchantment> enchantment) {
		if (enchantment == Enchantments.FORTUNE || enchantment == Enchantments.SILK_TOUCH
			|| enchantment == Enchantments.LOOTING) {
			return 24;
		}
		return 16;
	}

	private static MerchantOffer offer(ItemStack book, int emeralds) {
		return new MerchantOffer(new ItemCost(Items.EMERALD, emeralds), book, 12, 30, 0.05F);
	}
}
