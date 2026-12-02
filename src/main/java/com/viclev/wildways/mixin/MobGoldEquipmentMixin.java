package com.viclev.wildways.mixin;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Mob.class)
abstract class MobGoldEquipmentMixin {
	@ModifyArg(method = "populateDefaultEquipmentSlots",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Mob;getEquipmentForSlot(Lnet/minecraft/world/entity/EquipmentSlot;I)Lnet/minecraft/world/item/Item;"),
		index = 1)
	private int wildways$replaceSomeGoldArmorWithCopper(int tier) {
		if (Mob.getEquipmentForSlot(EquipmentSlot.HEAD, tier) == Items.GOLDEN_HELMET && ((Mob) (Object) this).getRandom().nextBoolean()) {
			return 1; // Copper in the vanilla spawn equipment table.
		}
		return tier;
	}
}
