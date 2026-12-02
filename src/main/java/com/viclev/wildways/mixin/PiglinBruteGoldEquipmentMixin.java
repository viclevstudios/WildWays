package com.viclev.wildways.mixin;

import com.viclev.wildways.GoldToolStats;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(PiglinBrute.class)
abstract class PiglinBruteGoldEquipmentMixin {
	@ModifyArg(method = "populateDefaultEquipmentSlots",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/piglin/PiglinBrute;setItemSlot(Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V"),
		index = 1)
	private ItemStack wildways$reduceGoldAxes(ItemStack stack) {
		return GoldToolStats.reduceSpawnedGoldWeapon(stack, ((PiglinBrute) (Object) this).getRandom());
	}
}
