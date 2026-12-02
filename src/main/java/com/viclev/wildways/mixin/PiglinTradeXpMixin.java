package com.viclev.wildways.mixin;

import com.viclev.wildways.XpProgression;
import com.viclev.wildways.ProgressionItems;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(PiglinAi.class)
public abstract class PiglinTradeXpMixin {
	@Inject(method = "isWearingSafeArmor", at = @At("RETURN"), cancellable = true)
	private static void wildways$recognizeGoldHeritage(LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
		if (cir.getReturnValue()) return;
		for (var slot : EquipmentSlotGroup.ARMOR) {
			ItemStack stack = entity.getItemBySlot(slot);
			if (ProgressionItems.isArmorEquipment(stack.getItem()) && ProgressionItems.hasGoldHeritage(stack)) {
				cir.setReturnValue(true);
				return;
			}
		}
	}

	@Inject(method = "getBarterResponseItems", at = @At("TAIL"))
	private static void wildways$rewardFirstPiglinTrade(Piglin piglin, CallbackInfoReturnable<List<ItemStack>> cir) {
		if (!cir.getReturnValue().isEmpty()) {
			XpProgression.awardFirstPiglinTrade(piglin);
		}
	}
}
