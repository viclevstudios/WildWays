package com.viclev.wildways.mixin;

import com.viclev.wildways.GoldToolStats;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ZombifiedPiglin.class)
abstract class ZombifiedPiglinGoldEquipmentMixin {
	@ModifyArg(method = "populateDefaultEquipmentSlots",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/zombie/ZombifiedPiglin;setItemSlot(Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V"),
		index = 1)
	private ItemStack wildways$reduceGoldWeapons(ItemStack stack) {
		return GoldToolStats.reduceSpawnedGoldWeapon(stack, ((ZombifiedPiglin) (Object) this).getRandom());
	}
}
