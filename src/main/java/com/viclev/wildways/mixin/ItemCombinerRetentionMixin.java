package com.viclev.wildways.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.viclev.wildways.WorkstationInputs;
import java.util.function.BiConsumer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.ItemCombinerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemCombinerMenu.class)
public class ItemCombinerRetentionMixin {
	@Shadow @Final protected ContainerLevelAccess access;
	@Shadow @Final protected Container inputSlots;

	@ModifyExpressionValue(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/ItemCombinerMenu;createContainer(I)Lnet/minecraft/world/SimpleContainer;"))
	private SimpleContainer wildways$useAnvilStorage(SimpleContainer normal) {
		return (Object) this instanceof AnvilMenu ? WorkstationInputs.forMenu(this.access, normal) : normal;
	}

	@Redirect(method = "removed", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/ContainerLevelAccess;execute(Ljava/util/function/BiConsumer;)V"))
	private void wildways$keepAnvilInputs(ContainerLevelAccess access, BiConsumer<Level, BlockPos> action) {
		if (this.inputSlots instanceof WorkstationInputs shared) {
			shared.removeViewer((ItemCombinerMenu) (Object) this);
		} else {
			access.execute(action);
		}
	}
}
