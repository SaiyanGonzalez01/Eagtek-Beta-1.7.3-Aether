package meefy.aetherexpansion.blocks;

import net.minecraft.src.Block;
import net.minecraft.src.Material;
import net.minecraft.src.forge.ITextureProvider;

public class BlockAetherExpansion extends Block implements ITextureProvider {
	protected BlockAetherExpansion(int i, Material mat) {
		super(i, mat);
	}

	public String getTextureFile() {
		return "/meefy/aetherexpansion/items.png";
	}
}
