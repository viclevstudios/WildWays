package com.viclev.wildways.mixin;

import com.viclev.wildways.WildwaysConfig;
import net.minecraft.world.entity.monster.Endermite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(Endermite.class)
public class EndermiteMixin {
	@ModifyConstant(method = "aiStep", constant = @Constant(intValue = 2400))
	private int wildways$removeFixedDespawnTimer(int lifetime) {
		return WildwaysConfig.PERSISTENT_ENDERMITES.get() ? Integer.MAX_VALUE : lifetime;
	}
}
