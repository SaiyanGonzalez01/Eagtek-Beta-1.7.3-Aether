package net.minecraft.src.forge;

import net.minecraft.src.EntityPlayer;
import net.minecraft.src.IInventory;
import net.minecraft.src.ItemStack;

public interface ICraftingHandler {
	void onTakenFromCrafting(EntityPlayer var1, ItemStack var2, IInventory var3);
}
