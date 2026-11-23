package com.viclev.wildways;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TurtleArrowItem extends ArrowItem {
	public TurtleArrowItem(Properties properties) {
		super(properties);
	}

	@Override
	public AbstractArrow createArrow(Level level, ItemStack stack, LivingEntity shooter, ItemStack weapon) {
		return WildwaysFeature.ARROWS.enabled() ? new TurtleArrowEntity(level, shooter, stack, weapon) : super.createArrow(level, stack, shooter, weapon);
	}

	@Override
	public Projectile asProjectile(Level level, Position position, ItemStack stack, Direction direction) {
		return WildwaysFeature.ARROWS.enabled() ? new TurtleArrowEntity(level, position, stack) : super.asProjectile(level, position, stack, direction);
	}
}
