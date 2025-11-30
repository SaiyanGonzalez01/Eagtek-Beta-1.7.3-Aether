package meefy.aetherexpansion.items;

import net.minecraft.src.ItemStack;

public class ItemMoaArmor extends ItemAetherExpansion {
	public ItemMoaArmor(int i) {
		super(i);
		this.setHasSubtypes(true);
	}

	public String getItemNameIS(ItemStack stack) {
		int i = stack.getItemDamage();
		return this.getItemName() + i;
	}

	public int getIconFromDamage(int i) {
		return i == 0 ? 33 : (i == 1 ? 34 : (i == 2 ? 35 : (i == 3 ? 36 : 37)));
	}
}
