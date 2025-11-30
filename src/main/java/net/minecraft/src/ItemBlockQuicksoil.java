package net.minecraft.src;

import com.kcx.eagler.Reflectable;

public class ItemBlockQuicksoil extends ItemBlock {
	@Reflectable
	public static ItemBlockQuicksoil init(int var1) {return new ItemBlockQuicksoil(var1);}

	public ItemBlockQuicksoil(int itemID) {
		super(itemID);
		this.setItemName("BlockQuicksoil");
		this.setHasSubtypes(true);
	}

	public String getItemNameIS(ItemStack itemstack) {
		return this.getItemName();
	}

	public int getPlacedBlockMetadata(int damage) {
		return 1;
	}
}
