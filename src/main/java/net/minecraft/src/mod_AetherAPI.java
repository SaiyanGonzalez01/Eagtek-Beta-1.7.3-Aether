package net.minecraft.src;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import net.mine_diver.aetherapi.Core;

public class mod_AetherAPI extends BaseModMp {
	private BaseMod aetherInstance;

	public String Name() {
		return "AetherAPI";
	}

	public String Description() {
		return "AetherAPI helps develop Aether addons";
	}

	public String Version() {
		return "r1-1.0";
	}

	public void ModsLoaded() {
		Iterator var1 = ModLoader.getLoadedMods().iterator();

		while(var1.hasNext()) {
			BaseMod mod = (BaseMod)var1.next();
			if(mod.getClass().equals(mod_Aether.class)) {
				this.aetherInstance = mod;
				break;
			}
		}

	}

	public static class PackageAccess {
		public static class Item {
			public static int getIconIndex(net.minecraft.src.Item item) {
				return item.iconIndex;
			}
		}

		public static class Block {
			public static void setHardness(net.minecraft.src.Block block, float hardness) {
				block.setHardness(hardness);
			}

			public static float getResistance(net.minecraft.src.Block block) {
				return block.blockResistance;
			}

			public static void setResistance(net.minecraft.src.Block block, float resistance) {
				block.blockResistance = resistance;
			}

			public static void setStepSound(net.minecraft.src.Block block, StepSound stepsound) {
				block.setStepSound(stepsound);
			}
		}
	}
}
