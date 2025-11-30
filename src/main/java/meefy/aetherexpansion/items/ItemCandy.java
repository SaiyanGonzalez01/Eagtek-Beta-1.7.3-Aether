package meefy.aetherexpansion.items;

import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ItemStack;
import net.minecraft.src.World;

public class ItemCandy extends ItemAetherExpansion {
	public ItemCandy(int i) {
		super(i);
		this.setHasSubtypes(true);
	}

	public String getItemNameIS(ItemStack stack) {
		int i = stack.getItemDamage();
		if(i > 2) {
			i = 2;
		}

		return this.getItemName() + i;
	}

	public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer var3) {
		--var1.stackSize;
		var3.heal(2);
		return var1;
	}

	public int getIconFromDamage(int i) {
		return i == 0 ? 227 : (i == 1 ? 228 : (i == 2 ? 229 : (i == 3 ? 230 : 230)));
	}
}
