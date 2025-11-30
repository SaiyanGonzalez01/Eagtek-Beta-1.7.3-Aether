package net.minecraft.src;

import com.kcx.eagler.Reflectable;

public class ItemBlockHolystone extends ItemBlock {
	@Reflectable
	public static ItemBlockHolystone init(int var1) {return new ItemBlockHolystone(var1);}

	public ItemBlockHolystone(int itemID) {
		super(itemID);
		this.setItemName("BlockHolystone");
		this.setHasSubtypes(true);
	}

	public String getItemNameIS(ItemStack itemstack) {
		int i = itemstack.getItemDamage();
		if(i > 2) {
			i = 2;
		}

		if(i == 1) {
			i = 0;
		}

		return this.getItemName() + i;
	}

	public int getPlacedBlockMetadata(int damage) {
		return damage <= 1 ? 1 : 3;
	}
}
