package net.minecraft.src.forge;

import net.minecraft.src.ItemStack;
import net.minecraft.src.World;

public interface IBucketHandler {
	ItemStack fillCustomBucket(World var1, int var2, int var3, int var4);
}
