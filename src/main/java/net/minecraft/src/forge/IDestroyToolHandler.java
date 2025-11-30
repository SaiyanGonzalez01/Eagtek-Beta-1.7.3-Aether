package net.minecraft.src.forge;

import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ItemStack;

public interface IDestroyToolHandler {
	void onDestroyCurrentItem(EntityPlayer var1, ItemStack var2);
}
