package com.kcx.mods.aether;

import net.minecraft.src.Block;
import net.minecraft.src.Random;
import net.minecraft.src.World;
import net.minecraft.src.WorldGenerator;

public class AetherWorldGenTallGrass extends WorldGenerator {
	private int id;
	private int meta;

	public AetherWorldGenTallGrass(int id, int var2) {
		this.id = id;
		this.meta = var2;
	}

	public boolean generate(World world, Random random, int var3, int var4, int var5) {
		boolean var6 = false;

		for(int l = 0; l < 100; ++l) {
			int i1 = var3 + random.nextInt(4) - random.nextInt(4);
			int j1 = var4 + random.nextInt(4) - random.nextInt(4);
			int k1 = var5 + random.nextInt(4) - random.nextInt(4);
			if(world.isAirBlock(i1, j1, k1) && ((BlockAetherTallGrass)Block.blocksList[this.id]).canBlockStay(world, i1, j1, k1)) {
				world.setBlock(i1, j1, k1, this.id);
			}
		}
		return true;
	}
}
