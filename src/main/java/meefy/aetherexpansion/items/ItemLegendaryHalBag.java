package meefy.aetherexpansion.items;


import net.minecraft.src.AetherBlocks;
import net.minecraft.src.AetherItems;
import net.minecraft.src.EntityItem;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Random;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;

public class ItemLegendaryHalBag extends ItemAetherExpansion {
	public ItemLegendaryHalBag(int i) {
		super(i);
	}

	public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
		--itemstack.stackSize;
		if(!world.multiplayerWorld) {
			int chance = (new Random()).nextInt(15);
			byte entityitem;
			byte max;
			int amount;
			EntityItem entityitem1;
			if(chance == 1) {
				entityitem = 2;
				max = 6;
				amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
				entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(Item.diamond.shiftedIndex, amount, 0));
				world.entityJoinedWorld(entityitem1);
			} else if(chance == 2) {
				entityitem = 2;
				max = 6;
				amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
				entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherBlocks.EnchantedGravitite.blockID, amount, 0));
				world.entityJoinedWorld(entityitem1);
			} else if(chance == 3) {
				entityitem = 3;
				max = 7;
				amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
				entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.LightningKnife.shiftedIndex, amount, 0));
				world.entityJoinedWorld(entityitem1);
			} else {
				EntityItem var9;
				if(chance == 4) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemRareHalBag.shiftedIndex, 2, 0));
					world.entityJoinedWorld(var9);
				} else if(chance == 5) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemVileSword.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var9);
				} else if(chance == 6) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.MoaEgg.shiftedIndex, 1, 2));
					world.entityJoinedWorld(var9);
				} else if(chance == 7) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemUnholyBow.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var9);
				} else if(chance == 8) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemUnholySword.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var9);
				} else if(chance == 9) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemWeakHealStaff.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var9);
				} else if(chance == 10) {
					entityitem = 30;
					max = 50;
					amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
					entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemUnholyArrow.shiftedIndex, amount, 0));
					world.entityJoinedWorld(entityitem1);
				} else if(chance == 11) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemAerShield.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var9);
				} else if(chance == 12) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemSpeedRing.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var9);
				} else if(chance == 0) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemFlameGem.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var9);
				} else if(chance == 13) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.AgilityCape.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var9);
				} else if(chance == 14) {
					var9 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemMoaArmor, 1, 2));
					world.entityJoinedWorld(var9);
				}
			}
		}

		return itemstack;
	}
}
