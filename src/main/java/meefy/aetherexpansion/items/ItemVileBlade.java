package meefy.aetherexpansion.items;


import meefy.aetherexpansion.player.PlayerBaseAetherExpansion;
import net.minecraft.src.EntityItem;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.EntityValkyrie;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ItemSword;
import net.minecraft.src.PlayerAPI;
import net.minecraft.src.mod_AetherExpansion;
import net.minecraft.src.forge.ITextureProvider;
import net.minecraft.src.Random;

public class ItemVileBlade extends ItemSword implements ITextureProvider {
	public ItemVileBlade(int var1, EnumToolMaterial var2) {
		super(var1, var2);
	}

	public boolean hitEntity(ItemStack stack, EntityLiving living, EntityLiving living2) {
		PlayerBaseAetherExpansion playerBase = (PlayerBaseAetherExpansion)PlayerAPI.getPlayerBase((EntityPlayerSP)living2, PlayerBaseAetherExpansion.class);
		if(mod_AetherExpansion.isHal) {
			if(living instanceof EntityValkyrie && ((EntityValkyrie)living).boss && living.health <= 0) {
				EntityItem chance1 = new EntityItem(living.worldObj, living.posX, living.posY, living.posZ, new ItemStack(mod_AetherExpansion.itemLegendaryHalBag, 4, 0));
				living.worldObj.entityJoinedWorld(chance1);
			} else {
				int chance;
				EntityItem entityitem;
				if(!playerBase.isLucky()) {
					if(living.health <= 0) {
						chance = (new Random()).nextInt(50);
						if(chance == 1 || chance == 0) {
							entityitem = new EntityItem(living.worldObj, living.posX, living.posY, living.posZ, new ItemStack(mod_AetherExpansion.itemLegendaryHalBag, 1, 0));
							living.worldObj.entityJoinedWorld(entityitem);
						}

						if(chance == 2 || chance == 3 || chance == 9 || chance == 10) {
							entityitem = new EntityItem(living.worldObj, living.posX, living.posY, living.posZ, new ItemStack(mod_AetherExpansion.itemRareHalBag, 1, 0));
							living.worldObj.entityJoinedWorld(entityitem);
						}

						if(chance == 4 || chance == 5 || chance == 6 || chance == 7 || chance == 8 || chance == 11) {
							entityitem = new EntityItem(living.worldObj, living.posX, living.posY, living.posZ, new ItemStack(mod_AetherExpansion.itemCommonHalBag, 1, 0));
							living.worldObj.entityJoinedWorld(entityitem);
						}
					}
				} else if(playerBase.isLucky() && living.health <= 0) {
					chance = (new Random()).nextInt(40);
					if(chance == 1 || chance == 0) {
						entityitem = new EntityItem(living.worldObj, living.posX, living.posY, living.posZ, new ItemStack(mod_AetherExpansion.itemLegendaryHalBag, 1, 0));
						living.worldObj.entityJoinedWorld(entityitem);
					}

					if(chance == 2 || chance == 3 || chance == 9 || chance == 10) {
						entityitem = new EntityItem(living.worldObj, living.posX, living.posY, living.posZ, new ItemStack(mod_AetherExpansion.itemRareHalBag, 1, 0));
						living.worldObj.entityJoinedWorld(entityitem);
					}

					if(chance == 4 || chance == 5 || chance == 6 || chance == 7 || chance == 8 || chance == 11) {
						entityitem = new EntityItem(living.worldObj, living.posX, living.posY, living.posZ, new ItemStack(mod_AetherExpansion.itemCommonHalBag, 1, 0));
						living.worldObj.entityJoinedWorld(entityitem);
					}
				}
			}
		}

		stack.damageItem(1, living2);
		return true;
	}

	public String getTextureFile() {
		return "/meefy/aetherexpansion/items.png";
	}
}
