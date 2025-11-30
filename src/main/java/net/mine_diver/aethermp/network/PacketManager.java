package net.mine_diver.aethermp.network;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.mine_diver.aethermp.entity.EntityAerbunnyMp;
import net.mine_diver.aethermp.entity.EntityCloudParachuteMp;
import net.mine_diver.aethermp.entity.EntityFireMonsterMp;
import net.mine_diver.aethermp.entity.EntityFlyingCowMp;
import net.mine_diver.aethermp.entity.EntityManager;
import net.mine_diver.aethermp.entity.EntityMoaMp;
import net.mine_diver.aethermp.entity.EntityPhygMp;
import net.mine_diver.aethermp.entity.EntitySliderMp;
import net.mine_diver.aethermp.entity.EntityValkyrieMp;
import net.mine_diver.aethermp.gui.GuiManager;
import net.mine_diver.aethermp.player.PlayerBaseAetherMp;
import net.mine_diver.aethermp.util.AchievementHandler;
import net.mine_diver.aethermp.util.AetherPoisonMp;
import net.minecraft.src.Achievement;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityAetherLightning;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.EntityProjectileBase;
import net.minecraft.src.EntitySlider;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.IAetherBoss;
import net.minecraft.src.ModLoader;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.StatList;
import net.minecraft.src.WorldClient;
import net.minecraft.src.mod_Aether;
import net.minecraft.src.mod_AetherMp;

public class PacketManager {
	public static final Map<Integer, Consumer<Packet230ModLoader>> handlers = new HashMap();

	public static void handlePacket(Packet230ModLoader packet) {
		if(packet.packetType != 0 || EntityManager.getEntityByID(packet.dataInt[0]) != null) {
			((Consumer)handlers.get(Integer.valueOf(packet.packetType))).accept(packet);
		}
	}

