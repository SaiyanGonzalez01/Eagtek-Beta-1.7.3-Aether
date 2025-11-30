package net.mine_diver.aetherapi.impl.proxy;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import net.mine_diver.aetherapi.api.event.dimension.world.generation.dungeon.DungeonLoot;
import net.mine_diver.aetherapi.api.util.LootType;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.AetherGenDungeonBronze;
import net.minecraft.src.Block;
import net.minecraft.src.EntitySlider;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Random;
import net.minecraft.src.TileEntityChest;
import net.minecraft.src.World;

public class AetherGenDungeonBronzeProxy extends AetherGenDungeonBronze {

	public AetherGenDungeonBronzeProxy(int i, int j, int k, int l, int m, int m1, int o, int o1, int p, boolean flag) {
		super(i, j, k, l, m, m1, o, o1, p, flag);
	}

	public boolean generate(World world, Random random, int i, int j, int k) {
		try {
			return this.generateThrows(world, random, i, j, k);
		} catch (IllegalAccessException | IllegalArgumentException var7) {
			throw new RuntimeException(var7);
		}
	}

	public boolean generateThrows(World world, Random random, int i, int j, int k) throws IllegalArgumentException, IllegalAccessException {
		this.replaceAir = true;
		this.replaceSolid = true;
		this.n = 0;

		if(this.isBoxSolid(world, i, j, k, 16, 12, 16) && this.isBoxSolid(world, i + 20, j, k + 2, 12, 12, 12)) {
			this.setBlocks(lockedBlockID1, lockedBlockID2, 20);
			this.addHollowBox(world, random, i, j, k, 16, 12, 16);
			this.addHollowBox(world, random, i + 6, j - 2, k + 6, 4, 4, 4);
			EntitySlider slider = new EntitySlider(world);
			slider.setPosition((double)(i + 8), (double)(j + 2), (double)(k + 8));
			slider.setDungeon(i, j, k);
			world.entityJoinedWorld(slider);
			int x = i + 7 + random.nextInt(2);
			int y = j - 1;
			int z = k + 7 + random.nextInt(2);
			world.setBlockAndMetadataWithNotify(x, y, z, AetherBlocks.TreasureChest.blockID, 0);
			TileEntityChest chest = (TileEntityChest)world.getBlockTileEntity(x, y, z);

			int p;
			for(p = 0; p < LootType.BRONZE.getGuaranteedLootPerChest() + random.nextInt(LootType.BRONZE.getMaximumLootPerChest() - LootType.BRONZE.getGuaranteedLootPerChest()); ++p) {
				ItemStack q = this.getBronzeLoot(random);
				chest.setInventorySlotContents(random.nextInt(chest.getSizeInventory()), q);
			}

			x = i + 20;
			z = k + 2;
			if(!this.isBoxSolid(world, x, j, z, 12, 12, 12)) {
				return true;
			} else {
				this.setBlocks(wallBlockID1, wallBlockID2, 20);
				this.addHollowBox(world, random, x, j, z, 12, 12, 12);
				this.setBlocks(corridorBlockID2, corridorBlockID1, 5);
				this.setMetadata(corridorMeta2, corridorMeta1);
				this.addSquareTube(world, random, x - 5, j, z + 3, 6, 6, 6, 0);

				for(p = x + 2; p < x + 10; p += 3) {
					for(int var13 = z + 2; var13 < z + 10; var13 += 3) {
						world.setBlockAndMetadata(p, j, var13, AetherBlocks.Trap.blockID, 0);
					}
				}

				n ++;
				this.generateNextRoom(world, random, x, j, z);
				this.generateNextRoom(world, random, x, j, z);
				if(n > numRooms || !finished) {
					this.endCorridor(world, random, x, j, z);
				}

				return true;
			}
		} else {
			return false;
		}
	}


