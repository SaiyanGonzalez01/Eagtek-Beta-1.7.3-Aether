package meefy.aetherexpansion.util;

import meefy.aetherexpansion.achievements.AetherExpansionAchievements;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.IInventory;
import net.minecraft.src.ItemStack;
import net.minecraft.src.mod_AetherExpansion;
import net.minecraft.src.forge.ICraftingHandler;

public class AetherCraftingHandler implements ICraftingHandler {
	public void onTakenFromCrafting(EntityPlayer player, ItemStack stack, IInventory inv) {
		if(stack.itemID == mod_AetherExpansion.blockBookshelfOfLore.blockID) {
			AetherExpansionAchievements.giveAchievement(AetherExpansionAchievements.knowledge, player);
		}

	}
}
