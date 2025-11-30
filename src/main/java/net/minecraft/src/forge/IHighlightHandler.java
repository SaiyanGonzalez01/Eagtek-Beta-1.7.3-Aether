package net.minecraft.src.forge;

import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ItemStack;
import net.minecraft.src.MovingObjectPosition;
import net.minecraft.src.RenderGlobal;

public interface IHighlightHandler {
	boolean onBlockHighlight(RenderGlobal var1, EntityPlayer var2, MovingObjectPosition var3, int var4, ItemStack var5, float var6);
}
