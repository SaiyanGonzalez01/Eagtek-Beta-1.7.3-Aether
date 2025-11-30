package net.minecraft.src;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

import net.PeytonPlayz585.fileutils.File;

public class AetherNBT {
	public static void save(World world) {
	/*	try {
			String f = ((SaveHandler)world.saveHandler).getSaveDirectory()+"/aether_lore.dat";			
			if(!File.exists(f)) {
				ByteArrayOutputStream baos = new ByteArrayOutputStream();
				CompressedStreamTools.writeGzippedCompoundToOutputStream(new NBTTagCompound(), new DataOutputStream(baos));
				File.writeFile(f, baos.toByteArray());			
			}

			NBTTagCompound compound = CompressedStreamTools.func_1138_a(new DataInputStream(new ByteArrayInputStream(File.readFile(f))));
			compound.setBoolean("LoreOverworld", mod_Aether.hasLoreOverworld);
			compound.setBoolean("LoreNether", mod_Aether.hasLoreNether);
			compound.setBoolean("LoreAether", mod_Aether.hasLoreAether);

			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			CompressedStreamTools.writeGzippedCompoundToOutputStream(compound, new DataOutputStream(baos));
			File.writeFile(f, baos.toByteArray());			
		} catch (Exception var4) {
			var4.printStackTrace();
		}*/

	}

	public static void load(World world) {
		/*try {
			String f = ((SaveHandler)world.saveHandler).getSaveDirectory()+"/aether_lore.dat";			
			if(!File.exists(f)) {
				ByteArrayOutputStream baos = new ByteArrayOutputStream();
				CompressedStreamTools.writeGzippedCompoundToOutputStream(new NBTTagCompound(), new DataOutputStream(baos));
				File.writeFile(f, baos.toByteArray());			
			}

			NBTTagCompound compound = CompressedStreamTools.func_1138_a(new DataInputStream(new ByteArrayInputStream(File.readFile(f))));
			mod_Aether.hasLoreOverworld = compound.getBoolean("LoreOverworld");
			mod_Aether.hasLoreNether = compound.getBoolean("LoreNether");
			mod_Aether.hasLoreAether = compound.getBoolean("LoreAether");
		} catch (Exception var4) {
			var4.printStackTrace();
		}*/
	}

	public static String GetWorldSaveLocation(World world) {
		return world.saveHandler instanceof SaveHandler ? ((SaveHandler)world.saveHandler).getSaveDirectory() : null;
	}
}
