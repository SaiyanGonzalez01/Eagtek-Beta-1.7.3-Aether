package net.minecraft.src.reforged;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ModLoader;
import net.minecraft.src.forge.MinecraftForge;

public class Reforged {
	private static boolean searchedForIDResolver;
	private static boolean foundIDResolver;
	private static boolean searchedForSAPI;
	private static boolean foundSAPI;
	public static ArrayList<net.minecraft.src.reforged.IReachEntity> reachesEntity = new ArrayList();
	public static boolean disableVersionCheckCrash = false;

	public static boolean hasSAPI() {
		if(!searchedForSAPI) {
			searchedForSAPI = true;
			foundSAPI = hasClass("SAPI");
		}

		return foundSAPI;
	}

	private static boolean hasClass(String s) {
		Class class1 = null;

		try {
			class1 = Class.forName(s);
			return true;
		} catch (ClassNotFoundException var3) {
			return false;
		}
	}

	public static void reachAdd(IReachEntity ireachentity) {
		reachesEntity.add(ireachentity);
	}

	public static float reachGetEntityPlayer(EntityPlayer player) {
		ItemStack itemstack = player.inventory.getCurrentItem();
		Iterator iterator = reachesEntity.iterator();

		IReachEntity ireachentity;
		do {
			if(!iterator.hasNext()) {
				return 3.0F;
			}

			ireachentity = (IReachEntity)iterator.next();
		} while(!ireachentity.reachEntityItemMatches(itemstack));

		return ireachentity.getReachEntity(itemstack);
	}

	public static void versionDetect(String modname, int major, int minor, int revision) {
		if(disableVersionCheckCrash) {
			ReforgedHooks.touch();
			System.out.println(modname + ": Reforged version detect was called, but strict crashing is disabled. Expected version " + major + "." + minor + "." + revision);
		} else {
			if(major != 1) {
				MinecraftForge.killMinecraft(modname, "Reforged Major Version Mismatch, expecting " + major + ".x.x");
			} else if(minor != 0) {
				if(minor > 0) {
					MinecraftForge.killMinecraft(modname, "Reforged Too Old, need at least " + major + "." + minor + "." + revision);
				} else {
					System.out.println(modname + ": Reforged minor version mismatch, expecting " + major + "." + minor + ".x, may lead to unexpected behavior");
				}
			} else if(revision > 0) {
				MinecraftForge.killMinecraft(modname, "Reforged Too Old, need at least " + major + "." + minor + "." + revision);
			}

		}
	}

	public static void versionDetectStrict(String modname, int major, int minor, int revision) {
		if(disableVersionCheckCrash) {
			ReforgedHooks.touch();
			System.out.println(modname + ": Reforged version detect was called, but strict crashing is disabled. Expected version " + major + "." + minor + "." + revision);
		} else {
			if(major != 1) {
				MinecraftForge.killMinecraft(modname, "Reforged Major Version Mismatch, expecting " + major + ".x.x");
			} else if(minor != 0) {
				if(minor > 0) {
					MinecraftForge.killMinecraft(modname, "Reforged Too Old, need at least " + major + "." + minor + "." + revision);
				} else {
					MinecraftForge.killMinecraft(modname, "Reforged minor version mismatch, expecting " + major + "." + minor + ".x");
				}
			} else if(revision > 0) {
				MinecraftForge.killMinecraft(modname, "Reforged Too Old, need at least " + major + "." + minor + "." + revision);
			}

		}
	}
}
