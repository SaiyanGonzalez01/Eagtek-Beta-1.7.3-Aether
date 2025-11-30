package net.mine_diver.aethermp.gui;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.src.BaseModMp;
import net.minecraft.src.GuiEnchanter;
import net.minecraft.src.GuiFreezer;
import net.minecraft.src.GuiLore;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.GuiTreasureChest;
import net.minecraft.src.ModLoader;
import net.minecraft.src.ModLoaderMp;
import net.minecraft.src.TileEntityChest;
import net.minecraft.src.TileEntityEnchanter;
import net.minecraft.src.TileEntityFreezer;
import net.minecraft.src.TileEntityIncubator;
import net.minecraft.src.mod_AetherMp;

public class GuiManager {
	public static final Map<Integer, GuiInstance> guis = new HashMap();
	public static final Map<Integer, GuiMetaInstance> guisMeta = new HashMap();

	public static void registerGuis(BaseModMp mod) {
		Iterator var1 = guis.keySet().iterator();

		while(var1.hasNext()) {
			int gui = ((Integer)var1.next()).intValue();
			ModLoaderMp.RegisterGUI(mod, gui);
		}

	}

	public static GuiScreen handleGui(int ID) {
		return ((GuiInstance)guis.get(Integer.valueOf(ID))).getGui();
	}

	public static GuiScreen handleGuiWithMeta(int ID, int meta) {
		return ((GuiMetaInstance)guisMeta.get(Integer.valueOf(ID))).getGuiWithMeta(meta);
	}

	static {
		guis.put(Integer.valueOf(mod_AetherMp.idGuiEnchanter), () -> {
			return new GuiEnchanter(ModLoader.getMinecraftInstance().thePlayer.inventory, new TileEntityEnchanter());
		});
		guisMeta.put(Integer.valueOf(mod_AetherMp.idGuiTreasureChest), (meta) -> {
			return new GuiTreasureChest(ModLoader.getMinecraftInstance().thePlayer.inventory, new TileEntityChest(), meta);
		});
		guis.put(Integer.valueOf(mod_AetherMp.idGuiFreezer), () -> {
			return new GuiFreezer(ModLoader.getMinecraftInstance().thePlayer.inventory, new TileEntityFreezer());
		});
		guisMeta.put(Integer.valueOf(mod_AetherMp.idGuiLore), (meta) -> {
			return new GuiLore(ModLoader.getMinecraftInstance().thePlayer.inventory, meta);
		});
		guis.put(Integer.valueOf(mod_AetherMp.idGuiIncubator), () -> {
			return new GuiIncubatorMp(ModLoader.getMinecraftInstance().thePlayer.inventory, new TileEntityIncubator());
		});
	}
}
