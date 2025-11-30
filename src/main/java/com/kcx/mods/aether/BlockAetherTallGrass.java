package com.kcx.mods.aether;

import net.minecraft.src.AetherBlocks;
import net.minecraft.src.BlockFlower;
import net.minecraft.src.ColorizerGrass;
import net.minecraft.src.IBlockAccess;
import net.minecraft.src.Item;
import net.minecraft.src.Random;
import net.minecraft.src.World;
import net.minecraft.src.mod_Aether;

public class BlockAetherTallGrass extends BlockFlower {
	public BlockAetherTallGrass(int i, int j) {
		super(i, j);
		float f = 0.4F;
		this.setBlockBounds(0.5F - f, 0.0F, 0.5F - f, 0.5F + f, 0.8F, 0.5F + f);
	}

	public int getBlockTextureFromSideAndMetadata(int i, int j) {
		return this.blockIndexInTexture;
	}

	@Override
	public int idDropped(int i, Random random) {
		return random.nextInt(8) == 0 ? Item.seeds.shiftedIndex : -1;
	}
	
	@Override
	protected boolean canThisPlantGrowOnThisBlockID(int var1) {
		return var1 == AetherBlocks.Grass.blockID;
	}
	
	@Override
	public boolean canBlockStay(World var1, int var2, int var3, int var4) {
		return (var1.getFullBlockLightValue(var2, var3, var4) >= 2 || var1.canBlockSeeTheSky(var2, var3, var4)) && this.canThisPlantGrowOnThisBlockID(var1.getBlockId(var2, var3 - 1, var4));
	}
}