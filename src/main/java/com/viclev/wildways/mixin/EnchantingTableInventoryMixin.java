package com.viclev.wildways.mixin;

import com.viclev.wildways.EnchantingTableShelves;
import com.viclev.wildways.WorkstationInventory;
import com.viclev.wildways.WorkstationInputs;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnchantingTableBlockEntity.class)
public abstract class EnchantingTableInventoryMixin extends BlockEntity implements WorkstationInventory, EnchantingTableShelves {
	@Unique private final WorkstationInputs wildways$storedInputs = new WorkstationInputs(this, 5);
	@Unique private long wildways$nextShelfCheck = Long.MIN_VALUE;
	@Unique private int wildways$shelfCount;

	private EnchantingTableInventoryMixin() { super(null, null, null); }

	@Override public WorkstationInputs wildways$inputs() { return this.wildways$storedInputs; }
	@Override
	public int wildways$countShelves(boolean verifyForPickup) {
		long tick = this.level.getGameTime();
		if (verifyForPickup || tick >= this.wildways$nextShelfCheck) {
			int count = 0;
			for (var offset : EnchantingTableBlock.BOOKSHELF_OFFSETS) {
				if (EnchantingTableBlock.isValidBookShelf(this.level, this.worldPosition, offset)) count++;
			}
			this.wildways$shelfCount = count;
			this.wildways$nextShelfCheck = tick + 10;
		}
		return this.wildways$shelfCount;
	}

	@Override public void setChanged() {
		super.setChanged();
		if (this.level != null && !this.level.isClientSide()) {
			this.wildways$storedInputs.notifyViewers();
			this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
		}
	}

	@Inject(method = "saveAdditional", at = @At("TAIL"))
	private void wildways$saveItems(ValueOutput output, CallbackInfo ci) { this.wildways$save(output); }

	@Inject(method = "loadAdditional", at = @At("TAIL"))
	private void wildways$loadItems(ValueInput input, CallbackInfo ci) { this.wildways$load(input); }

	@Override public Packet<ClientGamePacketListener> getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
	@Override public CompoundTag getUpdateTag(HolderLookup.Provider registries) { return this.saveWithoutMetadata(registries); }
}
