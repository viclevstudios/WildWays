package com.viclev.wildways;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.ToIntFunction;
import net.minecraft.core.BlockPos;

/** Estimates the average under an occupied template footprint, measuring steep sites in full. */
public final class QuarantineGroundSampler {
	private static final int CELL_WIDTH = 4;
	private static final int MAX_GENTLE_RELIEF = 2;

	private QuarantineGroundSampler() {
	}

	public static int averageHeight(Set<BlockPos> footprint, ToIntFunction<BlockPos> heightAt) {
		if (footprint.size() <= CELL_WIDTH * CELL_WIDTH) {
			return exactAverage(footprint, heightAt);
		}

		Map<Long, List<BlockPos>> cells = new HashMap<>();
		for (BlockPos pos : footprint) {
			long cell = BlockPos.asLong(Math.floorDiv(pos.getX(), CELL_WIDTH), 0, Math.floorDiv(pos.getZ(), CELL_WIDTH));
			cells.computeIfAbsent(cell, ignored -> new ArrayList<>()).add(pos);
		}

		Map<BlockPos, Integer> samples = new HashMap<>();
		long weightedHeight = 0;
		int lowest = Integer.MAX_VALUE;
		int highest = Integer.MIN_VALUE;
		for (var cell : cells.values()) {
			BlockPos sample = centerColumn(cell);
			int height = heightAt.applyAsInt(sample);
			samples.put(sample, height);
			weightedHeight += (long) height * cell.size();
			lowest = Math.min(lowest, height);
			highest = Math.max(highest, height);
		}
		if (highest - lowest > MAX_GENTLE_RELIEF) {
			return exactAverage(footprint, pos -> {
				Integer sampled = samples.get(pos);
				return sampled != null ? sampled : heightAt.applyAsInt(pos);
			});
		}
		return (int) Math.floorDiv(weightedHeight, footprint.size());
	}

	private static int exactAverage(Set<BlockPos> footprint, ToIntFunction<BlockPos> heightAt) {
		long total = 0;
		for (BlockPos pos : footprint) total += heightAt.applyAsInt(pos);
		return (int) Math.floorDiv(total, footprint.size());
	}

	// Use an occupied column nearest the centroid so holes and partial edge cells get their true weight.
	private static BlockPos centerColumn(List<BlockPos> cell) {
		double centerX = 0;
		double centerZ = 0;
		for (BlockPos pos : cell) {
			centerX += pos.getX();
			centerZ += pos.getZ();
		}
		centerX /= cell.size();
		centerZ /= cell.size();
		BlockPos best = cell.getFirst();
		double bestDistance = Double.POSITIVE_INFINITY;
		for (BlockPos pos : cell) {
			double dx = pos.getX() - centerX;
			double dz = pos.getZ() - centerZ;
			double distance = dx * dx + dz * dz;
			if (distance < bestDistance || (distance == bestDistance && pos.compareTo(best) < 0)) {
				best = pos;
				bestDistance = distance;
			}
		}
		return best;
	}
}
