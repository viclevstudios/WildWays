package com.viclev.wildways.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.viclev.wildways.FeatureData;
import com.viclev.wildways.Wildways;
import java.io.InputStream;
import net.fabricmc.fabric.api.resource.v1.pack.ModPackResources;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.IoSupplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.fabricmc.fabric.impl.resource.pack.ModNioPackResources", remap = false)
abstract class FeaturePackMixin {
	@Inject(method = "getResource", at = @At("HEAD"), cancellable = true)
	private void wildways$hideDisabledResource(PackType type, Identifier id, CallbackInfoReturnable<IoSupplier<InputStream>> cir) {
		if (wildways$isOwnServerPack(type) && !FeatureData.available(id)) {
			cir.setReturnValue(null);
		}
	}

	@ModifyReturnValue(method = "getResource", at = @At("RETURN"))
	private IoSupplier<InputStream> wildways$filterQuestResource(IoSupplier<InputStream> input, PackType type, Identifier id) {
		return wildways$isOwnServerPack(type) ? FeatureData.filterAdvancementRecipes(id, input) : input;
	}

	@ModifyVariable(method = "listResources", at = @At("HEAD"), argsOnly = true)
	private ResourceOutput wildways$hideDisabledResources(ResourceOutput output, PackType type) {
		if (!wildways$isOwnServerPack(type)) return output;
		return (id, supplier) -> {
			if (FeatureData.available(id)) output.accept(id, FeatureData.filterAdvancementRecipes(id, supplier));
		};
	}

	@org.spongepowered.asm.mixin.Unique
	private boolean wildways$isOwnServerPack(PackType type) {
		return type == PackType.SERVER_DATA
			&& ((ModPackResources) this).getFabricModMetadata().getId().equals(Wildways.MOD_ID);
	}
}
