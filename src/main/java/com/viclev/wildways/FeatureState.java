package com.viclev.wildways;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.ItemStack;

public record FeatureState(int mask) implements CustomPacketPayload {
	public static final Type<FeatureState> TYPE = new Type<>(Wildways.id("features"));
	private static final StreamCodec<RegistryFriendlyByteBuf, FeatureState> CODEC =
		StreamCodec.composite(ByteBufCodecs.VAR_INT, FeatureState::mask, FeatureState::new);
	private static final TagKey<Potion> SUPREME = TagKey.create(Registries.POTION, Wildways.id("supreme_potions"));
	private static final TagKey<Potion> FATAL = TagKey.create(Registries.POTION, Wildways.id("fatal_potions"));

	@Override
	public Type<FeatureState> type() {
		return TYPE;
	}

	static void initialize() {
		PayloadTypeRegistry.clientboundPlay().register(TYPE, CODEC);
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			if (ServerPlayNetworking.canSend(handler.getPlayer(), TYPE)) {
				sender.sendPacket(new FeatureState(WildwaysFeature.localMask()));
			}
		});
		CreativeModeTabEvents.MODIFY_OUTPUT_ALL.register((tab, output) -> {
			output.getDisplayStacks().removeIf(stack -> !itemAvailable(stack));
			output.getSearchTabStacks().removeIf(stack -> !itemAvailable(stack));
		});
		UseItemCallback.EVENT.register((player, level, hand) -> itemAvailable(player.getItemInHand(hand))
			? InteractionResult.PASS : InteractionResult.FAIL);
		UseBlockCallback.EVENT.register((player, level, hand, hit) -> itemAvailable(player.getItemInHand(hand))
			? InteractionResult.PASS : InteractionResult.FAIL);
		UseEntityCallback.EVENT.register((player, level, hand, entity, hit) -> itemAvailable(player.getItemInHand(hand))
			? InteractionResult.PASS : InteractionResult.FAIL);
		AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> itemAvailable(player.getItemInHand(hand))
			? InteractionResult.PASS : InteractionResult.FAIL);
		AttackEntityCallback.EVENT.register((player, level, hand, entity, hit) -> itemAvailable(player.getItemInHand(hand))
			? InteractionResult.PASS : InteractionResult.FAIL);
	}

	public static boolean itemAvailable(ItemStack stack) {
		PotionContents potion = stack.get(DataComponents.POTION_CONTENTS);
		return WildwaysFeature.itemAvailable(BuiltInRegistries.ITEM.getKey(stack.getItem()))
			&& (potion == null || potionAvailable(potion));
	}

	public static boolean potionAvailable(PotionContents potion) {
		return (WildwaysFeature.SUPREME.enabled() || !potion.is(SUPREME))
			&& (WildwaysFeature.FATAL.enabled() || !potion.is(FATAL))
			&& (WildwaysFeature.UNEASE.enabled() || (!potion.is(ModPotions.UNEASE) && !potion.is(ModPotions.STRONG_UNEASE)));
	}
}
