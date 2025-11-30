package net.minecraft.src;

import com.kcx.eagler.Reflectable;

public class ItemDungeonBlock extends ItemBlock {
	@Reflectable
	public static ItemDungeonBlock init(int var1) {return new ItemDungeonBlock(var1);}

	public ItemDungeonBlock(int i) {
		super(i);
		this.setHasSubtypes(true);
	}

	public int getPlacedBlockMetadata(int i) {
		return i;
	}

	public String getItemNameIS(ItemStack itemstack) {
		int i = itemstack.getItemDamage();
		if(i > 2) {
			i = 2;
		}

		return this.getItemName() + i;
	}
}
