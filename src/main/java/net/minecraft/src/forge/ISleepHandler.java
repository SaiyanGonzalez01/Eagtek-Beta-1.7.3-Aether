package net.minecraft.src.forge;

import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EnumStatus;

public interface ISleepHandler {
	EnumStatus sleepInBedAt(EntityPlayer var1, int var2, int var3, int var4);
}
