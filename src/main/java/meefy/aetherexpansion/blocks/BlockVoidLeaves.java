package meefy.aetherexpansion.blocks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

import net.minecraft.src.AxisAlignedBB;
import net.minecraft.src.BlockLeavesBase;
import net.minecraft.src.IBlockAccess;
import net.minecraft.src.Loc;
import net.minecraft.src.Material;
import net.minecraft.src.Random;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;
import net.minecraft.src.forge.ITextureProvider;

public class BlockVoidLeaves extends BlockLeavesBase implements ITextureProvider {
	public BlockVoidLeaves(int var1, int j) {
		super(var1, j, Material.leaves, false);
		this.setTickOnLoad(true);
		float var3 = 0.0F;
		float var4 = 0.0F;
		this.setBlockBounds(0.0F + var4, 0.0F + var3, 0.0F + var4, 1.0F + var4, 1.0F + var3, 1.0F + var4);
	}

	public String getTextureFile() {
		return "/meefy/aetherexpansion/items.png";
	}

	public int quantityDropped(Random random) {
		return random.nextInt(20) == 0 ? 1 : 0;
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World var1, int var2, int var3, int var4) {
		return null;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public int idDropped(int i, Random random) {
		return random.nextInt(6) == 0 ? mod_AetherExpansion.itemVoidTomato.shiftedIndex : mod_AetherExpansion.itemGoldenElixir.shiftedIndex;
	}

	public void onBlockRemoval(World world, int i, int j, int k) {
		byte l = 1;
		int i1 = l + 1;
		if(world.checkChunksExist(i - i1, j - i1, k - i1, i + i1, j + i1, k + i1)) {
			for(int j1 = -l; j1 <= l; ++j1) {
				for(int k1 = -l; k1 <= l; ++k1) {
					for(int l1 = -l; l1 <= l; ++l1) {
						int i2 = world.getBlockId(i + j1, j + k1, k + l1);
						if(i2 == this.blockID) {
							int j2 = world.getBlockMetadata(i + j1, j + k1, k + l1);
							world.setBlockMetadata(i + j1, j + k1, k + l1, j2 | 8);
						}
					}
				}
			}
		}

	}

	private boolean nearTrunk(World world, int px, int py, int pz) {
		Loc startLoc = new Loc(px, py, pz);
		LinkedList toCheck = new LinkedList();
		ArrayList checked = new ArrayList();
		toCheck.offer(new Loc(px, py, pz));
		int bLeaves = this.blockID;

		while(!toCheck.isEmpty()) {
			Loc curLoc = (Loc)toCheck.poll();
			if(!checked.contains(curLoc)) {
				if(curLoc.distSimple(startLoc) <= 4) {
					int block = curLoc.getBlock(world);
					int meta = curLoc.getMeta(world);
					if(block == mod_AetherExpansion.blockVoidWood.blockID && meta == 0) {
						return true;
					}

					if(block == bLeaves) {
						toCheck.addAll(Arrays.asList(curLoc.adjacent()));
					}
				}

				checked.add(curLoc);
			}
		}

		return false;
	}

	private void removeLeaves(World world, int px, int py, int pz) {
		this.dropBlockAsItem(world, px, py, pz, world.getBlockMetadata(px, py, pz));
		world.setBlockWithNotify(px, py, pz, 0);
	}

	protected int damageDropped(int i) {
		return i & 3;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public void updateTick(World world, int px, int py, int pz, Random rand) {
		if(!world.multiplayerWorld) {
			if(!this.nearTrunk(world, px, py, pz)) {
				this.removeLeaves(world, px, py, pz);
			}

		}
	}

	public boolean shouldSideBeRendered(IBlockAccess iblockaccess, int i, int j, int k, int l) {
		return true;
	}
}
