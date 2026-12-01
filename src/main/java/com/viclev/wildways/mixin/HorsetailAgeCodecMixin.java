package com.viclev.wildways.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.viclev.wildways.HorsetailCropBlock;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Property.class)
abstract class HorsetailAgeCodecMixin {
	@ModifyReturnValue(method = "valueCodec", at = @At("RETURN"))
	@SuppressWarnings("unchecked")
	private Codec<?> wildways$readLegacyPlantAges(Codec<?> original) {
		if ((Object) this != HorsetailCropBlock.AGE) return original;
		var legacyAge = Codec.STRING.comapFlatMap(age -> switch (age) {
			case "4", "5", "6" -> DataResult.success(2);
			case "7" -> DataResult.success(3);
			default -> DataResult.<Integer>error(() -> "Unknown legacy plant age " + age);
		}, Object::toString);
		return Codec.withAlternative((Codec<Property.Value<Integer>>) original, legacyAge, HorsetailCropBlock.AGE::value);
	}
}
