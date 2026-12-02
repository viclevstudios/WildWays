package com.viclev.wildways.mixin;

import com.viclev.wildways.GoldToolStats;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Piglin.class)
abstract class PiglinGoldEquipmentMixin {
	@ModifyConstant(method = "maybeWearArmor", constant = @Constant(floatValue = 0.1F))
	private float wildways$halveGoldArmorChance(float chance) {
		return chance / 2;
	}

	@Inject(method = "createSpawnWeapon", at = @At("RETURN"), cancellable = true)
	private void wildways$reduceGoldWeapons(CallbackInfoReturnable<ItemStack> cir) {
		cir.setReturnValue(GoldToolStats.reduceSpawnedGoldWeapon(cir.getReturnValue(), ((Piglin) (Object) this).getRandom()));
	}
}
