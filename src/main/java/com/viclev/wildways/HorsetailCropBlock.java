package com.viclev.wildways;

import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.BeetrootBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public final class HorsetailCropBlock extends BeetrootBlock {
	// A separate property instance allows the saved-state codec to handle the legacy crop ages.
	public static final IntegerProperty AGE = IntegerProperty.create("age", 0, MAX_AGE);

	HorsetailCropBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected IntegerProperty getAgeProperty() {
		return AGE;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(AGE);
	}

	@Override
	protected ItemLike getBaseSeedId() {
		return PlantBlocks.HORSETAIL;
	}
}
