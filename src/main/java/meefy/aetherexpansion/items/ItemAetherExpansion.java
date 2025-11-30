package meefy.aetherexpansion.items;

import net.minecraft.src.Item;
import net.minecraft.src.forge.ITextureProvider;

public class ItemAetherExpansion extends Item implements ITextureProvider {
	public ItemAetherExpansion(int i) {
		super(i);
	}

	public String getTextureFile() {
		return "/meefy/aetherexpansion/items.png";
	}
}
