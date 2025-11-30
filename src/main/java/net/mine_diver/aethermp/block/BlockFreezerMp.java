package net.mine_diver.aethermp.block;


import net.minecraft.src.BlockFreezer;
import net.minecraft.src.TileEntityFreezer;
import net.minecraft.src.World;
import net.minecraft.src.Random;

public class BlockFreezerMp extends BlockFreezer {
	public BlockFreezerMp(int blockID) {
		super(blockID);
	}

	public void randomDisplayTick(World world, int i, int j, int k, Random random) {
		if(world.multiplayerWorld) {
			TileEntityFreezer tileentity = (TileEntityFreezer)world.getBlockTileEntity(i, j, k);
			if(tileentity.getBlockMetadata() == 1) {
				float f = (float)i + 0.5F;
				float f1 = (float)j + 1.0F + random.nextFloat() * 6.0F / 16.0F;
				float f2 = (float)k + 0.5F;
				world.spawnParticle("smoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("largesmoke", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("snowshovel", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
				world.spawnParticle("snowshovel", (double)f, (double)f1, (double)f2, 0.0D, 0.0D, 0.0D);
			}
		} else {
			super.randomDisplayTick(world, i, j, k, random);
		}

	}
}
