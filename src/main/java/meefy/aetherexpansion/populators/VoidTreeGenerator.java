package meefy.aetherexpansion.populators;


import net.mine_diver.aetherapi.api.event.dimension.world.generation.AetherPopulator;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.Random;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;

public class VoidTreeGenerator implements AetherPopulator {
	public void GenerateAether(World world, Random random, int i, int j) {
		byte min = 60;
		byte max = 100;
		int yLevel = (new Random()).nextInt(max - min + 1) + min;
		int poo = random.nextInt(300);
		if(poo == 1) {
			int tree;
			int logX;
			int logY;
			for(tree = 0; tree < 15; ++tree) {
				for(logX = 0; logX < 11; ++logX) {
					for(logY = 0; logY < 11; ++logY) {
						if(world.getBlockId(i + logX, yLevel - 5 + tree, j + logY) != 0) {
							return;
						}
					}
				}
			}

			for(tree = 0; tree < 9; ++tree) {
				for(logX = 0; logX < 9; ++logX) {
					world.setBlockWithNotify(i + tree, yLevel, j + logX, AetherBlocks.Grass.blockID);
				}
			}

			for(tree = 0; tree < 7; ++tree) {
				for(logX = 0; logX < 7; ++logX) {
					world.setBlockWithNotify(i + tree + 1, yLevel - 1, j + logX + 1, AetherBlocks.Holystone.blockID);
				}
			}

			for(tree = 0; tree < 5; ++tree) {
				for(logX = 0; logX < 5; ++logX) {
					world.setBlockWithNotify(i + tree + 2, yLevel - 2, j + logX + 2, AetherBlocks.Holystone.blockID);
				}
			}

			for(tree = 0; tree < 3; ++tree) {
				for(logX = 0; logX < 3; ++logX) {
					world.setBlockWithNotify(i + tree + 3, yLevel - 3, j + logX + 3, AetherBlocks.Holystone.blockID);
				}
			}

			world.setBlockWithNotify(i + 4, yLevel - 4, j + 4, AetherBlocks.Holystone.blockID);

			for(tree = 0; tree < 6; ++tree) {
				logX = i + 4;
				logY = yLevel + 1 + tree;
				int logZ = j + 4;
				int leave;
				int leave2;
				if(tree == 3) {
					for(leave = 0; leave < 3; ++leave) {
						for(leave2 = 0; leave2 < 3; ++leave2) {
							world.setBlockWithNotify(logX + leave, logY, logZ + leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX - leave, logY, logZ + leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX + leave, logY, logZ - leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX - leave, logY, logZ - leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
						}
					}
				}

				if(tree == 5) {
					leave = 0;

					while(true) {
						if(leave >= 4) {
							world.setBlockWithNotify(logX + 3, logY, logZ + 3, 0);
							world.setBlockWithNotify(logX + 3, logY, logZ + 2, 0);
							world.setBlockWithNotify(logX + 2, logY, logZ + 3, 0);
							world.setBlockWithNotify(logX - 3, logY, logZ - 3, 0);
							world.setBlockWithNotify(logX - 3, logY, logZ - 2, 0);
							world.setBlockWithNotify(logX - 2, logY, logZ - 3, 0);
							world.setBlockWithNotify(logX - 3, logY, logZ + 3, 0);
							world.setBlockWithNotify(logX - 3, logY, logZ + 2, 0);
							world.setBlockWithNotify(logX - 2, logY, logZ + 3, 0);
							world.setBlockWithNotify(logX + 3, logY, logZ - 3, 0);
							world.setBlockWithNotify(logX + 3, logY, logZ - 2, 0);
							world.setBlockWithNotify(logX + 2, logY, logZ - 3, 0);
							break;
						}

						for(leave2 = 0; leave2 < 4; ++leave2) {
							world.setBlockWithNotify(logX + leave, logY, logZ + leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX - leave, logY, logZ + leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX + leave, logY, logZ - leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX - leave, logY, logZ - leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
						}

						++leave;
					}
				}

				if(tree == 1) {
					for(leave = 0; leave < 2; ++leave) {
						for(leave2 = 0; leave2 < 2; ++leave2) {
							world.setBlockWithNotify(logX + leave, logY, logZ + leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX - leave, logY, logZ + leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX + leave, logY, logZ - leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX - leave, logY, logZ - leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
						}
					}
				}

				world.setBlockAndMetadataWithNotify(logX, logY, logZ, mod_AetherExpansion.blockVoidWood.blockID, 0);
				if(tree == 5) {
					for(leave = 0; leave < 2; ++leave) {
						for(leave2 = 0; leave2 < 2; ++leave2) {
							world.setBlockWithNotify(logX + leave, logY + 1, logZ + leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX - leave, logY + 1, logZ + leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX + leave, logY + 1, logZ - leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
							world.setBlockWithNotify(logX - leave, logY + 1, logZ - leave2, mod_AetherExpansion.blockVoidLeaves.blockID);
						}

						world.setBlockWithNotify(logX, logY + 2, logZ, mod_AetherExpansion.blockVoidLeaves.blockID);
					}
				}
			}
		}

	}
}
