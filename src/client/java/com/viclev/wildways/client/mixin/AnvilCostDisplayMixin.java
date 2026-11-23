package com.viclev.wildways.client.mixin;

import com.viclev.wildways.WildwaysConfig;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(AnvilScreen.class)
public class AnvilCostDisplayMixin {
	@ModifyConstant(method = "extractLabels", constant = @Constant(intValue = 40))
	private int wildways$showCostsAboveForty(int limit) {
		return WildwaysConfig.RELAXED_ANVIL_COSTS.get() ? Integer.MAX_VALUE : limit;
	}
}
