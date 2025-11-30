package net.mine_diver.aethermp;

import java.util.Iterator;
import java.util.Map;

import net.PeytonPlayz585.opengl.GL11;
import net.mine_diver.aethermp.entity.EntityMoaMp;
import net.mine_diver.aethermp.gui.GuiManager;
import net.mine_diver.aethermp.item.ItemManager;
import net.mine_diver.aethermp.network.PacketManager;
import net.mine_diver.aethermp.player.OtherPlayerMPAPI;
import net.mine_diver.aethermp.player.OtherPlayerMPBaseAether;
import net.mine_diver.aethermp.player.PlayerBaseAetherMp;
import net.mine_diver.aethermp.proxy.GuiIngameAetherMp;
import net.mine_diver.aethermp.util.AchievementHandler;
import net.mine_diver.aethermp.util.AetherPoisonMp;
import net.minecraft.client.Minecraft;
import net.minecraft.src.AetherAchievements;
import net.minecraft.src.AetherItems;
import net.minecraft.src.BaseMod;
import net.minecraft.src.BaseModMp;
import net.minecraft.src.EntityMoa;
import net.minecraft.src.EntityOtherPlayerMP;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.GuiInventory;
import net.minecraft.src.GuiInventoryMoreSlots;
import net.minecraft.src.GuiMainMenu;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.InventoryAether;
import net.minecraft.src.ItemStack;
import net.minecraft.src.KeyBinding;
import net.minecraft.src.MoaColour;
import net.minecraft.src.ModLoader;
import net.minecraft.src.ModLoaderMp;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.PlayerAPI;
import net.minecraft.src.PlayerBaseAether;
import net.minecraft.src.ScaledResolution;
import net.minecraft.src.Tessellator;
import net.minecraft.src.mod_Aether;
import net.minecraft.src.mod_AetherMp;

public class Core {
	private boolean firstTick = true;
	private boolean jumpBoosted;
	private long clock;
	private KeyBinding key_loreGain;

	public void postInit(BaseModMp mod, BaseMod aetherInstance) {
		ModLoader.SetInGameHook(aetherInstance, false, false);
		ModLoader.SetInGUIHook(mod, true, false);
		ModLoader.SetInGameHook(mod, true, false);

		for(int e = 0; e < PlayerAPI.playerBaseClasses.size(); ++e) {
			if(PlayerAPI.playerBaseClasses.get(e).equals(PlayerBaseAether.class)) {
				PlayerAPI.playerBaseClasses.set(e, PlayerBaseAetherMp.class);
			}
		}

		GuiManager.registerGuis(mod);
		ItemManager.fixItems();

		OtherPlayerMPAPI.RegisterPlayerBase(OtherPlayerMPBaseAether.class);

		try {
			Map var5 = ModLoader.keyList.get(aetherInstance);
			this.key_loreGain = ((mod_Aether)aetherInstance).key_loreGain;
			ModLoader.RegisterKey(mod, this.key_loreGain, ((boolean[])var5.get(this.key_loreGain))[0]);
			var5.remove(this.key_loreGain);
		} catch (Exception var4) {
			throw new RuntimeException(var4);
		}
	}

	public boolean onTickInGUI(Minecraft minecraft, GuiScreen guiscreen) {
		if(guiscreen instanceof GuiMainMenu && !(minecraft.ingameGUI instanceof GuiIngameAetherMp)) {
			minecraft.ingameGUI = new GuiIngameAetherMp(minecraft);
		}

		return true;
	}

