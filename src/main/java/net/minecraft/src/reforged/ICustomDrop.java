package net.minecraft.src.reforged;


import net.minecraft.src.Block;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Random;

public interface ICustomDrop {
	int getIdDropped(Block var1, int var2, Random var3, ItemStack var4);

	int getDamageDropped(Block var1, int var2, ItemStack var3);

	int getQuantityDropped(Block var1, int var2, Random var3, ItemStack var4);
}
