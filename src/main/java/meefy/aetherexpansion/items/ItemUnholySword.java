package meefy.aetherexpansion.items;

import meefy.aetherexpansion.entities.EntityUnholySword;
import meefy.aetherexpansion.player.PlayerBaseAetherExpansion;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ItemSword;
import net.minecraft.src.World;
import net.minecraft.src.forge.ITextureProvider;

public class ItemUnholySword extends ItemSword implements ITextureProvider {
	public ItemUnholySword(int var1, EnumToolMaterial var2) {
		super(var1, var2);
	}

	public String getTextureFile() {
		return "/meefy/aetherexpansion/items.png";
	}

	public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
		if(PlayerBaseAetherExpansion.unholySwordReady) {
			if(!world.multiplayerWorld) {
				EntityUnholySword seconds = null;
				seconds = new EntityUnholySword(world, entityplayer);
				world.entityJoinedWorld(seconds);
				itemstack.damageItem(2, entityplayer);
				PlayerBaseAetherExpansion.unholySwordTick = 0;
				PlayerBaseAetherExpansion.unholySwordReady = false;
			}
		} else {
			int seconds1 = PlayerBaseAetherExpansion.unholySwordTick / 20;
			int display = 3 - seconds1;
			entityplayer.addChatMessage("You must wait seconds " + display + " seconds before doing that.");
			boolean seconds2 = false;
			boolean display1 = false;
		}

		return itemstack;
	}
}
