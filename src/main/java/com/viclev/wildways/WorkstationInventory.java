package com.viclev.wildways;

import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** Small persistent inventory shared by the enchanting table and anvil. */
public interface WorkstationInventory extends Container {
	WorkstationInputs wildways$inputs();

	default void wildways$load(ValueInput input) {
		var items = this.wildways$inputs().getItems();
		items.clear();
		ContainerHelper.loadAllItems(input, items);
	}

	default void wildways$save(ValueOutput output) {
		ContainerHelper.saveAllItems(output, this.wildways$inputs().getItems(), false);
	}

	@Override
	default int getContainerSize() {
		return this.wildways$inputs().getContainerSize();
	}

	@Override
	default boolean isEmpty() {
		return this.wildways$inputs().isEmpty();
	}

	@Override
	default ItemStack getItem(int slot) {
		return this.wildways$inputs().getItem(slot);
	}

	@Override
	default ItemStack removeItem(int slot, int amount) {
		return this.wildways$inputs().removeItem(slot, amount);
	}

	@Override
	default ItemStack removeItemNoUpdate(int slot) {
		return this.wildways$inputs().removeItemNoUpdate(slot);
	}

	@Override
	default void setItem(int slot, ItemStack stack) {
		this.wildways$inputs().setItem(slot, stack);
	}

	@Override
	default boolean stillValid(Player player) {
		return this.wildways$inputs().stillValid(player);
	}

	@Override
	default void clearContent() {
		this.wildways$inputs().clearContent();
	}

}
