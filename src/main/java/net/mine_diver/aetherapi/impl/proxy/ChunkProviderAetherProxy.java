package net.mine_diver.aetherapi.impl.proxy;

import java.lang.reflect.Field;

import net.mine_diver.aetherapi.api.event.dimension.world.generation.AetherPopulator;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.AetherGenClouds;
import net.minecraft.src.AetherGenFlowers;
import net.minecraft.src.AetherGenLiquids;
import net.minecraft.src.AetherGenMinable;
import net.minecraft.src.AetherGenQuicksoil;
import net.minecraft.src.BiomeGenBase;
import net.minecraft.src.Block;
import net.minecraft.src.BlockSand;
import net.minecraft.src.ChunkProviderAether;
import net.minecraft.src.IChunkProvider;
import net.minecraft.src.Random;
import net.minecraft.src.World;
import net.minecraft.src.WorldGenLakes;
import net.minecraft.src.WorldGenerator;

public class ChunkProviderAetherProxy extends ChunkProviderAether {
	public ChunkProviderAetherProxy(World world, long l) {
		super(world, l);
	}

	public void populate(IChunkProvider ichunkprovider, int i, int j) {
		try {
			this.populateThrows(ichunkprovider, i, j);
		} catch (IllegalAccessException | IllegalArgumentException var5) {
			throw new RuntimeException(var5);
		}
	}

