package net.minecraft.src;

import java.util.Iterator;
import java.util.Map;

import net.mine_diver.aethermp.Core;
import net.minecraft.client.Minecraft;

public class mod_AetherMp extends BaseModMp {
	public static boolean isFireDefeated;
	public static final Core CORE = new Core();
	private BaseMod aetherInstance;
	
	@MLProp
	public static int idGuiEnchanter = 80;
	@MLProp
	public static int idGuiTreasureChest = 81;
	@MLProp
	public static int idGuiFreezer = 82;
	@MLProp
	public static int idGuiLore = 83;
	@MLProp
	public static int idGuiIncubator = 84;
	@MLProp
	public static int idEntityFloatingBlock = 80;
	@MLProp
	public static int idEntityMimic = 81;
	@MLProp
	public static int idEntityZephyr = 85;
	@MLProp
	public static int idEntitySheepuff = 86;
	@MLProp
	public static int idEntityAechorPlant = 88;
	@MLProp
	public static int idEntitySentry = 89;
	@MLProp
	public static int idEntityZephyrSnowball = 100;
	@MLProp
	public static int idEntityCloudParachute = 101;
	@MLProp
	public static int idEntityDartEnchanted = 102;
	@MLProp
	public static int idEntityDartGolden = 103;
	@MLProp
	public static int idEntityDartPoison = 104;
	@MLProp
	public static int idEntityAetherLightning = 105;
	@MLProp
	public static int idEntityLightningKnife = 106;
	@MLProp
	public static int idEntityNotchWave = 107;
	@MLProp
	public static int idEntityFlamingArrow = 108;
	@MLProp
	public static int idEntityMiniCloud = 109;
	@MLProp
	public static int idEntityFiroBall = 110;
	@MLProp
	public static int idEntityPoisonNeedle = 111;
	@MLProp
	public static int idEntitySlider = 112;
	@MLProp
	public static int idEntityPhyg = 113;
	@MLProp
	public static int idEntityFlyingCow = 114;
	@MLProp
	public static int idEntityMoa = 115;
	@MLProp
	public static int idEntityAerBunny = 116;
	@MLProp
	public static int idEntityHomeShot = 117;
	@MLProp
	public static int idEntityValkyrie = 118;
	@MLProp
	public static int idEntityWhirlwind = 119;
	@MLProp
	public static int idEntityCockatrice = 120;
	@MLProp
	public static int idEntitySwet = 121;
	@MLProp
	public static int idEntityFireMonster = 122;
	@MLProp
	public static int idEntityFireMinion = 123;
	@MLProp
	public static int idEntityAerwhale = 124;

	public mod_AetherMp() {
	}

	public String Name() {
		return "AetherMP";
	}

	public String Description() {
		return "Aether Multiplayer Port";
	}

	public String Version() {
		return "r1-1.6.2";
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

		CORE.postInit(this, this.aetherInstance);
	}

	public boolean OnTickInGUI(Minecraft minecraft, GuiScreen guiscreen) {
		return CORE.onTickInGUI(minecraft, guiscreen);
	}

	public boolean OnTickInGame(Minecraft minecraft) {
		return CORE.onTickInGame(minecraft, this.aetherInstance);
	}

	public void KeyboardEvent(KeyBinding event) {
		CORE.keyboardEvent(event, this.aetherInstance);
	}

	public GuiScreen HandleGUI(int ID) {
		return CORE.handleGui(ID);
	}

	public void HandlePacket(Packet230ModLoader packet) {
		CORE.handlePacket(packet);
	}

	public static class PackageAccess {
		public static class Item {
			public static int getIconIndex(net.minecraft.src.Item item) {
				return item.iconIndex;
			}
		}

		public static class EntityLiving {
			public static boolean getIsJumping(net.minecraft.src.EntityLiving entityliving) {
				return entityliving.isJumping;
			}

			public static void setFallDistance(net.minecraft.src.EntityLiving entityliving, float f) {
				entityliving.fallDistance = f;
			}

			public static float getMoveForward(net.minecraft.src.EntityLiving entityliving) {
				return entityliving.moveForward;
			}

			public static float getMoveStrafing(net.minecraft.src.EntityLiving entityliving) {
				return entityliving.moveStrafing;
			}

			public static void setMoveForward(net.minecraft.src.EntityLiving entityliving, float f) {
				entityliving.moveForward = f;
			}

			public static void setMoveStrafing(net.minecraft.src.EntityLiving entityliving, float f) {
				entityliving.moveStrafing = f;
			}
		}

		public static class GuiConnecting {
			public static NetClientHandler setNetClientHandler(net.minecraft.src.GuiConnecting guiconnecting, NetClientHandler netclienthandler) {
				return GuiConnecting.setNetClientHandler(guiconnecting, netclienthandler);
			}

			public static NetClientHandler getNetClientHandler(net.minecraft.src.GuiConnecting guiconnecting) {
				return GuiConnecting.getNetClientHandler(guiconnecting);
			}
		}

		public static class Entity {
			public static void setFallDistance(net.minecraft.src.Entity entity, float fallDistance) {
				entity.fallDistance = fallDistance;
			}

			public static boolean getInWater(net.minecraft.src.Entity entity) {
				return entity.inWater;
			}

			public static Random getRand(net.minecraft.src.Entity entity) {
				return entity.rand;
			}

			public static void setEntityFlag(net.minecraft.src.Entity entity, int ID, boolean flag) {
				entity.setEntityFlag(ID, flag);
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

		public static class World {
			public static ISaveHandler getSaveHandler(net.minecraft.src.World world) {
				return world.saveHandler;
			}
		}
	}
}
