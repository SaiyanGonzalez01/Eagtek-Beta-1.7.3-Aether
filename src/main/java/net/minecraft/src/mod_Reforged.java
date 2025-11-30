package net.minecraft.src;

import net.minecraft.src.forge.MinecraftForge;
import net.minecraft.src.reforged.Reforged;

public class mod_Reforged extends BaseModMp {
	public mod_Reforged() {
		try {
			Block.touch();
			Item.touch();
		} catch (NoSuchMethodError var3) {
			MinecraftForge.killMinecraft("mod_Reforged", "Block or Item was modified. Please fix your installation!");
		}

		try {
			PlayerControllerMP.touch();
			PlayerControllerSP.touch();
		} catch (NoSuchMethodError var2) {
			if(Reforged.hasSAPI()) {
				MinecraftForge.killMinecraft("mod_Reforged", "Please install Reforged after the ForgeSAPI patch and SAPI!");
			} else {
				MinecraftForge.killMinecraft("mod_Reforged", "PlayerControllers were modified. Please fix your installation!");
			}
		}

	}

	public String Version() {
		return String.format("[Forge %d.%d.%d, Reforged %d.%d.%d]", new Object[]{Integer.valueOf(1), Integer.valueOf(0), Integer.valueOf(6), Integer.valueOf(1), Integer.valueOf(0), Integer.valueOf(0)});
	}
}
