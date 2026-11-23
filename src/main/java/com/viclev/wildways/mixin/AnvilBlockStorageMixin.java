package com.viclev.wildways.mixin;

import com.viclev.wildways.AnvilStorageBlockEntity;
import com.viclev.wildways.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AnvilBlock.class)
public abstract class AnvilBlockStorageMixin extends FallingBlock implements EntityBlock {
	protected AnvilBlockStorageMixin(Properties properties) {
		super(properties);
	}

	@Override
	protected boolean shouldChangedStateKeepBlockEntity(BlockState oldState) {
		return ModBlockEntities.ANVIL_STORAGE.isValid(oldState) || super.shouldChangedStateKeepBlockEntity(oldState);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new AnvilStorageBlockEntity(pos, state);
	}
}
