package meefy.aetherexpansion.items;

import meefy.aetherexpansion.util.IPhoenixTool;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.Block;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Material;
import net.minecraft.src.ToolBase;

public class ItemPhoenixAxe extends ItemAetherExpansionTool implements IPhoenixTool {
	public float bl = 9.0F;
	private static Block[] blocksEffectiveAgainst = new Block[]{AetherBlocks.Plank, AetherBlocks.Log, Block.planks, Block.bookShelf, Block.wood, Block.chest, Block.cactus};

	public ItemPhoenixAxe(int i, EnumToolMaterial enumtoolmaterial) {
		super(i, 2, enumtoolmaterial, blocksEffectiveAgainst);
	}

	public ToolBase getToolBase() {
		return ToolBase.Axe;
	}

	public boolean canHarvestBlock(Block block) {
		for(int i = 0; i < blocksEffectiveAgainst.length; ++i) {
			if(blocksEffectiveAgainst[i].blockID == block.blockID) {
				return true;
			}
		}

		return false;
	}

	public float getStrVsBlock(ItemStack itemstack, Block block) {
		return Material.wood == block.blockMaterial ? 9.0F : 1.0F;
	}
}
