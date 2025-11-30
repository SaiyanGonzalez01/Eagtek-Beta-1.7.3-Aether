package net.mine_diver.aethermp.entity;

import net.minecraft.src.Entity;
import net.minecraft.src.ModLoader;
import net.minecraft.src.WorldClient;

public class EntityManager {
	public static Entity getEntityByID(int i) {
		return (Entity)(i == ModLoader.getMinecraftInstance().thePlayer.entityId ? ModLoader.getMinecraftInstance().thePlayer : ((WorldClient)ModLoader.getMinecraftInstance().theWorld).func_709_b(i));
	}
}
