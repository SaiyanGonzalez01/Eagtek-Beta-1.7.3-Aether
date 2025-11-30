package net.mine_diver.aethermp.item;

import net.minecraft.src.EntityLiving;
import net.minecraft.src.ItemPigSlayer;
import net.minecraft.src.ItemStack;

public class ItemPigSlayerMp extends ItemPigSlayer {
	public ItemPigSlayerMp(int i) {
		super(i);
	}

	public boolean hitEntity(ItemStack itemstack, EntityLiving entityliving, EntityLiving entityliving1) {
		return entityliving.worldObj.multiplayerWorld ? true : super.hitEntity(itemstack, entityliving, entityliving1);
	}
}
