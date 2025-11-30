package net.minecraft.src.forge;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.src.Block;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EnumStatus;
import net.minecraft.src.IInventory;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;

public class ForgeHooks {
	static LinkedList<net.minecraft.src.forge.ICraftingHandler> craftingHandlers = new LinkedList();
	static LinkedList<net.minecraft.src.forge.IDestroyToolHandler> destroyToolHandlers = new LinkedList();
	static LinkedList<net.minecraft.src.forge.ISleepHandler> sleepHandlers = new LinkedList();
	public static final int majorVersion = 1;
	public static final int minorVersion = 0;
	public static final int revisionVersion = 6;
	static boolean toolInit;
	static HashMap toolClasses;
	static HashMap toolHarvestLevels;
	static HashSet toolEffectiveness;

	public static void onTakenFromCrafting(EntityPlayer player, ItemStack ist, IInventory craftMatrix) {
		Iterator var3 = craftingHandlers.iterator();

		while(var3.hasNext()) {
			ICraftingHandler handler = (ICraftingHandler)var3.next();
			handler.onTakenFromCrafting(player, ist, craftMatrix);
		}

	}

	public static void onDestroyCurrentItem(EntityPlayer player, ItemStack orig) {
		Iterator var2 = destroyToolHandlers.iterator();

		while(var2.hasNext()) {
			IDestroyToolHandler handler = (IDestroyToolHandler)var2.next();
			handler.onDestroyCurrentItem(player, orig);
		}

	}

	public static EnumStatus sleepInBedAt(EntityPlayer player, int i, int j, int k) {
		Iterator var4 = sleepHandlers.iterator();

		EnumStatus status;
		do {
			if(!var4.hasNext()) {
				return null;
			}

			ISleepHandler handler = (ISleepHandler)var4.next();
			status = handler.sleepInBedAt(player, i, j, k);
		} while(status == null);

		return status;
	}

	public static boolean canHarvestBlock(Block bl, EntityPlayer player, int md) {
		if(bl.blockMaterial.getIsHarvestable()) {
			return true;
		} else {
			ItemStack itemstack = player.inventory.getCurrentItem();
			return itemstack == null ? false : canToolHarvestBlock(bl, md, itemstack);
		}
	}

	public static boolean canToolHarvestBlock(Block bl, int md, ItemStack itemstack) {
		List tc = (List)toolClasses.get(Integer.valueOf(itemstack.itemID));
		if(tc == null) {
			return itemstack.canHarvestBlock(bl);
		} else {
			Object[] ta = tc.toArray();
			String cls = (String)ta[0];
			int hvl = ((Integer)ta[1]).intValue();
			if(cls.equalsIgnoreCase("paxel")) {
				return true;
			} else {
				Integer bhl = (Integer)toolHarvestLevels.get(Arrays.asList(new Serializable[]{Integer.valueOf(bl.blockID), Integer.valueOf(md), cls}));
				return bhl == null ? itemstack.canHarvestBlock(bl) : (bhl.intValue() > hvl ? false : itemstack.canHarvestBlock(bl));
			}
		}
	}

	public static float blockStrength(Block bl, EntityPlayer player, int md) {
		float bh = bl.getHardness(md);
		return bh < 0.0F ? 0.0F : (!canHarvestBlock(bl, player, md) ? 1.0F / bh / 100.0F : player.getCurrentPlayerStrVsBlock(bl, md) / bh / 30.0F);
	}

	public static boolean isToolEffective(ItemStack ist, Block bl, int md) {
		List tc = (List)toolClasses.get(Integer.valueOf(ist.itemID));
		if(tc == null) {
			return false;
		} else {
			Object[] ta = tc.toArray();
			String cls = (String)ta[0];
			return cls.equalsIgnoreCase("paxel") ? true : toolEffectiveness.contains(Arrays.asList(new Serializable[]{Integer.valueOf(bl.blockID), Integer.valueOf(md), cls}));
		}
	}

	static void initTools() {
		if(!toolInit) {
			toolInit = true;
			MinecraftForge.setToolClass(Item.pickaxeWood, "pickaxe", 0);
			MinecraftForge.setToolClass(Item.pickaxeStone, "pickaxe", 1);
			MinecraftForge.setToolClass(Item.pickaxeSteel, "pickaxe", 2);
			MinecraftForge.setToolClass(Item.pickaxeGold, "pickaxe", 0);
			MinecraftForge.setToolClass(Item.pickaxeDiamond, "pickaxe", 3);
			MinecraftForge.setToolClass(Item.axeWood, "axe", 0);
			MinecraftForge.setToolClass(Item.axeStone, "axe", 1);
			MinecraftForge.setToolClass(Item.axeSteel, "axe", 2);
			MinecraftForge.setToolClass(Item.axeGold, "axe", 0);
			MinecraftForge.setToolClass(Item.axeDiamond, "axe", 3);
			MinecraftForge.setToolClass(Item.shovelWood, "shovel", 0);
			MinecraftForge.setToolClass(Item.shovelStone, "shovel", 1);
			MinecraftForge.setToolClass(Item.shovelSteel, "shovel", 2);
			MinecraftForge.setToolClass(Item.shovelGold, "shovel", 0);
			MinecraftForge.setToolClass(Item.shovelDiamond, "shovel", 3);
			MinecraftForge.setBlockHarvestLevel(Block.obsidian, "pickaxe", 3);
			MinecraftForge.setBlockHarvestLevel(Block.oreDiamond, "pickaxe", 2);
			MinecraftForge.setBlockHarvestLevel(Block.blockDiamond, "pickaxe", 2);
			MinecraftForge.setBlockHarvestLevel(Block.oreGold, "pickaxe", 2);
			MinecraftForge.setBlockHarvestLevel(Block.blockGold, "pickaxe", 2);
			MinecraftForge.setBlockHarvestLevel(Block.oreIron, "pickaxe", 1);
			MinecraftForge.setBlockHarvestLevel(Block.blockSteel, "pickaxe", 1);
			MinecraftForge.setBlockHarvestLevel(Block.oreLapis, "pickaxe", 1);
			MinecraftForge.setBlockHarvestLevel(Block.blockLapis, "pickaxe", 1);
			MinecraftForge.setBlockHarvestLevel(Block.oreRedstone, "pickaxe", 2);
			MinecraftForge.setBlockHarvestLevel(Block.oreRedstoneGlowing, "pickaxe", 2);
			MinecraftForge.removeBlockEffectiveness(Block.oreRedstone, "pickaxe");
			MinecraftForge.removeBlockEffectiveness(Block.oreRedstoneGlowing, "pickaxe");
			Block[] pickeff = new Block[]{Block.cobblestone, Block.stairDouble, Block.stairSingle, Block.stone, Block.sandStone, Block.cobblestoneMossy, Block.oreIron, Block.blockSteel, Block.oreCoal, Block.blockGold, Block.oreGold, Block.oreDiamond, Block.blockDiamond, Block.ice, Block.netherrack, Block.oreLapis, Block.blockLapis};
			Block[] var1 = pickeff;
			int var2 = pickeff.length;

			for(int var3 = 0; var3 < var2; ++var3) {
				Block bl = var1[var3];
				MinecraftForge.setBlockHarvestLevel(bl, "pickaxe", 0);
			}

		}
	}

	public static void touch() {
	}

	static {
		System.out.println("MinecraftForge 1.0.6 init");
		toolInit = false;
		toolClasses = new HashMap();
		toolHarvestLevels = new HashMap();
		toolEffectiveness = new HashSet();
	}
}
