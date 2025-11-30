package meefy.aetherexpansion.blocks;


import net.minecraft.src.AetherBlocks;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Loc;
import net.minecraft.src.Material;
import net.minecraft.src.Random;
import net.minecraft.src.SAPI;
import net.minecraft.src.StatList;
import net.minecraft.src.World;
import net.minecraft.src.mod_Aether;
import net.minecraft.src.mod_AetherExpansion;

public class BlockVoidWood extends BlockAetherExpansion {
	public BlockVoidWood(int i) {
		super(i, Material.wood);
	}

	public int getBlockTextureFromSideAndMetadata(int i, int j) {
		return j == 0 && i <= 1 ? 81 : 80;
	}

	public int idDropped(int i, Random random) {
		return AetherBlocks.Log.blockID;
	}

	public void harvestBlock(World world, EntityPlayer player, int x, int y, int z, int meta) {
		player.addStat(StatList.mineBlockStatArray[this.blockID], 1);
		ItemStack stack = new ItemStack(AetherBlocks.Log.blockID, 1, 0);
		if(mod_Aether.equippedSkyrootAxe() || mod_AetherExpansion.equippedSkyrootPaxel(player)) {
			stack.stackSize *= 2;
		}

		SAPI.drop(world, new Loc(x, y, z), stack);
	}
}
