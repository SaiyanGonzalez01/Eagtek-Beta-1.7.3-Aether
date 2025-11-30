package net.mine_diver.aetherapi.impl.proxy;


import net.minecraft.src.AetherBlocks;
import net.minecraft.src.AetherGenGoldenOak;
import net.minecraft.src.AetherGenGumdrop;
import net.minecraft.src.AetherGenGumdropCaves;
import net.minecraft.src.Block;
import net.minecraft.src.MathHelper;
import net.minecraft.src.World;
import net.minecraft.src.WorldGenFlowers;
import net.minecraft.src.WorldGenLakes;
import net.minecraft.src.Random;

public class AetherGenGumdropProxy extends AetherGenGumdrop {
	public boolean func_100009_a(World world, Random random, int i, int j, int k, int l) {
		if(j - l <= 0) {
			j = l + 1;
		}

		if(j + l >= 116) {
			j = 116 - l - 1;
		}

		int i1 = 0;
		int j1 = MathHelper.floor_double((double)l * 0.875D);

		int j2;
		int f1;
		for(int f = -j1; f <= j1; ++f) {
			for(j2 = l; j2 >= -j1; --j2) {
				for(f1 = -j1; f1 <= j1; ++f1) {
					if(!AetherBlocks.isGood(world.getBlockId(f + i, j2 + j, f1 + k), world.getBlockMetadata(f + i, j2 + j, f1 + k))) {
						++i1;
						if(i1 > l / 2) {
							return false;
						}
					}
				}
			}
		}

		float var18 = 0.8F;

		int l3;
		int j4;
		int i5;
		int l5;
		int j6;
		for(j2 = -l; j2 <= l; ++j2) {
			for(f1 = l; f1 >= -l; --f1) {
				for(l3 = -l; l3 <= l; ++l3) {
					j4 = MathHelper.floor_double((double)j2 * (1.0D + (double)f1 / ((double)l * 10.0D)) / (double)var18);
					i5 = f1;
					if((double)f1 > (double)l * 0.625D) {
						i5 = MathHelper.floor_double((double)f1 * 1.375D);
						i5 -= MathHelper.floor_double((double)l * 0.25D);
					} else if((double)f1 < (double)l * -0.625D) {
						i5 = MathHelper.floor_double((double)f1 * (double)1.35F);
						i5 += MathHelper.floor_double((double)l * 0.25D);
					}

					l5 = MathHelper.floor_double((double)l3 * (1.0D + (double)f1 / ((double)l * 10.0D)) / (double)var18);
					if(Math.sqrt((double)(j4 * j4 + i5 * i5 + l5 * l5)) <= (double)l) {
						if(AetherBlocks.isGood(world.getBlockId(j2 + i, f1 + j + 1, l3 + k), world.getBlockMetadata(j2 + i, f1 + j + 1, l3 + k)) && (double)f1 > (double)MathHelper.floor_double((double)l / 5.0D)) {
							world.setBlock(j2 + i, f1 + j, l3 + k, AetherBlocks.Grass.blockID);
							world.setBlock(j2 + i, f1 + j - 1, l3 + k, AetherBlocks.Dirt.blockID);
							world.setBlock(j2 + i, f1 + j - (1 + random.nextInt(2)), l3 + k, AetherBlocks.Dirt.blockID);
							if(f1 >= l / 2) {
								j6 = random.nextInt(48);
								if(j6 < 2) {
									(new AetherGenGoldenOak()).generate(world, random, j2 + i, f1 + j + 1, l3 + k);
								} else if(j6 == 3) {
									if(random.nextInt(2) == 0) {
										(new WorldGenLakes(Block.waterStill.blockID)).generate(world, random, j2 + i + random.nextInt(3) - random.nextInt(3), f1 + j, l3 + k + random.nextInt(3) - random.nextInt(3));
									}
								} else if(j6 == 4) {
									if(random.nextInt(2) == 0) {
										(new WorldGenFlowers(Block.plantYellow.blockID)).generate(world, random, j2 + i + random.nextInt(3) - random.nextInt(3), f1 + j + 1, l3 + k + random.nextInt(3) - random.nextInt(3));
									} else {
										(new WorldGenFlowers(Block.plantRed.blockID)).generate(world, random, j2 + i + random.nextInt(3) - random.nextInt(3), f1 + j + 1, l3 + k + random.nextInt(3) - random.nextInt(3));
									}
								}
							}
						} else if(AetherBlocks.isGood(world.getBlockId(j2 + i, f1 + j, l3 + k), world.getBlockMetadata(j2 + i, f1 + j, l3 + k))) {
							world.setBlockAndMetadata(j2 + i, f1 + j, l3 + k, AetherBlocks.Holystone.blockID, 0);
						}
					}
				}
			}
		}

		j2 = 8 + random.nextInt(5);
		float var19 = 0.01745329F;

		for(l3 = 0; l3 < j2; ++l3) {
			float var20 = random.nextFloat() * 360.0F;
			float var21 = (random.nextFloat() * (2.0F / 16.0F) + 0.7F) * (float)l;
			l5 = i + MathHelper.floor_double(Math.cos((double)(var19 * var20)) * (double)var21);
			j6 = j - MathHelper.floor_double((double)l * (double)random.nextFloat() * 0.3D);
			int i6 = k + MathHelper.floor_double(-Math.sin((double)(var19 * var20)) * (double)var21);
			this.func_100008_b(world, random, l5, j6, i6, MathHelper.floor_double((double)l / 3.0D), true);
		}

		(new AetherGenDungeonProxy()).generate(world, random, i, j, k, j1);
		l3 = MathHelper.floor_double((double)l * 0.75D);

		for(j4 = 0; j4 < l3; ++j4) {
			i5 = i + random.nextInt(l) - random.nextInt(l);
			l5 = j + random.nextInt(l) - random.nextInt(l);
			j6 = k + random.nextInt(l) - random.nextInt(l);
			(new AetherGenGumdropCaves(0, 24 + l3 / 3)).generate(world, random, i5, l5, j6);
		}

		return true;
	}
}
