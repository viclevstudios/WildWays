package com.viclev.wildways;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureBlockInfo;

/** Keeps Quarantine Grounds available when their optional building blocks are disabled. */
public final class QuarantineContentProcessor implements StructureProcessor {
	public static final MapCodec<QuarantineContentProcessor> MAP_CODEC = MapCodec.unit(new QuarantineContentProcessor());

	@Override
	public MapCodec<QuarantineContentProcessor> codec() {
		return MAP_CODEC;
	}

	@Override
	public StructureBlockInfo processBlock(LevelReader level, BlockPos origin, BlockPos reference, BlockPos sourcePos,
		StructureBlockInfo info, StructurePlaceSettings settings) {
		var state = info.state();
		if (!WildwaysFeature.NEST.enabled() && state.is(ModBlocks.ENDERMITE_BOX)) {
			var direction = state.getValue(EndermiteBoxBlock.FACING);
			var chest = Blocks.CHEST.withPropertiesOf(state)
				.setValue(ChestBlock.FACING, direction.getAxis().isHorizontal() ? direction : Direction.NORTH);
			var data = info.nbt() == null ? null : info.nbt().copy();
			if (data != null) data.putString("id", "minecraft:chest");
			return new StructureBlockInfo(info.pos(), chest, data);
		}
		if (WildwaysFeature.BRICKS.enabled()) return info;

		Block replacement = null;
		if (state.is(ModBlocks.ENDERMITE_BRICKS)) replacement = Blocks.STONE_BRICKS;
		if (state.is(ModBlocks.ENDERMITE_BRICK_STAIRS)) replacement = Blocks.STONE_BRICK_STAIRS;
		if (state.is(ModBlocks.ENDERMITE_BRICK_SLAB)) replacement = Blocks.STONE_BRICK_SLAB;
		if (state.is(ModBlocks.ENDERMITE_BRICK_WALL)) replacement = Blocks.STONE_BRICK_WALL;
		return replacement == null ? info : new StructureBlockInfo(info.pos(), replacement.withPropertiesOf(state), info.nbt());
	}
}
