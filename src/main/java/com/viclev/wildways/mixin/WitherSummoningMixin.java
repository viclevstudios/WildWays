package com.viclev.wildways.mixin;

import com.viclev.wildways.WildwaysFeature;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.viclev.wildways.WitherSkulls;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WitherSkullBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.pattern.BlockPattern;
import net.minecraft.world.level.block.state.pattern.BlockPatternBuilder;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WitherSkullBlock.class)
public abstract class WitherSummoningMixin {
	@Unique
	private static final List<BlockPattern> WILDWAYS_MIXED_PATTERNS = List.of(
		wildways$mixedWitherPattern("nsg"), wildways$mixedWitherPattern("ngs"),
		wildways$mixedWitherPattern("sng"), wildways$mixedWitherPattern("gns"),
		wildways$mixedWitherPattern("sgn"), wildways$mixedWitherPattern("gsn")
	);

	@Unique
	private static BlockPattern wildways$mixedWitherPattern(String skullRow) {
		return BlockPatternBuilder.start()
			.aisle(skullRow, "###", "~#~")
			.where('s', block -> WitherSkulls.SCULK.matches(block.getState()))
			.where('n', block -> block.getState().is(Blocks.WITHER_SKELETON_SKULL) || block.getState().is(Blocks.WITHER_SKELETON_WALL_SKULL))
			.where('g', block -> WitherSkulls.GOLD.matches(block.getState()))
			.where('#', block -> block.getState().is(BlockTags.WITHER_SUMMON_BASE_BLOCKS))
			.where('~', block -> block.getState().isAir())
			.build();
	}

	@WrapOperation(
		method = "checkSpawn(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/SkullBlockEntity;)V",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;is(Ljava/lang/Object;)Z", ordinal = 0)
	)
	private static boolean wildways$acceptVariant(BlockState state, Object block, Operation<Boolean> original) {
		return original.call(state, block) || WitherSkulls.SCULK.matches(state) || WitherSkulls.GOLD.matches(state);
	}

	@WrapOperation(
		method = "checkSpawn(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/SkullBlockEntity;)V",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/pattern/BlockPattern;find(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/pattern/BlockPattern$BlockPatternMatch;")
	)
	private static BlockPattern.@Nullable BlockPatternMatch wildways$findMixedWither(
		BlockPattern pattern, LevelReader level, BlockPos pos, Operation<BlockPattern.BlockPatternMatch> original
	) {
		BlockPattern.BlockPatternMatch match = original.call(pattern, level, pos);
		if (match != null || !WildwaysFeature.WITHER_SKULLS.enabled()) {
			return match;
		}
		// Vanilla searches only positive offsets from the placed skull, so try both directions of each row.
		for (BlockPattern mixedPattern : WILDWAYS_MIXED_PATTERNS) {
			match = mixedPattern.find(level, pos);
			if (match != null) {
				return match;
			}
		}
		return null;
	}

	@WrapOperation(
		method = "checkSpawn(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/SkullBlockEntity;)V",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z")
	)
	private static boolean wildways$creditMixedSummon(Level level, Entity wither, Operation<Boolean> original,
		@Local BlockPattern.BlockPatternMatch match) {
		boolean spawned = original.call(level, wither);
		// The pattern retains the skull state it matched before vanilla clears the blocks.
		if (spawned && (wildways$isVariant(match.getBlock(0, 0, 0).getState()) || wildways$isVariant(match.getBlock(2, 0, 0).getState()))) {
			for (ServerPlayer player : level.getEntitiesOfClass(ServerPlayer.class, wither.getBoundingBox().inflate(50.0))) {
				WitherSkulls.awardMixedSummon(player);
			}
		}
		return spawned;
	}

	@Unique
	private static boolean wildways$isVariant(BlockState state) {
		return WitherSkulls.SCULK.matches(state) || WitherSkulls.GOLD.matches(state);
	}
}
