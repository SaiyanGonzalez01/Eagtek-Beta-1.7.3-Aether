package meefy.aetherexpansion.items;

import net.minecraft.src.Block;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemTool;
import net.minecraft.src.forge.ITextureProvider;

public class ItemAetherExpansionTool extends ItemTool implements ITextureProvider {
	protected ItemAetherExpansionTool(int itemID, int damage, EnumToolMaterial material, Block[] blocks) {
		super(itemID, damage, material, blocks);
	}

	public String getTextureFile() {
		return "/meefy/aetherexpansion/items.png";
	}
}
