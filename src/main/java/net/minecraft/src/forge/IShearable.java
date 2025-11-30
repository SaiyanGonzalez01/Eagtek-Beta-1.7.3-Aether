package net.minecraft.src.forge;

import java.util.ArrayList;
import net.minecraft.src.ItemStack;
import net.minecraft.src.World;

public interface IShearable {
	boolean isShearable(ItemStack var1, World var2, int var3, int var4, int var5);

	ArrayList<ItemStack> onSheared(ItemStack var1, World var2, int var3, int var4, int var5);
}
