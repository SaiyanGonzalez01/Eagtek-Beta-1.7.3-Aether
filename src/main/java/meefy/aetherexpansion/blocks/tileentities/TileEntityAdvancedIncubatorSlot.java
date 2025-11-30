package meefy.aetherexpansion.blocks.tileentities;

import net.minecraft.src.IInventory;
import net.minecraft.src.Slot;

public class TileEntityAdvancedIncubatorSlot extends Slot {
	public TileEntityAdvancedIncubatorSlot(IInventory inv, int slot, int x, int y) {
		super(inv, slot, x, y);
	}

	public int getSlotStackLimit() {
		return 1;
	}
}
