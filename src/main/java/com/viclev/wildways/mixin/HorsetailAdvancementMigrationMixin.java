package com.viclev.wildways.mixin;

import com.google.gson.JsonElement;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.viclev.wildways.HorsetailSaveMigration;
import net.minecraft.server.PlayerAdvancements;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerAdvancements.class)
abstract class HorsetailAdvancementMigrationMixin {
	@ModifyExpressionValue(method = "load", at = @At(value = "INVOKE",
		target = "Lnet/minecraft/util/StrictJsonParser;parse(Ljava/io/Reader;)Lcom/google/gson/JsonElement;"))
	private JsonElement wildways$renameSavedPlantQuests(JsonElement data) {
		HorsetailSaveMigration.renameAdvancements(data);
		return data;
	}
}
