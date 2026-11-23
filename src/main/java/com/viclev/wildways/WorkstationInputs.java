package com.viclev.wildways;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

/** One set of input slots per placed workstation. Each viewer computes their own result. */
public final class WorkstationInputs extends SimpleContainer {
	private final BlockEntity owner;
	private final Set<AbstractContainerMenu> viewers = new HashSet<>();

	public WorkstationInputs(BlockEntity owner, int size) {
		super(size);
		this.owner = owner;
	}

	public static SimpleContainer forMenu(ContainerLevelAccess access, SimpleContainer fallback) {
		if (!WildwaysFeature.WORKSTATION_STORAGE.enabled()) return fallback;
		return access.evaluate((level, pos) -> !level.isClientSide() && level.getBlockEntity(pos) instanceof WorkstationInventory stored
			&& stored.getContainerSize() == fallback.getContainerSize() ? stored.wildways$inputs() : fallback, fallback);
	}

	/** Called after the menu has initialized its result slot, costs and selection. */
	public static void menuOpened(ContainerLevelAccess access, Container inputs, AbstractContainerMenu menu) {
		if (inputs instanceof WorkstationInputs shared) {
			shared.viewers.add(menu);
			menu.slotsChanged(shared);
		} else if (!WildwaysFeature.WORKSTATION_STORAGE.enabled()) {
			access.execute((level, pos) -> {
				if (!level.isClientSide() && level.getBlockEntity(pos) instanceof WorkstationInventory stored
					&& stored.getContainerSize() == inputs.getContainerSize() && !stored.isEmpty()) {
					// Recover inputs left in the block before storage was disabled, once.
					for (int i = 0; i < inputs.getContainerSize(); i++) {
						ItemStack stack = stored.removeItemNoUpdate(i);
						if (!stack.isEmpty()) inputs.setItem(i, stack);
					}
					stored.setChanged();
				}
			});
		}
	}

	public void removeViewer(AbstractContainerMenu menu) {
		this.viewers.remove(menu);
	}

	public void notifyViewers() {
		for (AbstractContainerMenu menu : this.viewers) menu.slotsChanged(this);
	}

	@Override
	public void setChanged() {
		this.owner.setChanged();
	}

	@Override
	public boolean stillValid(Player player) {
		return Container.stillValidBlockEntity(this.owner, player);
	}
}
