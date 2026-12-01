package com.viclev.wildways.mixin;

import com.viclev.wildways.HorsetailSaveMigration;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MappedRegistry.class)
abstract class HorsetailRegistryMigrationMixin<T> {
	@Shadow public abstract ResourceKey<? extends Registry<T>> key();

	// Both block-state and item codecs resolve names through this lookup.
	@ModifyVariable(method = "get(Lnet/minecraft/resources/Identifier;)Ljava/util/Optional;",
		at = @At("HEAD"), argsOnly = true)
	private Identifier wildways$resolveLegacyPlant(Identifier id) {
		if (HorsetailSaveMigration.LEGACY_ID.equals(id) && (this.key().equals(Registries.ITEM) || this.key().equals(Registries.BLOCK))) {
			return HorsetailSaveMigration.ID;
		}
		return id;
	}

	@ModifyVariable(method = "get(Lnet/minecraft/resources/ResourceKey;)Ljava/util/Optional;",
		at = @At("HEAD"), argsOnly = true)
	private ResourceKey<T> wildways$resolveLegacyPlantKey(ResourceKey<T> key) {
		Identifier id = this.wildways$resolveLegacyPlant(key.identifier());
		return id.equals(key.identifier()) ? key : ResourceKey.create(this.key(), id);
	}
}
