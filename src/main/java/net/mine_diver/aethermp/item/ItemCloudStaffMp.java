package net.mine_diver.aethermp.item;

import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ItemCloudStaff;
import net.minecraft.src.ItemStack;
import net.minecraft.src.World;

public class ItemCloudStaffMp extends ItemCloudStaff {
	public ItemCloudStaffMp(int i) {
		super(i);
	}

	public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
		return world.multiplayerWorld ? itemstack : super.onItemRightClick(itemstack, world, entityplayer);
	}
}
