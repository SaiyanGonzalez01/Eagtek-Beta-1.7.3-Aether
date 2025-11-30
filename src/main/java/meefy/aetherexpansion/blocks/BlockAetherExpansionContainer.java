package meefy.aetherexpansion.blocks;

import net.minecraft.src.BlockContainer;
import net.minecraft.src.Material;
import net.minecraft.src.TileEntity;
import net.minecraft.src.forge.ITextureProvider;

public class BlockAetherExpansionContainer extends BlockContainer implements ITextureProvider {
	protected BlockAetherExpansionContainer(int i, Material material) {
		super(i, material);
	}

	public String getTextureFile() {
		return "/meefy/aetherexpansion/items.png";
	}

	protected TileEntity getBlockEntity() {
		return null;
	}
}
