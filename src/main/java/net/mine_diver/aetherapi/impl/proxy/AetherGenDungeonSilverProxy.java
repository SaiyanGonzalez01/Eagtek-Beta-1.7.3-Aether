package net.mine_diver.aetherapi.impl.proxy;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import net.mine_diver.aetherapi.api.event.dimension.world.generation.dungeon.DungeonLoot;
import net.mine_diver.aetherapi.api.util.LootType;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.AetherGenClouds;
import net.minecraft.src.AetherGenDungeonSilver;
import net.minecraft.src.Block;
import net.minecraft.src.EntityValkyrie;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Random;
import net.minecraft.src.TileEntityChest;
import net.minecraft.src.World;

public class AetherGenDungeonSilverProxy extends AetherGenDungeonSilver {
	public AetherGenDungeonSilverProxy(int i, int j, int k, int l, int i1, int j1, int k1, int l1, int i2) {
		super(i, j, k, l, i1, j1, k1, l1, i2);
	}

	public boolean generate(World world, Random random, int i, int j, int k) {
		try {
			return this.generateThrows(world, random, i, j, k);
		} catch (IllegalArgumentException | InvocationTargetException | IllegalAccessException var7) {
			throw new RuntimeException(var7);
		}
	}

	public boolean generateThrows(World world, Random random, int i, int j, int k) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		this.replaceAir = true;
		if(!this.isBoxEmpty(world, i, j, k, 55, 20, 30)) {
			return false;
		} else {
			int j2;
			int i3;
			int entityvalkyrie;
			int i7;
			if(world.getBlockId(i, j - 5, k) == 0 || world.getBlockId(i + 55, j - 5, k) == 0 || world.getBlockId(i, j - 5, k + 30) == 0 || world.getBlockId(i + 55, j - 5, k + 30) == 0) {
				for(j2 = 0; j2 < 100; ++j2) {
					i3 = i - 11 + random.nextInt(77);
					entityvalkyrie = j - 7;
					i7 = k - 10 + random.nextInt(50);
					(new AetherGenClouds(AetherBlocks.Aercloud.blockID, 0, 10, false)).generate(world, random, i3, entityvalkyrie, i7);
				}
			}

			this.replaceSolid = true;
			this.setBlocks(baseID2, baseID1, 30);
			this.setMetadata(baseMeta2, baseMeta1);
			this.addSolidBox(world, random, i, j - 5, k, 55, 5, 30);

			for(j2 = i; j2 < i + 55; j2 += 4) {
				addColumn(world, random, Integer.valueOf(j2), Integer.valueOf(j), Integer.valueOf(k), Integer.valueOf(14));
				addColumn(world, random, Integer.valueOf(j2), Integer.valueOf(j), Integer.valueOf(k + 27), Integer.valueOf(14));
			}

			for(j2 = k; j2 < k + 12; j2 += 4) {
				addColumn(world, random, Integer.valueOf(i), Integer.valueOf(j), Integer.valueOf(j2), Integer.valueOf(14));
				addColumn(world, random, Integer.valueOf(i + 52), Integer.valueOf(j), Integer.valueOf(j2), Integer.valueOf(14));
			}

			for(j2 = k + 19; j2 < k + 30; j2 += 4) {
				addColumn(world, random, Integer.valueOf(i), Integer.valueOf(j), Integer.valueOf(j2), Integer.valueOf(14));
				addColumn(world, random, Integer.valueOf(i + 52), Integer.valueOf(j), Integer.valueOf(j2), Integer.valueOf(14));
			}

			this.setBlocks(lockedBlockID1, lockedBlockID2, 20);
			this.setMetadata(1, 1);
			this.addHollowBox(world, random, i + 4, j - 1, k + 4, 47, 16, 22);
			this.addPlaneX(world, random, i + 11, j, k + 5, 15, 20);
			this.addPlaneX(world, random, i + 18, j, k + 5, 15, 20);
			this.addPlaneX(world, random, i + 25, j, k + 5, 15, 20);
			this.addPlaneZ(world, random, i + 5, j, k + 11, 20, 15);
			this.addPlaneZ(world, random, i + 5, j, k + 18, 20, 15);
			this.setBlocks(lockedBlockID1, AetherBlocks.Trap.blockID, 15);
			this.setMetadata(1, 1);
			this.addPlaneY(world, random, i + 5, j + 4, k + 5, 20, 20);
			this.addPlaneY(world, random, i + 5, j + 9, k + 5, 20, 20);

			for(j2 = j; j2 < j + 2; ++j2) {
				for(i3 = k + 14; i3 < k + 16; ++i3) {
					world.setBlock(i + 4, j2, i3, 0);
				}
			}

			this.setBlocks(0, 0, 1);
			this.addSolidBox(world, random, i, j - 4, k + 14, 1, 4, 2);
			this.addSolidBox(world, random, i + 1, j - 3, k + 14, 1, 3, 2);
			this.addSolidBox(world, random, i + 2, j - 2, k + 14, 1, 2, 2);
			this.addSolidBox(world, random, i + 3, j - 1, k + 14, 1, 1, 2);
			this.setBlocks(lockedBlockID1, lockedBlockID2, 20);
			this.setMetadata(1, 1);

			for(j2 = 0; j2 < 7; ++j2) {
				this.addPlaneY(world, random, i - 1, j + 15 + j2, k - 1 + 2 * j2, 57, 32 - 4 * j2);
			}

			j2 = random.nextInt(3);
			addStaircase(world, random, Integer.valueOf(i + 19), Integer.valueOf(j), Integer.valueOf(k + 5 + j2 * 7), Integer.valueOf(10));
			rooms[2][0][j2] = 2;
			rooms[2][1][j2] = 2;
			rooms[2][2][j2] = 1;
			i3 = i + 25;

			for(entityvalkyrie = j; entityvalkyrie < j + 2; ++entityvalkyrie) {
				for(i7 = k + 7 + 7 * j2; i7 < k + 9 + 7 * j2; ++i7) {
					world.setBlock(i3, entityvalkyrie, i7, 0);
				}
			}

			j2 = random.nextInt(3);
			addStaircase(world, random, Integer.valueOf(i + 12), Integer.valueOf(j), Integer.valueOf(k + 5 + j2 * 7), Integer.valueOf(5));
			rooms[1][0][j2] = 1;
			rooms[1][1][j2] = 1;
			j2 = random.nextInt(3);
			addStaircase(world, random, Integer.valueOf(i + 5), Integer.valueOf(j + 5), Integer.valueOf(k + 5 + j2 * 7), Integer.valueOf(5));
			rooms[0][0][j2] = 1;
			rooms[0][1][j2] = 1;

			int j8;
			for(entityvalkyrie = 0; entityvalkyrie < 3; ++entityvalkyrie) {
				for(i7 = 0; i7 < 3; ++i7) {
					label300:
					for(int tileentitychest = 0; tileentitychest < 3; ++tileentitychest) {
						j8 = rooms[entityvalkyrie][i7][tileentitychest];
						int itemstack;
						int i10;
						int k10;
						if(entityvalkyrie + 1 < 3 && (j8 == 0 || j8 == 1 || random.nextBoolean()) && j8 != 2) {
							itemstack = rooms[entityvalkyrie + 1][i7][tileentitychest];
							if(itemstack != 2 && (itemstack != 1 || j8 != 1)) {
								rooms[entityvalkyrie][i7][tileentitychest] = 3;
								j8 = 3;
								i3 = i + 11 + 7 * entityvalkyrie;

								for(i10 = j + 5 * i7; i10 < j + 2 + 5 * i7; ++i10) {
									for(k10 = k + 7 + 7 * tileentitychest; k10 < k + 9 + 7 * tileentitychest; ++k10) {
										world.setBlock(i3, i10, k10, 0);
									}
								}
							}
						}

						if(entityvalkyrie - 1 > 0 && (j8 == 0 || j8 == 1 || random.nextBoolean()) && j8 != 2) {
							itemstack = rooms[entityvalkyrie - 1][i7][tileentitychest];
							if(itemstack != 2 && (itemstack != 1 || j8 != 1)) {
								rooms[entityvalkyrie][i7][tileentitychest] = 4;
								j8 = 4;
								i3 = i + 4 + 7 * entityvalkyrie;

								for(i10 = j + 5 * i7; i10 < j + 2 + 5 * i7; ++i10) {
									for(k10 = k + 7 + 7 * tileentitychest; k10 < k + 9 + 7 * tileentitychest; ++k10) {
										world.setBlock(i3, i10, k10, 0);
									}
								}
							}
						}

						if(tileentitychest + 1 < 3 && (j8 == 0 || j8 == 1 || random.nextBoolean()) && j8 != 2) {
							itemstack = rooms[entityvalkyrie][i7][tileentitychest + 1];
							if(itemstack != 2 && (itemstack != 1 || j8 != 1)) {
								rooms[entityvalkyrie][i7][tileentitychest] = 5;
								j8 = 5;
								i10 = k + 11 + 7 * tileentitychest;

								for(k10 = j + 5 * i7; k10 < j + 2 + 5 * i7; ++k10) {
									for(i3 = i + 7 + 7 * entityvalkyrie; i3 < i + 9 + 7 * entityvalkyrie; ++i3) {
										world.setBlock(i3, k10, i10, 0);
									}
								}
							}
						}

						if(tileentitychest - 1 > 0 && (j8 == 0 || j8 == 1 || random.nextBoolean()) && j8 != 2) {
							itemstack = rooms[entityvalkyrie][i7][tileentitychest - 1];
							if(itemstack != 2 && (itemstack != 1 || j8 != 1)) {
								rooms[entityvalkyrie][i7][tileentitychest] = 6;
								j8 = 6;
								i10 = k + 4 + 7 * tileentitychest;

								for(k10 = j + 5 * i7; k10 < j + 2 + 5 * i7; ++k10) {
									for(i3 = i + 7 + 7 * entityvalkyrie; i3 < i + 9 + 7 * entityvalkyrie; ++i3) {
										world.setBlock(i3, k10, i10, 0);
									}
								}
							}
						}

						itemstack = random.nextInt(3);
						if(j8 >= 3) {
							switch(itemstack) {
							case 0:
								world.setBlockAndMetadata(i + 7 + entityvalkyrie * 7, j - 1 + i7 * 5, k + 7 + tileentitychest * 7, AetherBlocks.Trap.blockID, 1);
								break;
							case 1:
								this.addPlaneY(world, random, i + 7 + 7 * entityvalkyrie, j + 5 * i7, k + 7 + 7 * tileentitychest, 2, 2);
								i10 = i + 7 + 7 * entityvalkyrie + random.nextInt(2);
								k10 = k + 7 + 7 * tileentitychest + random.nextInt(2);
								if(world.getBlockId(i10, j + 5 * i7 + 1, k10) != 0) {
									break;
								}

								world.setBlockWithNotify(i10, j + 5 * i7 + 1, k10, Block.chest.blockID);
								TileEntityChest tileentitychest1 = (TileEntityChest)world.getBlockTileEntity(i10, j + 5 * i7 + 1, k10);
								int j10 = 0;

								while(true) {
									if(j10 >= LootType.SILVER_NORMAL.getGuaranteedLootPerChest() + random.nextInt(LootType.SILVER_NORMAL.getMaximumLootPerChest() - LootType.SILVER_NORMAL.getGuaranteedLootPerChest())) {
										continue label300;
									}

									ItemStack itemstack1 = this.getNormalLoot(random);
									tileentitychest1.setInventorySlotContents(random.nextInt(tileentitychest1.getSizeInventory()), itemstack1);
									++j10;
								}
							case 2:
								this.addPlaneY(world, random, i + 7 + 7 * entityvalkyrie, j + 5 * i7, k + 7 + 7 * tileentitychest, 2, 2);
								world.setBlockWithNotify(i + 7 + 7 * entityvalkyrie + random.nextInt(2), j + 5 * i7 + 1, k + 7 + 7 * tileentitychest + random.nextInt(2), AetherBlocks.ChestMimic.blockID);
								world.setBlockWithNotify(i + 7 + 7 * entityvalkyrie + random.nextInt(2), j + 5 * i7 + 1, k + 7 + 7 * tileentitychest + random.nextInt(2), AetherBlocks.ChestMimic.blockID);
							}
						}
					}
				}
			}

			for(i3 = 0; i3 < 24; ++i3) {
				for(entityvalkyrie = 0; entityvalkyrie < 20; ++entityvalkyrie) {
					i7 = (int)(Math.sqrt((double)(i3 * i3 + (entityvalkyrie - 7) * (entityvalkyrie - 7))) + Math.sqrt((double)(i3 * i3 + (entityvalkyrie - 12) * (entityvalkyrie - 12))));
					if(i7 == 21) {
						world.setBlockAndMetadata(i + 26 + i3, j, k + 5 + entityvalkyrie, lockedBlockID2, 1);
					} else if(i7 > 21) {
						world.setBlockAndMetadata(i + 26 + i3, j, k + 5 + entityvalkyrie, lockedBlockID1, 1);
					}
				}
			}

			this.setBlocks(lockedBlockID1, lockedBlockID1, 1);
			this.setMetadata(1, 1);
			this.addPlaneY(world, random, i + 44, j + 1, k + 11, 6, 8);
			this.addSolidBox(world, random, i + 46, j + 2, k + 13, 4, 2, 4);
			this.addLineX(world, random, i + 46, j + 4, k + 13, 4);
			this.addLineX(world, random, i + 46, j + 4, k + 16, 4);
			this.addPlaneX(world, random, i + 49, j + 4, k + 13, 4, 4);
			this.setBlocks(Block.cloth.blockID, Block.cloth.blockID, 1);
			this.setMetadata(11, 11);
			this.addPlaneY(world, random, i + 47, j + 3, k + 14, 2, 2);

			for(i3 = 0; i3 < 2; ++i3) {
				for(entityvalkyrie = 0; entityvalkyrie < 2; ++entityvalkyrie) {
					world.setBlock(i + 44 + i3 * 5, j + 2, k + 11 + entityvalkyrie * 7, AetherBlocks.AmbrosiumTorch.blockID);
				}
			}

			this.setBlocks(Block.waterStill.blockID, Block.waterStill.blockID, 1);
			this.setMetadata(0, 0);
			this.addPlaneY(world, random, i + 35, j + 1, k + 5, 6, 3);
			this.addPlaneY(world, random, i + 35, j + 1, k + 22, 6, 3);
			this.setBlocks(lockedBlockID1, lockedBlockID1, 1);
			this.setMetadata(1, 1);
			this.addLineZ(world, random, i + 34, j + 1, k + 5, 2);
			this.addLineZ(world, random, i + 41, j + 1, k + 5, 2);
			this.addLineX(world, random, i + 36, j + 1, k + 8, 4);
			world.setBlockAndMetadata(i + 35, j + 1, k + 7, lockedBlockID1, 1);
			world.setBlockAndMetadata(i + 40, j + 1, k + 7, lockedBlockID1, 1);
			this.addLineZ(world, random, i + 34, j + 1, k + 23, 2);
			this.addLineZ(world, random, i + 41, j + 1, k + 23, 2);
			this.addLineX(world, random, i + 36, j + 1, k + 21, 4);
			world.setBlockAndMetadata(i + 35, j + 1, k + 22, lockedBlockID1, 1);
			world.setBlockAndMetadata(i + 40, j + 1, k + 22, lockedBlockID1, 1);

			for(i3 = i + 36; i3 < i + 40; i3 += 3) {
				for(entityvalkyrie = k + 8; entityvalkyrie < k + 22; entityvalkyrie += 13) {
					world.setBlock(i3, j + 2, entityvalkyrie, AetherBlocks.AmbrosiumTorch.blockID);
				}
			}

			addChandelier(world, Integer.valueOf(i + 28), Integer.valueOf(j), Integer.valueOf(k + 10), Integer.valueOf(8));
			addChandelier(world, Integer.valueOf(i + 43), Integer.valueOf(j), Integer.valueOf(k + 10), Integer.valueOf(8));
			addChandelier(world, Integer.valueOf(i + 43), Integer.valueOf(j), Integer.valueOf(k + 19), Integer.valueOf(8));
			addChandelier(world, Integer.valueOf(i + 28), Integer.valueOf(j), Integer.valueOf(k + 19), Integer.valueOf(8));
			addSapling(world, random, Integer.valueOf(i + 45), Integer.valueOf(j + 1), Integer.valueOf(k + 6));
			addSapling(world, random, Integer.valueOf(i + 45), Integer.valueOf(j + 1), Integer.valueOf(k + 21));
			EntityValkyrie var19 = new EntityValkyrie(world, (double)i + 40.0D, (double)j + 1.5D, (double)k + 15.0D, true);
			var19.setPosition((double)(i + 40), (double)(j + 2), (double)(k + 15));
			var19.setDungeon(i + 26, j, k + 5);
			world.entityJoinedWorld(var19);
			this.setBlocks(lockedBlockID1, lockedBlockID1, 1);
			this.setMetadata(1, 1);
			this.addHollowBox(world, random, i + 41, j - 2, k + 13, 4, 4, 4);
			i3 = i + 42 + random.nextInt(2);
			i7 = k + 14 + random.nextInt(2);
			world.setBlock(i3, j - 1, i7, AetherBlocks.TreasureChest.blockID);
			TileEntityChest var18 = (TileEntityChest)world.getBlockTileEntity(i3, j - 1, i7);

			for(j8 = 0; j8 < LootType.SILVER.getGuaranteedLootPerChest() + random.nextInt(LootType.SILVER.getMaximumLootPerChest() - LootType.SILVER.getGuaranteedLootPerChest()); ++j8) {
				ItemStack var20 = this.getSilverLoot(random);
				var18.setInventorySlotContents(random.nextInt(var18.getSizeInventory()), var20);
			}

			world.setBlockMetadata(i3, j - 1, i7, 2);
			return true;
		}
	}

	public ItemStack getNormalLootThrows(Random random) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		return ((DungeonLoot)DungeonLoot.EVENT.getInvoker()).getLoot(super.getNormalLoot(random), LootType.SILVER_NORMAL, random);
	}

	public ItemStack getSilverLootThrows(Random random) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		return ((DungeonLoot)DungeonLoot.EVENT.getInvoker()).getLoot(super.getSilverLoot(random), LootType.SILVER, random);
	}
}
