package net.mine_diver.aetherapi.impl.proxy;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import net.mine_diver.aetherapi.api.event.dimension.world.generation.dungeon.DungeonLoot;
import net.mine_diver.aetherapi.api.util.LootType;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.AetherGenDungeon;
import net.minecraft.src.Block;
import net.minecraft.src.EntityFireMonster;
import net.minecraft.src.ItemStack;
import net.minecraft.src.TileEntityChest;
import net.minecraft.src.World;
import net.minecraft.src.Random;

public class AetherGenDungeonProxy extends AetherGenDungeon {
	public boolean generate(World world, Random random, int x, int y, int z, int r) {
		try {
			return this.generateThrows(world, random, x, y, z, r);
		} catch (IllegalArgumentException | InvocationTargetException | IllegalAccessException var8) {
			throw new RuntimeException(var8);
		}
	}

	public boolean generateThrows(World world, Random random, int x, int y, int z, int r) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		r = (int)Math.floor((double)r * 0.8D);
		int wid = (int)Math.sqrt((double)(r * r / 2));

		int direction;
		int i;
		int j;
		for(direction = 4; direction > -5; --direction) {
			i = wid;
			if(direction >= 3 || direction <= -3) {
				i = wid - 1;
			}

			if(direction == 4 || direction == -4) {
				--i;
			}

			for(int boss = -i; boss <= i; ++boss) {
				for(j = -i; j <= i; ++j) {
					if(direction == 4) {
						setBlock(world, random, Integer.valueOf(x + boss), Integer.valueOf(y + direction), Integer.valueOf(z + j), walls(), Integer.valueOf(2), ceilings(), Integer.valueOf(2), Integer.valueOf(10));
					} else if(direction > -4) {
						if(boss != i && -boss != i && j != i && -j != i) {
							world.setBlock(x + boss, y + direction, z + j, 0);
							if(direction == -2 && (boss == i - 1 || -boss == i - 1 || j == i - 1 || -j == i - 1) && (boss % 3 == 0 || j % 3 == 0)) {
								world.setBlock(x + boss, y + direction + 2, z + j, torches());
							}
						} else {

							setBlock(world, random, Integer.valueOf(x + boss), Integer.valueOf(y + direction), Integer.valueOf(z + j), walls(), Integer.valueOf(2), ceilings(), Integer.valueOf(2), Integer.valueOf(10));
						}
					} else {
						setBlock(world, random, Integer.valueOf(x + boss), Integer.valueOf(y + direction), Integer.valueOf(z + j), walls(), Integer.valueOf(2), ceilings(), 2, 10);
						if((boss == i - 2 || -boss == i - 2) && (j == i - 2 || -j == i - 2)) {
							world.setBlock(x + boss, y + direction + 1, z + j, Block.netherrack.blockID);
							world.setBlock(x + boss, y + direction + 2, z + j, Block.fire.blockID);
						}
					}
				}
			}
		}

		direction = random.nextInt(4);

		for(i = wid; i < wid + 32; ++i) {
			boolean var18 = false;

			for(j = -3; j < 2; ++j) {
				for(int k = -3; k < 4; ++k) {
					int a;
					int b;
					if(direction / 2 == 0) {
						a = i;
						b = k;
					} else {
						a = k;
						b = i;
					}

					if(direction % 2 == 0) {
						a = -a;
						b = -b;
					}

					if(!AetherBlocks.isGood(world.getBlockId(x + a, y + j, z + b), world.getBlockMetadata(x + a, y + j, z + b))) {
						var18 = true;
						if(j == -3) {
							setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), Integer.valueOf(AetherBlocks.Holystone.blockID), Integer.valueOf(0), Integer.valueOf(AetherBlocks.Holystone.blockID), Integer.valueOf(2), Integer.valueOf(5));
						} else if(j < 1) {
							if(i == wid) {
								if(k < 2 && k > -2 && j < 0) {
									world.setBlock(x + a, y + j, z + b, doors());
								} else {
									setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), walls(), Integer.valueOf(2), ceilings(), Integer.valueOf(2), Integer.valueOf(10));
								}
							} else if(k != 3 && k != -3) {
								world.setBlock(x + a, y + j, z + b, 0);
								if(j == -1 && (k == 2 || k == -2) && (i - wid - 2) % 3 == 0) {
									world.setBlock(x + a, y + j, z + b, torches());
								}
							} else {
								setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), Integer.valueOf(AetherBlocks.Holystone.blockID), Integer.valueOf(0), Integer.valueOf(AetherBlocks.Holystone.blockID), Integer.valueOf(2), Integer.valueOf(5));
							}
						} else if(i == wid) {
							setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), walls(), Integer.valueOf(2), ceilings(), Integer.valueOf(2), Integer.valueOf(5));
						} else {
							setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), Integer.valueOf(AetherBlocks.Holystone.blockID), Integer.valueOf(0), Integer.valueOf(AetherBlocks.Holystone.blockID), Integer.valueOf(2), Integer.valueOf(5));
						}
					}

					a = -a;
					b = -b;
					if(i < wid + 6) {
						if(j == -3) {
							setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), walls(), Integer.valueOf(2), ceilings(), Integer.valueOf(2), Integer.valueOf(10));
						} else if(j < 1) {
							if(i == wid) {
								if(k < 2 && k > -2 && j < 0) {
									setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), walls(), Integer.valueOf(2), ceilings(), Integer.valueOf(2), Integer.valueOf(10));
								} else {
									setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), walls(), Integer.valueOf(2), ceilings(), Integer.valueOf(2), Integer.valueOf(10));
								}
							} else if(i == wid + 5) {
								setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), walls(), Integer.valueOf(2), ceilings(), Integer.valueOf(2), Integer.valueOf(10));
							} else if(i == wid + 4 && k == 0 && j == -2) {
								world.setBlockAndMetadata(x + a, y + j, z + b, AetherBlocks.TreasureChest.blockID, 4);
								TileEntityChest chest = (TileEntityChest)world.getBlockTileEntity(x + a, y + j, z + b);

								for(int p = 0; p < LootType.GOLD.getGuaranteedLootPerChest() + random.nextInt(LootType.GOLD.getMaximumLootPerChest() - LootType.GOLD.getGuaranteedLootPerChest()); ++p) {
									ItemStack item = this.getGoldLoot(random);
									chest.setInventorySlotContents(random.nextInt(chest.getSizeInventory()), item);
								}
							} else if(k != 3 && k != -3) {
								world.setBlock(x + a, y + j, z + b, 0);
								if(j == -1 && (k == 2 || k == -2) && (i - wid - 2) % 3 == 0) {
									world.setBlock(x + a, y + j, z + b, torches());
								}
							} else {
								setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), walls(), Integer.valueOf(2), ceilings(), Integer.valueOf(2), Integer.valueOf(10));
							}
						} else {
							setBlock(world, random, Integer.valueOf(x + a), Integer.valueOf(y + j), Integer.valueOf(z + b), walls(), Integer.valueOf(2), ceilings(), Integer.valueOf(2), Integer.valueOf(10));
						}
					}
				}
			}

			if(!var18) {
				break;
			}
		}

		EntityFireMonster var19 = new EntityFireMonster(world, x, y - 1, z, wid, direction);
		world.entityJoinedWorld(var19);
		return true;
	}

	public ItemStack getGoldLootThrows(Random random) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		return ((DungeonLoot)DungeonLoot.EVENT.getInvoker()).getLoot(super.getGoldLoot(random), LootType.GOLD, random);
	}

}