	public boolean onTickInGame(Minecraft minecraft, BaseMod aetherInstance) {
		EntityPlayerSP player = minecraft.thePlayer;
		if(player.worldObj.multiplayerWorld) {
			if(player.isRiding() && player.ridingEntity instanceof EntityMoa) {
				this.renderJumps();
			}

			if(mod_Aether.getCurrentDimension() == 3) {
				AchievementHandler.handleAchievement(AetherAchievements.enterAether, true);
			}

			if(!(minecraft.ingameGUI instanceof GuiIngameAetherMp)) {
				minecraft.ingameGUI = new GuiIngameAetherMp(minecraft);
			}

			if(ModLoader.isGUIOpen(null)) {
				((mod_Aether)aetherInstance).renderHearts();
			}

			if(minecraft.currentScreen instanceof GuiInventory) {
				minecraft.displayGuiScreen(new GuiInventoryMoreSlots(minecraft.thePlayer));
			}

			AetherPoisonMp.tickRender(minecraft);
			((mod_Aether)aetherInstance).renderBossHP();;
			long time = minecraft.theWorld.getWorldTime();
			if(this.clock != time) {
				InventoryAether inv = mod_Aether.getPlayer(player).inv;
				if(player.inventory.armorInventory[3] != null && player.inventory.armorInventory[3].itemID == AetherItems.PhoenixHelm.shiftedIndex && player.inventory.armorInventory[2] != null && player.inventory.armorInventory[2].itemID == AetherItems.PhoenixBody.shiftedIndex && player.inventory.armorInventory[1] != null && player.inventory.armorInventory[1].itemID == AetherItems.PhoenixLegs.shiftedIndex && player.inventory.armorInventory[0] != null && player.inventory.armorInventory[0].itemID == AetherItems.PhoenixBoots.shiftedIndex && inv.slots[6] != null && inv.slots[6].itemID == AetherItems.PhoenixGlove.shiftedIndex) {
					player.fire = 0;
					if(!GuiMainMenu.mmactive) {
						player.worldObj.spawnParticle("flame", player.posX + player.getRandom().nextGaussian() / 5.0D, player.posY - 0.5D + player.getRandom().nextGaussian() / 5.0D, player.posZ + player.getRandom().nextGaussian() / 3.0D, 0.0D, 0.0D, 0.0D);
					}
				}

				Iterator var7 = OtherPlayerMPAPI.playerBases.keySet().iterator();

				while(var7.hasNext()) {
					EntityOtherPlayerMP otherplayer = (EntityOtherPlayerMP)var7.next();
					ItemStack[] otherinv = getPlayer(otherplayer).inv;
					if(otherplayer.inventory.armorInventory[3] != null && otherplayer.inventory.armorInventory[3].itemID == AetherItems.PhoenixHelm.shiftedIndex && otherplayer.inventory.armorInventory[2] != null && otherplayer.inventory.armorInventory[2].itemID == AetherItems.PhoenixBody.shiftedIndex && otherplayer.inventory.armorInventory[1] != null && otherplayer.inventory.armorInventory[1].itemID == AetherItems.PhoenixLegs.shiftedIndex && otherplayer.inventory.armorInventory[0] != null && otherplayer.inventory.armorInventory[0].itemID == AetherItems.PhoenixBoots.shiftedIndex && otherinv[1] != null && otherinv[1].itemID == AetherItems.PhoenixGlove.shiftedIndex) {
						otherplayer.fire = 0;
						otherplayer.worldObj.spawnParticle("flame", otherplayer.posX + mod_AetherMp.PackageAccess.Entity.getRand(otherplayer).nextGaussian() / 5.0D, otherplayer.posY + mod_AetherMp.PackageAccess.Entity.getRand(otherplayer).nextGaussian() / 5.0D + 1.0D, otherplayer.posZ + mod_AetherMp.PackageAccess.Entity.getRand(otherplayer).nextGaussian() / 3.0D, 0.0D, 0.0D, 0.0D);
					}
				}

				if(player.inventory.armorInventory[3] != null && player.inventory.armorInventory[3].itemID == AetherItems.GravititeHelmet.shiftedIndex && player.inventory.armorInventory[2] != null && player.inventory.armorInventory[2].itemID == AetherItems.GravititeBodyplate.shiftedIndex && player.inventory.armorInventory[1] != null && player.inventory.armorInventory[1].itemID == AetherItems.GravititePlatelegs.shiftedIndex && player.inventory.armorInventory[0] != null && player.inventory.armorInventory[0].itemID == AetherItems.GravititeBoots.shiftedIndex && inv.slots[6] != null && inv.slots[6].itemID == AetherItems.GravititeGlove.shiftedIndex && mod_AetherMp.PackageAccess.EntityLiving.getIsJumping(player) && !this.jumpBoosted) {
					player.motionY = 1.0D;
					this.jumpBoosted = true;
				}

				if(!mod_AetherMp.PackageAccess.EntityLiving.getIsJumping(player) && player.onGround) {
					this.jumpBoosted = false;
				}

				if(inv.slots[3] != null && inv.slots[3].itemID == AetherItems.IronBubble.shiftedIndex || inv.slots[7] != null && inv.slots[7].itemID == AetherItems.IronBubble.shiftedIndex) {
					player.air = 20;
				}

				if((inv.slots[3] != null && inv.slots[3].itemID == AetherItems.GoldenFeather.shiftedIndex || inv.slots[7] != null && inv.slots[7].itemID == AetherItems.GoldenFeather.shiftedIndex) && !player.onGround && player.motionY < 0.0D && !mod_AetherMp.PackageAccess.Entity.getInWater(player)) {
					player.motionY *= 0.6D;
				}

				if(inv.slots[1] != null && inv.slots[1].itemID == AetherItems.AgilityCape.shiftedIndex) {
					player.stepHeight = 1.0F;
				} else {
					player.stepHeight = 0.5F;
				}

				this.clock = time;
			}

			return true;
		} else {
			return aetherInstance.OnTickInGame(minecraft);
		}
	}

