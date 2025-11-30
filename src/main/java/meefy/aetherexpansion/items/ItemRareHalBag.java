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

public class ItemRareHalBag extends ItemAetherExpansion {
	public ItemRareHalBag(int i) {
		super(i);
	}

	public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
		--itemstack.stackSize;
		if(!world.multiplayerWorld) {
			int chance = (new Random()).nextInt(13);
			byte entityitem;
			byte max;
			int amount;
			EntityItem entityitem1;
			if(chance == 1) {
				entityitem = 1;
				max = 3;
				amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
				entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(Item.diamond.shiftedIndex, amount, 0));
				world.entityJoinedWorld(entityitem1);
			} else if(chance == 2) {
				entityitem = 1;
				max = 3;
				amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
				entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherBlocks.EnchantedGravitite.blockID, amount, 0));
				world.entityJoinedWorld(entityitem1);
			} else if(chance == 3) {
				entityitem = 5;
				max = 12;
				amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
				entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.AmbrosiumShard.shiftedIndex, amount, 0));
				world.entityJoinedWorld(entityitem1);
			} else {
				EntityItem var10;
				if(chance == 4) {
					var10 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(Item.appleGold.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var10);
				} else if(chance == 5) {
					entityitem = 2;
					max = 5;
					amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
					entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.HealingStone.shiftedIndex, amount, 0));
					world.entityJoinedWorld(entityitem1);
				} else if(chance == 6) {
					var10 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemCommonHalBag.shiftedIndex, 2, 0));
					world.entityJoinedWorld(var10);
				} else if(chance == 7) {
					entityitem = 4;
					max = 7;
					amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
					entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.Zanite.shiftedIndex, amount, 0));
					world.entityJoinedWorld(entityitem1);
				} else if(chance == 8) {
					var10 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemVileSword.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var10);
				} else if(chance == 9) {
					var10 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemHalloweenCape.shiftedIndex, 1, 0));
					world.entityJoinedWorld(var10);
				} else if(chance == 10) {
					entityitem = 15;
					max = 32;
					amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
					entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemUnholyArrow.shiftedIndex, amount, 0));
					world.entityJoinedWorld(entityitem1);
				} else if(chance == 11) {
					entityitem = 5;
					max = 9;
					amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
					int var11 = (new Random()).nextInt(4);
					EntityItem entityitem2 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherItems.Dart.shiftedIndex, amount, var11));
					world.entityJoinedWorld(entityitem2);
				} else if(chance == 0) {
					entityitem = 3;
					max = 7;
					amount = (new Random()).nextInt(max - entityitem + 1) + entityitem;
					entityitem1 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(AetherBlocks.Aercloud.blockID, amount, 2));
					world.entityJoinedWorld(entityitem1);
				} else if(chance == 12) {
					var10 = new EntityItem(world, entityplayer.posX, entityplayer.posY, entityplayer.posZ, new ItemStack(mod_AetherExpansion.itemMoaArmor, 1, 1));
					world.entityJoinedWorld(var10);
				}
			}
		}

		return itemstack;
	}
}
