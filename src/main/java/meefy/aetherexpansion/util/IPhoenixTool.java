package meefy.aetherexpansion.util;


import net.minecraft.src.Block;
import net.minecraft.src.FurnaceRecipes;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Random;
import net.minecraft.src.mod_AetherExpansion;
import net.minecraft.src.forge.ForgeHooks;
import net.minecraft.src.reforged.ICustomDrop;

public interface IPhoenixTool extends ICustomDrop {
	default int getIdDropped(Block block, int md, Random rand, ItemStack stack) {
		ItemStack smeltStack = FurnaceRecipes.smelting().getSmeltingResult(new ItemStack(block.idDropped(md, rand), block.quantityDropped(md, rand), mod_AetherExpansion.damageDropped(block, md)));
		return smeltStack != null && ForgeHooks.canToolHarvestBlock(block, md, stack) ? smeltStack.itemID : block.idDropped(md, rand);
	}

	default int getDamageDropped(Block block, int md, ItemStack stack) {
		ItemStack smeltStack = FurnaceRecipes.smelting().getSmeltingResult(new ItemStack(block.idDropped(md, new Random()), block.quantityDropped(md, new Random()), mod_AetherExpansion.damageDropped(block, md)));
		return smeltStack != null && ForgeHooks.canToolHarvestBlock(block, md, stack) ? smeltStack.getItemDamage() : mod_AetherExpansion.damageDropped(block, md);
	}

	default int getQuantityDropped(Block block, int md, Random rand, ItemStack stack) {
		ItemStack smeltStack = FurnaceRecipes.smelting().getSmeltingResult(new ItemStack(block.idDropped(md, rand), block.quantityDropped(md, rand), mod_AetherExpansion.damageDropped(block, md)));
		return smeltStack != null && ForgeHooks.canToolHarvestBlock(block, md, stack) ? smeltStack.stackSize : block.quantityDropped(md, rand);
	}
}