	public void keyboardEvent(KeyBinding event, BaseMod aetherInstance) {
		if(event.equals(this.key_loreGain) && ModLoader.getMinecraftInstance().thePlayer.worldObj.multiplayerWorld) {
			//if(!Keyboard.areRepeatEventsEnabled()) {
				ModLoaderMp.SendKey(ModLoaderMp.GetModInstance(mod_AetherMp.class), 0);
			//}
		} else {
			aetherInstance.KeyboardEvent(event);
		}

	}

	private void renderJumps() {
		Minecraft mc = ModLoader.getMinecraftInstance();
		if(mc.thePlayer.ridingEntity instanceof EntityMoa) {
			if(mc.playerController.shouldDrawHUD() && mc.inGameHasFocus) {
				ScaledResolution scaledresolution = new ScaledResolution(mc.gameSettings, mc.displayWidth, mc.displayHeight);
				EntityMoaMp moa = (EntityMoaMp)mc.thePlayer.ridingEntity;
				int width = scaledresolution.getScaledWidth();
				int height = scaledresolution.getScaledHeight();
				GL11.glBindTexture(GL11.GL_TEXTURE_2D, mc.renderEngine.getTexture("/aether/gui/jumps.png"));
				GL11.glEnable(GL11.GL_BLEND);
				GL11.glBlendFunc(GL11.GL_ONE_MINUS_DST_COLOR, GL11.GL_ONE_MINUS_SRC_COLOR);
				GL11.glColor3f(1.0F, 1.0F, 1.0F);
				GL11.glDisable(GL11.GL_BLEND);

				for(int jump = 0; jump < MoaColour.getColour(moa.getColor()).jumps; ++jump) {
					int yPos = height - 44;
					int xPos = width / 2 + 1 + 9 * (jump + 1);
					if(jump < moa.jrem) {
						this.drawTexturedModalRect(xPos, yPos, 0, 0, 9, 11);
					} else {
						this.drawTexturedModalRect(xPos, yPos, 10, 0, 9, 11);
					}
				}
			}

			GL11.glDisable(GL11.GL_BLEND);
		}
	}

	public void drawTexturedModalRect(int i, int j, int k, int l, int i1, int j1) {
		float f = 0.00390625F;
		float f1 = 0.00390625F;
		Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.addVertexWithUV((double)(i + 0), (double)(j + j1), -90.0D, (double)((float)(k + 0) * f), (double)((float)(l + j1) * f1));
		tessellator.addVertexWithUV((double)(i + i1), (double)(j + j1), -90.0D, (double)((float)(k + i1) * f), (double)((float)(l + j1) * f1));
		tessellator.addVertexWithUV((double)(i + i1), (double)(j + 0), -90.0D, (double)((float)(k + i1) * f), (double)((float)(l + 0) * f1));
		tessellator.addVertexWithUV((double)(i + 0), (double)(j + 0), -90.0D, (double)((float)(k + 0) * f), (double)((float)(l + 0) * f1));
		tessellator.draw();
	}

	public GuiScreen handleGui(int ID) {
		return GuiManager.handleGui(ID);
	}

	public void handlePacket(Packet230ModLoader packet) {
		PacketManager.handlePacket(packet);
	}

	public static OtherPlayerMPBaseAether getPlayer(EntityPlayer entityplayer) {
		return (OtherPlayerMPBaseAether)OtherPlayerMPAPI.getPlayerBase((EntityOtherPlayerMP)entityplayer, OtherPlayerMPBaseAether.class);
	}
}
