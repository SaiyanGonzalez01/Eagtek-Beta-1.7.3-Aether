package meefy.aetherexpansion.items;


import net.minecraft.src.AetherItems;
import net.minecraft.src.Block;
import net.minecraft.src.EntityItem;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Random;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;

public class ItemCommonHalBag extends ItemAetherExpansion {
	public ItemCommonHalBag(int i) {
		super(i);
	}

	public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
		--itemstack.stackSize;
		if(!world.multiplayerWorld) {
			int chance = (new Random()).nextInt(13);
			byte min;
			byte max;
			int amount;
			EntityItem entityitem;
			if(chance == 1) {
				min = 2;
				max = 4;
				amount = (new Random()).nextInt(max - min + 1) + min;
				entityitem = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.Zanite.shiftedIndex, amount, 0));
				world.entityJoinedWorld(entityitem);
			} else if(chance == 2) {
				min = 3;
				max = 6;
				amount = (new Random()).nextInt(max - min + 1) + min;
				entityitem = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(Item.cookie.shiftedIndex, amount, 0));
				world.entityJoinedWorld(entityitem);
			} else {
				EntityItem var10;
				if(chance == 3) {
					var10 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(Item.cake.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var10);
				} else if(chance == 4) {
					min = 1;
					max = 3;
					amount = (new Random()).nextInt(max - min + 1) + min;
					entityitem = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.GummieSwet.shiftedIndex, amount, 0));
					world.entityJoinedWorld(entityitem);
				} else if(chance == 5) {
					min = 1;
					max = 2;
					amount = (new Random()).nextInt(max - min + 1) + min;
					entityitem = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.GummieSwet.shiftedIndex, amount, 1));
					world.entityJoinedWorld(entityitem);
				} else if(chance == 6) {
					min = 3;
					max = 8;
					amount = (new Random()).nextInt(max - min + 1) + min;
					entityitem = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(Item.ingotIron.shiftedIndex, amount, 0));
					world.entityJoinedWorld(entityitem);
				} else if(chance == 7) {
					min = 1;
					max = 3;
					amount = (new Random()).nextInt(max - min + 1) + min;
					entityitem = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.HealingStone.shiftedIndex, amount, 0));
					world.entityJoinedWorld(entityitem);
				} else if(chance == 8) {
					var10 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.MoaEgg.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var10);
				} else if(chance == 9) {
					int var11 = (new Random()).nextInt(4);
					max = 3;
					byte var12 = 7;
					int var13 = (new Random()).nextInt(var12 - max + 1) + max;
					EntityItem entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemCandy.shiftedIndex, var13, var11));
					world.entityJoinedWorld(entityitem1);
				} else if(chance == 10) {
					min = 10;
					max = 20;
					amount = (new Random()).nextInt(max - min + 1) + min;
					entityitem = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemUnholyArrow.shiftedIndex, amount, 0));
					world.entityJoinedWorld(entityitem);
				} else if(chance == 0) {
					min = 4;
					max = 7;
					amount = (new Random()).nextInt(max - min + 1) + min;
					entityitem = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.AmbrosiumShard.shiftedIndex, amount, 0));
					world.entityJoinedWorld(entityitem);
				} else if(chance == 11) {
					min = 3;
					max = 6;
					amount = (new Random()).nextInt(max - min + 1) + min;
					entityitem = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(Block.pumpkin.blockID, amount, 0));
					world.entityJoinedWorld(entityitem);
				} else if(chance == 12) {
					min = 3;
					max = 6;
					amount = (new Random()).nextInt(max - min + 1) + min;
					entityitem = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(Block.pumpkinLantern.blockID, amount, 0));
					world.entityJoinedWorld(entityitem);
				}
			}
		}

		return itemstack;
	}
}