	public void populateThrows(IChunkProvider ichunkprovider, int i, int j) throws IllegalArgumentException, IllegalAccessException {
		BlockSand.fallInstantly = true;
		int k = i * 16;
		int l = j * 16;
		BiomeGenBase biomegenbase = (worldObj).getWorldChunkManager().getBiomeGenAt(k + 16, l + 16);
		random.setSeed((worldObj).getRandomSeed());
		long l1 = random.nextLong() / 2L * 2L + 1L;
		long l2 = random.nextLong() / 2L * 2L + 1L;
		random.setSeed((long)i * l1 + (long)j * l2 ^ (worldObj).getRandomSeed());
		double d = 0.25D;
		int l7;
		int rnd;
		int xSeed;
		if(gumCount < 800) {
			++gumCount;
		} else if(random.nextInt(32) == 0) {
			boolean k4 = false;
			l7 = k + random.nextInt(16) + 8;
			rnd = random.nextInt(64) + 32;
			xSeed = l + random.nextInt(16) + 8;
			k4 = (new AetherGenGumdropProxy()).generate(worldObj, random, l7, rnd, xSeed);
			if(k4) {
				gumCount = 0;
			}
		}

		int var20;
		if(random.nextInt(3) == 0) {
			var20 = k + random.nextInt(16) + 8;
			l7 = random.nextInt(128);
			rnd = l + random.nextInt(16) + 8;
			(new WorldGenLakes(Block.waterStill.blockID)).generate(worldObj, random, var20, l7, rnd);
		}

		for(var20 = 0; var20 < 20; ++var20) {
			l7 = k + random.nextInt(16);
			rnd = random.nextInt(128);
			xSeed = l + random.nextInt(16);
			(new AetherGenMinable(AetherBlocks.Dirt.blockID, 32)).generate(worldObj, random, l7, rnd, xSeed);
		}

		for(var20 = 0; var20 < 2; ++var20) {
			l7 = k + random.nextInt(16) + 8;
			rnd = random.nextInt(128);
			xSeed = l + random.nextInt(16) + 8;
			(new AetherGenFlowers(AetherBlocks.WhiteFlower.blockID)).generate(worldObj, random, l7, rnd, xSeed);
		}

		for(var20 = 0; var20 < 2; ++var20) {
			if(random.nextInt(2) == 0) {
				l7 = k + random.nextInt(16) + 8;
				rnd = random.nextInt(128);
				xSeed = l + random.nextInt(16) + 8;
				(new AetherGenFlowers(AetherBlocks.PurpleFlower.blockID)).generate(worldObj, random, l7, rnd, xSeed);
			}
		}

		for(var20 = 0; var20 < 10; ++var20) {
			l7 = k + random.nextInt(16);
			rnd = random.nextInt(128);
			xSeed = l + random.nextInt(16);
			(new AetherGenMinable(AetherBlocks.Icestone.blockID, 32)).generate(worldObj, random, l7, rnd, xSeed);
		}

		for(var20 = 0; var20 < 20; ++var20) {
			l7 = k + random.nextInt(16);
			rnd = random.nextInt(128);
			xSeed = l + random.nextInt(16);
			(new AetherGenMinable(AetherBlocks.AmbrosiumOre.blockID, 16)).generate(worldObj, random, l7, rnd, xSeed);
		}

		for(var20 = 0; var20 < 15; ++var20) {
			l7 = k + random.nextInt(16);
			rnd = random.nextInt(64);
			xSeed = l + random.nextInt(16);
			(new AetherGenMinable(AetherBlocks.ZaniteOre.blockID, 8)).generate(worldObj, random, l7, rnd, xSeed);
		}

		for(var20 = 0; var20 < 8; ++var20) {
			l7 = k + random.nextInt(16);
			rnd = random.nextInt(32);
			xSeed = l + random.nextInt(16);
			(new AetherGenMinable(AetherBlocks.GravititeOre.blockID, 7)).generate(worldObj, random, l7, rnd, xSeed);
		}

		if(random.nextInt(50) == 0) {
			var20 = k + random.nextInt(16);
			l7 = random.nextInt(32) + 96;
			rnd = l + random.nextInt(16);
			(new AetherGenClouds(AetherBlocks.Aercloud.blockID, 2, 4, false)).generate(worldObj, random, var20, l7, rnd);
		}

		if(random.nextInt(13) == 0) {
			var20 = k + random.nextInt(16);
			l7 = random.nextInt(64) + 32;
			rnd = l + random.nextInt(16);
			(new AetherGenClouds(AetherBlocks.Aercloud.blockID, 1, 8, false)).generate(worldObj, random, var20, l7, rnd);
		}

		if(random.nextInt(7) == 0) {
			var20 = k + random.nextInt(16);
			l7 = random.nextInt(64) + 32;
			rnd = l + random.nextInt(16);
			(new AetherGenClouds(AetherBlocks.Aercloud.blockID, 0, 16, false)).generate(worldObj, random, var20, l7, rnd);
		}

		if(random.nextInt(50) == 0) {
			var20 = k + random.nextInt(16);
			l7 = random.nextInt(32);
			rnd = l + random.nextInt(16);
			(new AetherGenClouds(AetherBlocks.Aercloud.blockID, 0, 64, true)).generate(worldObj, random, var20, l7, rnd);
		}

		for(var20 = 0; var20 < 2; ++var20) {
			l7 = k + random.nextInt(16);
			rnd = 32 + random.nextInt(64);
			xSeed = l + random.nextInt(16);
			(new AetherGenDungeonBronzeProxy(AetherBlocks.LockedDungeonStone.blockID, AetherBlocks.LockedLightDungeonStone.blockID, AetherBlocks.DungeonStone.blockID, AetherBlocks.LightDungeonStone.blockID, AetherBlocks.Holystone.blockID, 2, AetherBlocks.Holystone.blockID, 0, 16, true)).generate(worldObj, random, l7, rnd, xSeed);
		}

		if(random.nextInt(500) == 0) {
			var20 = k + random.nextInt(16);
			l7 = random.nextInt(32) + 64;
			rnd = l + random.nextInt(16);
			(new AetherGenDungeonSilverProxy(AetherBlocks.LockedDungeonStone.blockID, AetherBlocks.LockedLightDungeonStone.blockID, AetherBlocks.DungeonStone.blockID, AetherBlocks.LightDungeonStone.blockID, AetherBlocks.Holystone.blockID, 2, AetherBlocks.Holystone.blockID, 0, AetherBlocks.Pillar.blockID)).generate(worldObj, random, var20, l7, rnd);
		}

		if(random.nextInt(5) == 0) {
			for(var20 = k; var20 < k + 16; ++var20) {
				for(l7 = l; l7 < l + 16; ++l7) {
					for(rnd = 0; rnd < 48; ++rnd) {
						if((worldObj).getBlockId(var20, rnd, l7) == 0 && (worldObj).getBlockId(var20, rnd + 1, l7) == AetherBlocks.Grass.blockID && (worldObj).getBlockId(var20, rnd + 2, l7) == 0) {
							(new AetherGenQuicksoil(AetherBlocks.Quicksoil.blockID)).generate(worldObj, random, var20, rnd, l7);
							rnd = 128;
						}
					}
				}
			}
		}

		d = 0.5D;
		var20 = (int)((this.noiseGenerator8.func_806_a((double)k * d, (double)l * d) / 8.0D + random.nextDouble() * 4.0D + 4.0D) / 3.0D);
		l7 = 0;
		if(random.nextInt(10) == 0) {
			++l7;
		}

		if(biomegenbase == BiomeGenBase.forest) {
			l7 += var20 + 5;
		}

		if(biomegenbase == BiomeGenBase.rainforest) {
			l7 += var20 + 5;
		}

		if(biomegenbase == BiomeGenBase.seasonalForest) {
			l7 += var20 + 2;
		}

		if(biomegenbase == BiomeGenBase.taiga) {
			l7 += var20 + 5;
		}

		if(biomegenbase == BiomeGenBase.desert) {
			l7 -= 20;
		}

		if(biomegenbase == BiomeGenBase.tundra) {
			l7 -= 20;
		}

		if(biomegenbase == BiomeGenBase.plains) {
			l7 -= 20;
		}

		l7 += var20;

		int l21;
		for(rnd = 0; rnd < l7; ++rnd) {
			xSeed = k + random.nextInt(16) + 8;
			l21 = l + random.nextInt(16) + 8;
			WorldGenerator zSeed = biomegenbase.getRandomWorldGenForTrees(random);
			zSeed.func_517_a(1.0D, 1.0D, 1.0D);
			zSeed.generate(worldObj, random, xSeed, (worldObj).getHeightValue(xSeed, l21), l21);
		}

		for(rnd = 0; rnd < 50; ++rnd) {
			xSeed = k + random.nextInt(16) + 8;
			l21 = random.nextInt(random.nextInt(120) + 8);
			int var21 = l + random.nextInt(16) + 8;
			(new AetherGenLiquids(Block.waterMoving.blockID)).generate(worldObj, random, xSeed, l21, var21);
		}

		BlockSand.fallInstantly = false;
		Random var24 = new Random((worldObj).getRandomSeed());
		long var23 = var24.nextLong() / 2L * 2L + 1L;
		long var22 = var24.nextLong() / 2L * 2L + 1L;
		var24.setSeed((long)i * var23 + (long)j * var22 ^ (worldObj).getRandomSeed());
		((AetherPopulator)AetherPopulator.EVENT.getInvoker()).GenerateAether(worldObj, var24, i << 4, j << 4);
	}
}
