package cc.cassian.pyrite.inventory;

import cc.cassian.pyrite.registry.PyriteMenus;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ShulkerBoxSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ArmadilloBoxMenu extends AbstractContainerMenu {
	private static final int CONTAINER_SIZE = 9;
	private final Container container;

	public ArmadilloBoxMenu(final int containerId, final Inventory inventory) {
		this(containerId, inventory, new SimpleContainer(CONTAINER_SIZE));
	}

	public ArmadilloBoxMenu(final int containerId, final Inventory inventory, final Container container) {
		super(PyriteMenus.ARMADILLO_BOX, containerId);
		checkContainerSize(container, CONTAINER_SIZE);
		this.container = container;
		container.startOpen(inventory.player);
		this.add3x3GridSlots(container, 62, 17);
		this.addStandardInventorySlots(inventory, 8, 84);
	}

	private void addStandardInventorySlots(Inventory playerInventory, int i, int i1) {
		for(int k = 0; k < 3; ++k) {
			for(int l = 0; l < 9; ++l) {
				this.addSlot(new Slot(playerInventory, l + k * 9 + 9, 8 + l * 18, 84 + k * 18));
			}
		}

		for(int k = 0; k < 9; ++k) {
			this.addSlot(new Slot(playerInventory, k, 8 + k * 18, 142));
		}
	}

	protected void add3x3GridSlots(final Container container, final int left, final int top) {
		for(int y = 0; y < 3; ++y) {
			for(int x = 0; x < 3; ++x) {
				int slot = x + y * 3;
				this.addSlot(new ShulkerBoxSlot(container, slot, left + x * 18, top + y * 18));
			}
		}
	}

	public boolean stillValid(final Player player) {
		return this.container.stillValid(player);
	}

	public ItemStack quickMoveStack(final Player player, final int slotIndex) {
		ItemStack clicked = ItemStack.EMPTY;
		Slot slot = this.slots.get(slotIndex);
		if (slot != null && slot.hasItem()) {
			ItemStack stack = slot.getItem();
			clicked = stack.copy();
			if (slotIndex < this.container.getContainerSize()) {
				if (!this.moveItemStackTo(stack, this.container.getContainerSize(), this.slots.size(), true)) {
					return ItemStack.EMPTY;
				}
			} else if (!this.moveItemStackTo(stack, 0, this.container.getContainerSize(), false)) {
				return ItemStack.EMPTY;
			}

			if (stack.isEmpty()) {
				slot.setByPlayer(ItemStack.EMPTY);
			} else {
				slot.setChanged();
			}
		}

		return clicked;
	}

	public void removed(final Player player) {
		super.removed(player);
		this.container.stopOpen(player);
	}
}
