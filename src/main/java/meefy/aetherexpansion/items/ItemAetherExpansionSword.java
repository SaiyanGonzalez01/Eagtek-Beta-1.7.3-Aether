package meefy.aetherexpansion.items;

import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemSword;
import net.minecraft.src.forge.ITextureProvider;

public class ItemAetherExpansionSword extends ItemSword implements ITextureProvider {
	public ItemAetherExpansionSword(int var1, EnumToolMaterial var2) {
		super(var1, var2);
	}

	public String getTextureFile() {
		return "/meefy/aetherexpansion/items.png";
	}
}
