package com.viclev.wildways.mixin;

import com.viclev.wildways.WildwaysConfig;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PotionItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(PotionItem.class)
public class PotionItemStackSizeMixin {
	@ModifyVariable(method = "<init>", at = @At("HEAD"), argsOnly = true)
	private static Item.Properties wildways$makeNormalPotionsStackToEight(Item.Properties properties) {
		return properties.stacksTo(WildwaysConfig.POTION_STACK_SIZE.get());
	}
}
