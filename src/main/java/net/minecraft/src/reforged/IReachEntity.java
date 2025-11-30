package net.minecraft.src.reforged;

import net.minecraft.src.ItemStack;

public interface IReachEntity {
	boolean reachEntityItemMatches(ItemStack var1);

	float getReachEntity(ItemStack var1);
}
