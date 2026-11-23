package com.viclev.wildways.mixin;

import com.viclev.wildways.WorkstationInputs;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.ItemCombinerMenu;
import net.minecraft.world.inventory.ItemCombinerMenuSlotDefinition;
import net.minecraft.world.inventory.MenuType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuStorageMixin extends ItemCombinerMenu {
	protected AnvilMenuStorageMixin(MenuType<?> type, int id, Inventory inventory, ContainerLevelAccess access,
		ItemCombinerMenuSlotDefinition slots) {
		super(type, id, inventory, access, slots);
	}

	@Inject(method = "<init>(ILnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/world/inventory/ContainerLevelAccess;)V", at = @At("TAIL"))
	private void wildways$openStoredInputs(int id, Inventory inventory, ContainerLevelAccess access, CallbackInfo ci) {
		WorkstationInputs.menuOpened(access, this.inputSlots, this);
	}

	@Override
	public boolean stillValid(Player player) {
		return this.inputSlots instanceof WorkstationInputs shared ? shared.stillValid(player) : super.stillValid(player);
	}
}
