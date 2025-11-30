package meefy.aetherexpansion.blocks;

import meefy.aetherexpansion.blocks.tileentities.TileEntityLoreBookshelf;
import meefy.aetherexpansion.gui.GuiLoreBookshelf;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.Material;
import net.minecraft.src.ModLoader;
import net.minecraft.src.TileEntity;
import net.minecraft.src.World;

public class BlockLoreBookshelf extends BlockAetherExpansionContainer {
	public BlockLoreBookshelf(int var1) {
		super(var1, Material.wood);
	}

	protected TileEntity getBlockEntity() {
		return new TileEntityLoreBookshelf();
	}

	public int getBlockTextureFromSide(int i) {
		return i <= 1 ? 86 : 85;
	}

	public boolean blockActivated(World world, int i, int j, int k, EntityPlayer entityplayer) {
		if(world.multiplayerWorld) {
			return true;
		} else if(entityplayer.isSneaking()) {
			return false;
		} else {
			TileEntityLoreBookshelf tileentityIncubator = (TileEntityLoreBookshelf)world.getBlockTileEntity(i, j, k);
			ModLoader.OpenGUI(entityplayer, new GuiLoreBookshelf(entityplayer.inventory, tileentityIncubator));
			return true;
		}
	}
}
