package meefy.aetherexpansion.blocks.tileentities;

import net.minecraft.src.EntityPlayer;
import net.minecraft.src.IInventory;
import net.minecraft.src.ItemStack;
import net.minecraft.src.TileEntity;

public class TileEntityLoreBookshelf extends TileEntity implements IInventory {
	private ItemStack[] LoreItemStacks = new ItemStack[1];

	public int getSizeInventory() {
		return this.LoreItemStacks.length;
	}

	public ItemStack getStackInSlot(int i) {
		return this.LoreItemStacks[i];
	}

	public ItemStack decrStackSize(int i, int j) {
		if(this.LoreItemStacks[i] != null) {
			ItemStack itemstack1;
			if(this.LoreItemStacks[i].stackSize <= j) {
				itemstack1 = this.LoreItemStacks[i];
				this.LoreItemStacks[i] = null;
				return itemstack1;
			} else {
				itemstack1 = this.LoreItemStacks[i].splitStack(j);
				if(this.LoreItemStacks[i].stackSize == 0) {
					this.LoreItemStacks[i] = null;
				}

				return itemstack1;
			}
		} else {
			return null;
		}
	}

	public void setInventorySlotContents(int i, ItemStack itemstack) {
		this.LoreItemStacks[i] = itemstack;
		if(itemstack != null && itemstack.stackSize > this.getInventoryStackLimit()) {
			itemstack.stackSize = this.getInventoryStackLimit();
		}

	}

	public String getInvName() {
		return "Lore Bookshelf";
	}

	public int getInventoryStackLimit() {
		return 0;
	}

	public boolean canInteractWith(EntityPlayer var1) {
		return true;
	}
}