	static {
		handlers.put(Integer.valueOf(0), (packet) -> {
			ModLoader.getMinecraftInstance().theWorld.playSoundAtEntity(EntityManager.getEntityByID(packet.dataInt[0]), packet.dataString[0], packet.dataFloat[0], packet.dataFloat[1]);
		});
		handlers.put(Integer.valueOf(1), (packet) -> {
			double var10001 = (double)packet.dataFloat[0];
			double var10002 = (double)packet.dataFloat[1];
			double var10003 = (double)packet.dataFloat[2];
			String var10004 = packet.dataString[0];
			float var10005 = packet.dataFloat[3];
			ModLoader.getMinecraftInstance().theWorld.playSoundEffect(var10001, var10002, var10003, var10004, var10005, packet.dataFloat[4]);
		});
		handlers.put(Integer.valueOf(2), (packet) -> {
			EntityCloudParachuteMp.doCloudSmoke(ModLoader.getMinecraftInstance().thePlayer.worldObj, (EntityLiving)EntityManager.getEntityByID(packet.dataInt[0]), false);
		});
		handlers.put(Integer.valueOf(3), (packet) -> {
			GuiScreen guiscreen = GuiManager.handleGuiWithMeta(packet.dataInt[1], packet.dataInt[3]);
			if(guiscreen != null) {
				ModLoader.OpenGUI(ModLoader.getMinecraftInstance().thePlayer, guiscreen);
				ModLoader.getMinecraftInstance().thePlayer.craftingInventory.windowId = packet.dataInt[0];
			}

		});
		handlers.put(Integer.valueOf(4), (packet) -> {
			AchievementHandler.handleAchievement((Achievement)StatList.func_27361_a(packet.dataInt[0]), false);
		});
		handlers.put(Integer.valueOf(5), (packet) -> {
			WorldClient worldClient = (WorldClient)ModLoader.getMinecraftInstance().theWorld;
			double d = (double)packet.dataInt[1] / 32.0D;
			double d1 = (double)packet.dataInt[2] / 32.0D;
			double d2 = (double)packet.dataInt[3] / 32.0D;
			EntityAetherLightning entitylightningbolt = null;
			if(packet.dataInt[4] == 1) {
				entitylightningbolt = new EntityAetherLightning(worldClient, d, d1, d2);
			}

			if(entitylightningbolt != null) {
				entitylightningbolt.serverPosX = packet.dataInt[1];
				entitylightningbolt.serverPosY = packet.dataInt[2];
				entitylightningbolt.serverPosZ = packet.dataInt[3];
				entitylightningbolt.rotationYaw = 0.0F;
				entitylightningbolt.rotationPitch = 0.0F;
				entitylightningbolt.entityId = packet.dataInt[0];
				worldClient.addWeatherEffect(entitylightningbolt);
			}

		});
		handlers.put(Integer.valueOf(6), (packet) -> {
			mod_Aether.getPlayer().maxHealth = packet.dataInt[0];
		});
		handlers.put(Integer.valueOf(7), (packet) -> {
			AetherPoisonMp.afflictPoison();
		});
		handlers.put(Integer.valueOf(8), (packet) -> {
			AetherPoisonMp.curePoison();
		});
		handlers.put(Integer.valueOf(9), (packet) -> {
			Entity entity = EntityManager.getEntityByID(packet.dataInt[0]);
			if(entity instanceof EntityProjectileBase) {
				((EntityProjectileBase)entity).setArrowHeading((double)packet.dataFloat[0], (double)packet.dataFloat[1], (double)packet.dataFloat[2], packet.dataFloat[3], packet.dataFloat[4]);
			}

		});
		handlers.put(Integer.valueOf(10), (packet) -> {
			mod_Aether.currentBoss = packet.dataInt[0] == 0 ? null : (IAetherBoss)EntityManager.getEntityByID(packet.dataInt[1]);
			PlayerBaseAetherMp.fromMP = true;
		});
		handlers.put(Integer.valueOf(11), (packet) -> {
			if(ModLoader.getMinecraftInstance().gameSettings.fancyGraphics) {
				((EntitySlider)EntityManager.getEntityByID(packet.dataInt[0])).addSquirrelButts(packet.dataInt[1], packet.dataInt[2], packet.dataInt[3]);
			}

		});
		handlers.put(Integer.valueOf(12), (packet) -> {
			int var10001 = packet.dataInt[0];
			int var10002 = packet.dataInt[1];
			int var10003 = packet.dataInt[2];
			int var10004 = packet.dataInt[3];
			ModLoader.getMinecraftInstance().effectRenderer.addBlockDestroyEffects(var10001, var10002, var10003, var10004, packet.dataInt[4]);
		});
		handlers.put(Integer.valueOf(30), (packet) -> {
			EntityPlayerSP player = ModLoader.getMinecraftInstance().thePlayer;
			if(player.isRiding()) {
				Entity mount = player.ridingEntity;
				if(mount instanceof EntityMoaMp) {
					EntityMoaMp cow = (EntityMoaMp)mount;
					cow.jrem = packet.dataInt[0];
				} else if(mount instanceof EntityPhygMp) {
					EntityPhygMp cow1 = (EntityPhygMp)mount;
					cow1.jrem = packet.dataInt[0];
				} else if(mount instanceof EntityFlyingCowMp) {
					EntityFlyingCowMp cow2 = (EntityFlyingCowMp)mount;
					cow2.jrem = packet.dataInt[0];
				}

			}
		});
		handlers.put(Integer.valueOf(31), (packet) -> {
			String var10001 = packet.dataString[0];
			double var10002 = (double)packet.dataFloat[0];
			double var10003 = (double)packet.dataFloat[1];
			double var10004 = (double)packet.dataFloat[2];
			double var10005 = (double)packet.dataFloat[3];
			double var10006 = (double)packet.dataFloat[4];
			ModLoader.getMinecraftInstance().theWorld.spawnParticle(var10001, var10002, var10003, var10004, var10005, var10006, (double)packet.dataFloat[5]);
		});
		handlers.put(Integer.valueOf(32), (packet) -> {
			Entity ent = ((WorldClient)ModLoader.getMinecraftInstance().theWorld).func_709_b(packet.dataInt[0]);
			if(ent != null && ent instanceof EntityValkyrieMp) {
				EntityValkyrieMp valk = (EntityValkyrieMp)ent;
				valk.swingArm();
			}
		});
		handlers.put(Integer.valueOf(33), (packet) -> {
			Entity ent = ((WorldClient)ModLoader.getMinecraftInstance().theWorld).func_709_b(packet.dataInt[0]);
			if(ent != null && (ent instanceof EntityValkyrieMp || ent instanceof EntityFireMonsterMp || ent instanceof EntitySliderMp)) {
				if(ent instanceof EntityValkyrieMp) {
					EntityValkyrieMp slider = (EntityValkyrieMp)ent;
					slider.setBoss(true);
					slider.bossName = packet.dataString[0];
					slider.name = packet.dataString[0];
				} else if(ent instanceof EntityFireMonsterMp) {
					EntityFireMonsterMp slider1 = (EntityFireMonsterMp)ent;
					slider1.orgX = packet.dataInt[1];
					slider1.orgY = packet.dataInt[2];
					slider1.orgZ = packet.dataInt[3];
					slider1.health = packet.dataInt[4];
					slider1.name = packet.dataString[0];
				} else if(ent instanceof EntitySliderMp) {
					EntitySliderMp slider2 = (EntitySliderMp)ent;
					slider2.name = packet.dataString[0];
					slider2.getDataWatcher().updateObject(16, packet.dataString[1]);
				}

			}
		});
		handlers.put(Integer.valueOf(34), (packet) -> {
			EntityPlayerSP player = ModLoader.getMinecraftInstance().thePlayer;
			Entity ent = ((WorldClient)player.worldObj).func_709_b(packet.dataInt[0]);
			if(ent != null && ent instanceof EntityAerbunnyMp && (player.riddenByEntity == null || packet.dataInt[0] != player.riddenByEntity.entityId)) {
				EntityAerbunnyMp bunny = (EntityAerbunnyMp)ent;
				bunny.puffiness = packet.dataFloat[0];
			}
		});
		handlers.put(Integer.valueOf(36), (packet) -> {
			mod_AetherMp.isFireDefeated = (packet.dataInt[0] & 1) != 0;
		});
		handlers.put(Integer.valueOf(37), (packet) -> {
			mod_Aether.currentBoss = null;
		});
	}
}