	public ItemStack getBronzeLootThrows(Random random) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		return ((DungeonLoot)DungeonLoot.EVENT.getInvoker()).getLoot(super.getBronzeLoot(random), LootType.BRONZE, random);
	}

	public boolean generateNextRoom(World world, Random random, int i, int j, int k) {
		try {
			return this.generateNextRoomThrows(world, random, i, j, k);
		} catch (IllegalAccessException | IllegalArgumentException var7) {
			throw new RuntimeException(var7);
		}
	}

	public boolean generateNextRoomThrows(World world, Random random, int i, int j, int k) throws IllegalArgumentException, IllegalAccessException {
		if(n > numRooms && !finished) {
			this.endCorridor(world, random, i, j, k);
			return false;
		} else {
			int dir = random.nextInt(4);
			int x = i;
			int y = j;
			int z = k;
			if(dir == 0) {
				x = i + 16;
				z = k + 0;
			}

			if(dir == 1) {
				x += 0;
				z += 16;
			}

			if(dir == 2) {
				x -= 16;
				z += 0;
			}

			if(dir == 3) {
				x += 0;
				z -= 16;
			}

			if(!this.isBoxSolid(world, x, j, z, 12, 8, 12)) {
				return false;
			} else {
				this.setBlocks(wallBlockID1, wallBlockID2, 20);
				this.setMetadata(0, 0);
				this.addHollowBox(world, random, x, j, z, 12, 8, 12);

				int type;
				int p;
				int q;
				for(type = x; type < x + 12; ++type) {
					for(p = y; p < y + 8; ++p) {
						for(q = z; q < z + 12; ++q) {
							if(world.getBlockId(type, p, q) == wallBlockID1 && random.nextInt(100) == 0) {
								world.setBlock(type, p, q, AetherBlocks.Trap.blockID);
							}
						}
					}
				}

				for(type = x + 2; type < x + 10; type += 7) {
					for(p = z + 2; p < z + 10; p += 7) {
						world.setBlockAndMetadata(type, j, p, AetherBlocks.Trap.blockID, 0);
					}
				}

				this.addPlaneY(world, random, x + 4, y + 1, z + 4, 4, 4);
				type = random.nextInt(2);
				p = x + 5 + random.nextInt(2);
				q = z + 5 + random.nextInt(2);
				switch(type) {
				case 0:
					world.setBlockWithNotify(p, y + 2, q, AetherBlocks.ChestMimic.blockID);
					break;
				case 1:
					if(world.getBlockId(p, y + 2, q) == 0) {
						world.setBlockWithNotify(p, y + 2, q, Block.chest.blockID);
						TileEntityChest chest = (TileEntityChest)world.getBlockTileEntity(p, y + 2, q);

						for(p = 0; p < LootType.BRONZE_NORMAL.getGuaranteedLootPerChest() + random.nextInt(LootType.BRONZE_NORMAL.getMaximumLootPerChest() - LootType.BRONZE_NORMAL.getGuaranteedLootPerChest()); ++p) {
							ItemStack item = this.getNormalLoot(random);
							chest.setInventorySlotContents(random.nextInt(chest.getSizeInventory()), item);
						}
					}
				}

				this.setBlocks(corridorBlockID2, corridorBlockID1, 5);
				this.setMetadata(corridorMeta2, corridorMeta1);
				switch(dir) {
				case 0:
					this.addSquareTube(world, random, x - 5, y, z + 3, 6, 6, 6, 0);
					break;
				case 1:
					this.addSquareTube(world, random, x + 3, y, z - 5, 6, 6, 6, 2);
					break;
				case 2:
					this.addSquareTube(world, random, x + 11, y, z + 3, 6, 6, 6, 0);
					break;
				case 3:
					this.addSquareTube(world, random, x + 3, y, z + 11, 6, 6, 6, 2);
				}

				n++;
				if(!this.generateNextRoom(world, random, x, y, z)) {
					return false;
				} else {
					return this.generateNextRoom(world, random, x, y, z);
				}
			}
		}
	}
}
