package meefy.aetherexpansion.items;

import meefy.aetherexpansion.util.IPhoenixTool;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.Block;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Material;
import net.minecraft.src.ToolBase;

public class ItemPhoenixShovel extends ItemAetherExpansionTool implements IPhoenixTool {
	public float bl = 9.0F;
	private static Block[] blocksEffectiveAgainst = new Block[]{AetherBlocks.Quicksoil, AetherBlocks.Dirt, AetherBlocks.Grass, AetherBlocks.Aercloud, Block.grass, Block.dirt, Block.sand, Block.gravel, Block.snow, Block.blockSnow, Block.blockClay, Block.tilledField};

	public ItemPhoenixShovel(int i, EnumToolMaterial enumtoolmaterial) {
		super(i, 1, enumtoolmaterial, blocksEffectiveAgainst);
	}

	public ToolBase getToolBase() {
		return ToolBase.Shovel;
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
		return Material.sand != block.blockMaterial && Material.grassMaterial != block.blockMaterial && Material.ground != block.blockMaterial && Material.builtSnow != block.blockMaterial && Material.clay != block.blockMaterial && Material.snow != block.blockMaterial ? 1.0F : 9.0F;
	}
}
