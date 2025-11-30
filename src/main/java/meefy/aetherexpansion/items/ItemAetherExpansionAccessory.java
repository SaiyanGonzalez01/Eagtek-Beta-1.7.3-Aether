package meefy.aetherexpansion.items;

import net.minecraft.src.ItemMoreArmor;
import net.minecraft.src.forge.ITextureProvider;

public class ItemAetherExpansionAccessory extends ItemMoreArmor implements ITextureProvider {
	public ItemAetherExpansionAccessory(int i, int j, int k, int l) {
		super(i, j, k, l);
	}

	public ItemAetherExpansionAccessory(int i, int j, int k, int l, int a) {
		super(i, j, k, a, l);
	}

	public ItemAetherExpansionAccessory(int i, int j, String string, int l) {
		super(i, j, string, l);
	}

	public ItemAetherExpansionAccessory(int i, int j, String path, int l, int m) {
		super(i, j, path, l, m);
	}

	public ItemAetherExpansionAccessory(int i, int j, int l) {
		super(i, j, 8, 8, l);
	}

	public ItemAetherExpansionAccessory(int i, int j) {
		super(i, j, 8, 8);
	}

	public String getTextureFile() {
		return "/meefy/aetherexpansion/items.png";
	}
}
