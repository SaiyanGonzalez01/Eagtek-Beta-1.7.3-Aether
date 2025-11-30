package com.kcx.mods.aether;


import net.mine_diver.aetherapi.api.event.dimension.world.generation.AetherPopulator;
import net.minecraft.src.Random;
import net.minecraft.src.World;
import net.minecraft.src.WorldGenTallGrass;
import net.minecraft.src.mod_AetherModern;

public class AetherTallGrassGeneratorHook implements AetherPopulator {
	public void GenerateAether(World worldObj, Random rand, int x, int z) {
		for(int i = 0; i < 25; ++i) {
			int xx = x + rand.nextInt(16) + 8;
			int yy = rand.nextInt(128);
			int zz = z + rand.nextInt(16) + 8;
			(new AetherWorldGenTallGrass(mod_AetherModern.blockTallGrass.blockID, 1)).generate(worldObj, rand, xx, yy, zz);
		}

	}
}
