package net.minecraft.src;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FurnaceRecipes {
	private static final FurnaceRecipes smeltingBase = new FurnaceRecipes();
	private Map smeltingList = new HashMap();
	private Map metaSmeltingList = new HashMap();

	public static final FurnaceRecipes smelting() {
		return smeltingBase;
	}

	private FurnaceRecipes() {
		this.addSmelting(Block.oreIron.blockID, new ItemStack(Item.ingotIron));
		this.addSmelting(Block.oreGold.blockID, new ItemStack(Item.ingotGold));
		this.addSmelting(Block.oreDiamond.blockID, new ItemStack(Item.diamond));
		this.addSmelting(Block.sand.blockID, new ItemStack(Block.glass));
		this.addSmelting(Item.porkRaw.shiftedIndex, new ItemStack(Item.porkCooked));
		this.addSmelting(Item.fishRaw.shiftedIndex, new ItemStack(Item.fishCooked));
		this.addSmelting(Block.cobblestone.blockID, new ItemStack(Block.stone));
		this.addSmelting(Item.clay.shiftedIndex, new ItemStack(Item.brick));
		this.addSmelting(Block.cactus.blockID, new ItemStack(Item.dyePowder, 1, 2));
		this.addSmelting(Block.wood.blockID, new ItemStack(Item.coal, 1, 1));
	}

	public void addSmelting(int i, ItemStack itemstack) {
		this.smeltingList.put(Integer.valueOf(i), itemstack);
	}

	/** @deprecated */
	@Deprecated
	public ItemStack getSmeltingResult(int i) {
		return (ItemStack)this.smeltingList.get(Integer.valueOf(i));
	}

	public Map getSmeltingList() {
		return this.smeltingList;
	}

	public void addSmelting(int itemID, int metadata, ItemStack itemstack) {
		this.metaSmeltingList.put(Arrays.asList(new Integer[]{Integer.valueOf(itemID), Integer.valueOf(metadata)}), itemstack);
	}

	public ItemStack getSmeltingResult(ItemStack item) {
		if(item == null) {
			return null;
		} else {
			ItemStack ret = (ItemStack)this.metaSmeltingList.get(Arrays.asList(new Integer[]{Integer.valueOf(item.itemID), Integer.valueOf(item.getItemDamage())}));
			return ret != null ? ret : (ItemStack)this.smeltingList.get(Integer.valueOf(item.itemID));
		}
	}
}
