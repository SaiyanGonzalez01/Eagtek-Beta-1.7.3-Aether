package net.minecraft.src.forge;

import net.minecraft.src.World;

public interface IBlockSecondaryProperties {
	boolean isBlockNormalCube(World var1, int var2, int var3, int var4);

	boolean isBlockReplaceable(World var1, int var2, int var3, int var4);

	boolean isBlockBurning(World var1, int var2, int var3, int var4);

	boolean isAirBlock(World var1, int var2, int var3, int var4);
}
