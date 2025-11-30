package net.mine_diver.aethermp.player;

import java.io.PrintStream;
import java.lang.reflect.Field;
import net.mine_diver.aethermp.Core;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.ISaveHandler;
import net.minecraft.src.PlayerBaseAether;
import net.minecraft.src.SaveHandlerMP;
import net.minecraft.src.World;
import net.minecraft.src.mod_Aether;
import net.minecraft.src.mod_AetherMp;

public class PlayerBaseAetherMp extends PlayerBaseAether {
	private static SaveHandlerMP saveHandlerMp;
	private static PrintStream out;
	private static boolean restore = false;
	public static boolean fromMP;

	public PlayerBaseAetherMp(EntityPlayerSP player) {
		super(checkIfMultiplayer(player));
		if(mod_Aether.currentBoss != null) {
			EntityLiving e = (EntityLiving)mod_Aether.currentBoss;
			if(e.isMultiplayerEntity && !e.worldObj.multiplayerWorld) {
				mod_Aether.currentBoss = null;
			}
		}
	}

	public boolean onLivingUpdate() {
		if(!this.player.worldObj.multiplayerWorld) {
			fromMP = false;
		}

		if(mod_Aether.currentBoss != null && this.player.worldObj.multiplayerWorld && !fromMP) {
			mod_Aether.currentBoss = null;
		}

		return !this.player.worldObj.multiplayerWorld ? super.onLivingUpdate() : false;
	}

	private static EntityPlayerSP checkIfMultiplayer(EntityPlayerSP player) {
		ISaveHandler savehandler = mod_AetherMp.PackageAccess.World.getSaveHandler(player.worldObj);
		if(savehandler instanceof SaveHandlerMP) {
			saveHandlerMp = (SaveHandlerMP)savehandler;
			out = System.out;
			restore = true;
		}

		return player;
	}
}
