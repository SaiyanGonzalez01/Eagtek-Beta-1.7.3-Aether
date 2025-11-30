package meefy.aetherexpansion.player;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

import com.kcx.eagler.Reflectable;

import meefy.aetherexpansion.achievements.AetherExpansionAchievements;
import meefy.aetherexpansion.entities.EntityOrangeMoa;
import meefy.aetherexpansion.util.Aerplosion;
import net.minecraft.client.Minecraft;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.AetherItems;
import net.minecraft.src.Block;
import net.minecraft.src.CompressedStreamTools;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityItem;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.IReach;
import net.minecraft.src.ISaveHandler;
import net.minecraft.src.InventoryAether;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ModLoader;
import net.minecraft.src.ModLoaderMp;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.PlayerAPI;
import net.minecraft.src.PlayerBase;
import net.minecraft.src.PlayerBaseAether;
import net.minecraft.src.PlayerBaseSAPI;
import net.minecraft.src.Random;
import net.minecraft.src.SAPI;
import net.minecraft.src.SaveHandler;
import net.minecraft.src.ScaledResolution;
import net.minecraft.src.Tessellator;
import net.minecraft.src.World;
import net.minecraft.src.mod_Aether;
import net.minecraft.src.mod_AetherExpansion;
import net.minecraft.src.reforged.IReachEntity;
import net.minecraft.src.reforged.Reforged;
import net.PeytonPlayz585.fileutils.File;
import net.PeytonPlayz585.input.Keyboard;
import net.PeytonPlayz585.opengl.*;

public class PlayerBaseAetherExpansion extends PlayerBase implements IReach, IReachEntity {
	private static List<IReach> reaches;
	private static List<IReachEntity> reachesEntity;
	Minecraft minecraft = this.player.getMc();
	public static int minetick;
	public static int healTick;
	public static int phoenixTick;
	public static int sentryTick;
	public static int unholySwordTick;
	public static int time;
	public int time2 = 0;
	public static int unholyBowTick;
	public static boolean talk;
	public boolean talk2 = false;
	public static boolean healReady;
	public static boolean sentryReady;
	public static boolean ready;
	public static boolean phoenixReady;
	public static boolean hasJumped;
	public static boolean luckyUsed;
	public static boolean unholySwordReady;
	public static boolean unholyBowReady;
	public static boolean isKeyDown;
	public static boolean healReadySpoke;
	public boolean shieldState = true;
	private int ticks = 0;
	public int fly = 0;
	private int space = 0;
	public boolean spaceHeld = false;
	public boolean sentryReadyTalk = true;
	private boolean hasDropped = false;
	public int shieldRandomTick = 0;
	public int luckyRandomTick = 0;
	public int flameRandomTick = 0;
	public boolean shieldRandomReady = false;
	public boolean luckyRandomReady = false;
	public boolean flameRandomReady = false;
	public boolean isMoaGUI = false;
	private int moaTick = 0;
	private boolean moaTalk = false;

	@Reflectable
	public static PlayerBaseAetherExpansion init(EntityPlayerSP p) {return new PlayerBaseAetherExpansion(p);}

	public PlayerBaseAetherExpansion(EntityPlayerSP p) {
		super(p);
		SAPI.reachAdd(this);
		Reforged.reachAdd(this);
	}

	public boolean isLucky() {
		PlayerBaseAether playerBase = (PlayerBaseAether)PlayerAPI.getPlayerBase(this.player, PlayerBaseAether.class);
		return playerBase.inv.slots[0] != null && playerBase.inv.slots[0].itemID == mod_AetherExpansion.itemLuckyPendant.shiftedIndex && playerBase.inv.slots[0].getItemDamage() < 50;
	}

	public boolean hasSentry() {
		PlayerBaseAether playerBase = (PlayerBaseAether)PlayerAPI.getPlayerBase(this.player, PlayerBaseAether.class);
		return playerBase.inv.slots[2] != null && playerBase.inv.slots[2].itemID == mod_AetherExpansion.itemSentryShield.shiftedIndex;
	}

	public boolean hasShield() {
		PlayerBaseAether playerBase = (PlayerBaseAether)PlayerAPI.getPlayerBase(this.player, PlayerBaseAether.class);
		return playerBase.inv.slots[2] != null;
	}

	public boolean isFlame() {
		PlayerBaseAether playerBase = (PlayerBaseAether)PlayerAPI.getPlayerBase(this.player, PlayerBaseAether.class);
		return playerBase.inv.slots[3] != null && playerBase.inv.slots[3].itemID == mod_AetherExpansion.itemFlameGem.shiftedIndex || playerBase.inv.slots[7] != null && playerBase.inv.slots[7].itemID == mod_AetherExpansion.itemFlameGem.shiftedIndex;
	}

	private boolean hasResurrection() {
		PlayerBaseAether playerBase = (PlayerBaseAether)PlayerAPI.getPlayerBase(this.player, PlayerBaseAether.class);
		return playerBase.inv.slots[0] != null && playerBase.inv.slots[0].itemID == mod_AetherExpansion.itemResurrectionPendant.shiftedIndex;
	}

	private void doRandomAbilities() {
		if(this.hasShield()) {
			if(this.shieldRandomTick == 60) {
				this.shieldRandomReady = true;
				this.shieldRandomTick = 0;
			} else if(!this.shieldRandomReady) {
				++this.shieldRandomTick;
			}
		}

		if(this.isLucky()) {
			if(this.luckyRandomTick == 60) {
				this.luckyRandomReady = true;
				this.luckyRandomTick = 0;
			} else if(!this.luckyRandomReady) {
				++this.luckyRandomTick;
			}
		}

		if(this.isFlame()) {
			if(this.flameRandomTick == 60) {
				this.flameRandomReady = true;
				this.flameRandomTick = 0;
			} else if(!this.flameRandomReady) {
				++this.flameRandomTick;
			}
		}

	}

	public void renderJumps() {
		PlayerBaseAether playerBase = (PlayerBaseAether)PlayerAPI.getPlayerBase(this.player, PlayerBaseAether.class);
		Minecraft mc = ModLoader.getMinecraftInstance();
		if(mc.playerController.shouldDrawHUD() && mc.inGameHasFocus) {
			ScaledResolution scaledresolution = new ScaledResolution(mc.gameSettings, mc.displayWidth, mc.displayHeight);
			int width = scaledresolution.getScaledWidth();
			int height = scaledresolution.getScaledHeight();
			GL11.glBindTexture(GL11.GL_TEXTURE_2D, mc.renderEngine.getTexture("/meefy/aetherexpansion/other/AerJump.png"));
			GL11.glEnable(GL11.GL_BLEND);
			GL11.glBlendFunc(GL11.GL_ONE_MINUS_DST_COLOR, GL11.GL_ONE_MINUS_SRC_COLOR);
			GL11.glColor3f(1.0F, 1.0F, 1.0F);
			GL11.glDisable(GL11.GL_BLEND);
			int damage = playerBase.inv.slots[1].getItemDamage();
			boolean display;
			if(damage == 50) {
				display = false;
			} else if(damage == 49) {
				display = true;
			} else if(damage == 48) {
				display = true;
			} else {
				display = true;
			}

			int yPos = height - 44;
			int xPos1 = width / 2 + 1 + 9;
			int xPos2 = width / 2 + 1 + 18;
			int xPos3 = width / 2 + 1 + 27;
			if(this.fly >= 1 && damage <= 50) {
				this.drawTexturedModalRect(xPos1, yPos, 0, 0, 9, 11);
			} else {
				this.drawTexturedModalRect(xPos1, yPos, 10, 0, 9, 11);
			}

			if(this.fly >= 2 && damage <= 49) {
				this.drawTexturedModalRect(xPos2, yPos, 0, 0, 9, 11);
			} else {
				this.drawTexturedModalRect(xPos2, yPos, 10, 0, 9, 11);
			}

			if(this.fly >= 3 && damage <= 48) {
				this.drawTexturedModalRect(xPos3, yPos, 0, 0, 9, 11);
			} else {
				this.drawTexturedModalRect(xPos3, yPos, 10, 0, 9, 11);
			}
		}

		GL11.glDisable(GL11.GL_BLEND);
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

	public boolean attackTargetEntityWithCurrentItem(Entity entity) {
		if(this.isFlame() && !(entity instanceof EntityPlayer)) {
			int i = (new Random()).nextInt(20);
			if(i == 1 && entity.fire < 160) {
				entity.fire = 160;
			}
		}

		return false;
	}

	public boolean moveEntity(double d3, double d4, double d5) {
		PlayerBaseAether playerBase = (PlayerBaseAether)PlayerAPI.getPlayerBase(this.player, PlayerBaseAether.class);
		if(playerBase.inv.slots[4] != null && playerBase.inv.slots[4].itemID == mod_AetherExpansion.itemSpeedRing.shiftedIndex || playerBase.inv.slots[5] != null && playerBase.inv.slots[5].itemID == mod_AetherExpansion.itemSpeedRing.shiftedIndex) {
			if(this.minecraft.thePlayer.onGround) {
				int var10001 = (int)this.player.posX;
				int var10002 = (int)(this.player.posY - 2.0D);
				int i = ModLoader.getMinecraftInstance().theWorld.getBlockId(var10001, var10002, (int)this.player.posZ);
				if(i == Block.ice.blockID) {
					this.minecraft.thePlayer.motionX *= (double)1.1F;
					this.minecraft.thePlayer.motionZ *= (double)1.1F;
				} else if(i != AetherBlocks.Quicksoil.blockID && i != AetherBlocks.QuicksoilGlass.blockID) {
					if(!mod_AetherExpansion.isInWater(this.player)) {
						this.minecraft.thePlayer.motionX *= (double)1.45F;
						this.minecraft.thePlayer.motionZ *= (double)1.45F;
					} else {
						this.minecraft.thePlayer.motionX *= (double)1.15F;
						this.minecraft.thePlayer.motionZ *= (double)1.15F;
					}
				} else {
					this.minecraft.thePlayer.motionX *= 1.0500000238418579D;
					this.minecraft.thePlayer.motionZ *= 1.0500000238418579D;
				}
			} else if(mod_AetherExpansion.isInWater(this.player)) {
				this.minecraft.thePlayer.motionX *= (double)1.15F;
				this.minecraft.thePlayer.motionZ *= (double)1.15F;
			} else if(!this.minecraft.thePlayer.onGround) {
				this.minecraft.thePlayer.motionX *= 1.044999976158142D;
				this.minecraft.thePlayer.motionZ *= 1.044999976158142D;
			}
		}

		return false;
	}

	public boolean attackEntityFrom(Entity entity, int i) {
		ItemStack[] aeinv = mod_Aether.getPlayer(this.player).inv.slots;
		int next;
		if(this.hasSentry() && !this.player.isRiding() && this.shieldRandomReady && this.shieldState && entity != null && !(entity instanceof EntityPlayer) && aeinv[2].getItemDamage() < 50) {
			next = (new Random()).nextInt(20);
			if(next == 1 || next == 2 || next == 3) {
				this.shieldRandomReady = false;
				aeinv[2].damageItem(1, this.player);
				Aerplosion aerplosion = new Aerplosion(this.player.worldObj, this.player, (new Double(this.player.posX)).doubleValue(), (new Double(this.player.posY)).doubleValue(), (new Double(this.player.posZ)).doubleValue(), 2.5F);
				aerplosion.isFlaming = false;
				aerplosion.doExplosionA();
				aerplosion.doExplosionB(true);
				return true;
			}
		}

		if(this.isLucky() && this.luckyRandomReady && entity == null) {
			next = (new Random()).nextInt(20);
			if(next == 1 || next == 2 || next == 3) {
				this.luckyRandomReady = false;
				aeinv[0].damageItem(1, this.player);
				return true;
			}
		}

		if(aeinv[2] != null && aeinv[2].itemID == mod_AetherExpansion.itemAerShield.shiftedIndex && this.shieldState && this.shieldRandomReady && entity != null && !(entity instanceof EntityPlayer) && aeinv[2].getItemDamage() < 60) {
			next = (new Random()).nextInt(4);
			if(next == 1) {
				this.shieldRandomReady = false;
				++entity.motionY;
				aeinv[2].damageItem(1, this.player);
			}
		}

		if(aeinv[2] != null && aeinv[2].itemID == mod_AetherExpansion.itemJebShield.shiftedIndex && this.shieldState && this.shieldRandomReady && entity != null && !(entity instanceof EntityPlayer) && aeinv[2].getItemDamage() < 50) {
			next = (new Random()).nextInt(5);
			if(next == 1) {
				this.shieldRandomReady = false;
				aeinv[2].damageItem(1, this.player);
				entity.attackEntityFrom(this.player, i * 4);
				return true;
			}
		}

		if(this.isFlame() && entity != null && !(entity instanceof EntityPlayer) && this.flameRandomReady) {
			next = (new Random()).nextInt(8);
			if(next == 1 && entity.fire < 200) {
				this.flameRandomReady = false;
				entity.fire = 200;
				return false;
			}
		}

		return false;
	}

	public boolean onLivingUpdate() {
		this.doRandomAbilities();
		this.moaTalk();
		if(!this.player.worldObj.multiplayerWorld) {
			InventoryAether aeinv = mod_Aether.getPlayer(this.player).inv;
			boolean world = false;
			if(aeinv.slots[3] != null && aeinv.slots[3].itemID == AetherItems.RegenerationStone.shiftedIndex || aeinv.slots[7] != null && aeinv.slots[7].itemID == AetherItems.RegenerationStone.shiftedIndex) {
				world = true;
			}

			if(this.ticks % 200 == 0 && this.player.health < mod_Aether.getPlayer(this.player).maxHealth && (aeinv.slots[3] != null && aeinv.slots[3].itemID == mod_AetherExpansion.itemHealMatrix.shiftedIndex && !world || aeinv.slots[7] != null && aeinv.slots[7].itemID == mod_AetherExpansion.itemHealMatrix.shiftedIndex && !world)) {
				this.player.heal(2);
			}

			++this.ticks;
		}

		ItemStack[] var5 = mod_Aether.getPlayer(this.player).inv.slots;
		World var6 = ModLoader.getMinecraftInstance().theWorld;
		Packet230ModLoader seconds;
		if(!this.player.isRiding() && var5[1] != null && var5[1].itemID == mod_AetherExpansion.itemAerCape.shiftedIndex) {
			if(this.space > 0 && this.player.getJumping() && this.fly != 0 && !this.spaceHeld) {
				if(var5[1].getItemDamage() >= 51) {
					if(var5[1].getItemDamage() >= 51 && this.player.riddenByEntity == null) {
						this.player.addChatMessage("Insufficient durability!");
					}
				} else {
					if(this.fly == 3 || this.fly == 2 || this.fly == 1) {
						var5[1].damageItem(1, this.player);
						seconds = new Packet230ModLoader();
						seconds.packetType = 12;
						seconds.dataInt = new int[]{var5[1].getItemDamage()};
						ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), seconds);
					}

					this.player.motionY = 1.0D;
					--this.fly;
					seconds = new Packet230ModLoader();
					seconds.packetType = 13;
					seconds.dataInt = new int[]{this.fly};
					ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), seconds);
				}
			}

			if(var5[1].getItemDamage() < 51) {
				mod_AetherExpansion.setFallDistance(this.player, 0.0F);
			}
		}

		/*TODO if(Keyboard.getEventKey() == Keyboard.KEY_SPACE && ModLoader.getMinecraftInstance().currentScreen == null) {
			this.spaceHeld = true;
			++this.space;
			hasJumped = true;
		}*/

		if(!this.player.onGround) {
			this.space = 1;
		}

		if(!mod_AetherExpansion.isJumping(this.player) && this.player.onGround) {
			this.fly = 3;
			this.space = 0;
			hasJumped = false;
			seconds = new Packet230ModLoader();
			seconds.packetType = 13;
			seconds.dataInt = new int[]{this.fly};
			ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), seconds);
		}

		if(!this.player.onGround && this.fly == 3 && this.isGrav() && !hasJumped) {
			this.fly = 4;
			seconds = new Packet230ModLoader();
			seconds.packetType = 13;
			seconds.dataInt = new int[]{this.fly};
			ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), seconds);
		}

		if(!mod_AetherExpansion.isJumping(this.player)) {
			this.spaceHeld = false;
		}

		if(!var6.multiplayerWorld) {
			if(phoenixTick / 60 == 1) {
				phoenixReady = true;
			} else {
				++phoenixTick;
			}

			if(minetick / 200 == 1) {
				ready = true;
			} else {
				++minetick;
			}
		}

		if(unholySwordTick / 60 == 1) {
			unholySwordReady = true;
		} else {
			++unholySwordTick;
		}

		if(unholyBowTick / 20 == 1) {
			unholyBowReady = true;
		} else {
			++unholyBowTick;
		}

		int var7;
		if(healTick / 100 == 1) {
			healReady = true;
			healTick = 0;

			for(var7 = 0; var7 < this.player.inventory.getSizeInventory(); ++var7) {
				ItemStack display = this.player.inventory.getStackInSlot(var7);
				if(display != null && !healReadySpoke && !var6.multiplayerWorld && (display.itemID == mod_AetherExpansion.itemStrongHealStaff.shiftedIndex || display.itemID == mod_AetherExpansion.itemWeakHealStaff.shiftedIndex)) {
					this.player.addChatMessage("Heal Staff is off cooldown!");
					healReadySpoke = true;
				}
			}
		} else if(!healReady) {
			++healTick;
		}

		if(this.hasSentry() && var5[2].getItemDamage() < 50) {
			if(sentryTick / 500 == 1) {
				sentryReady = true;
			} else {
				++sentryTick;
			}
		} else {
			sentryReady = false;
			sentryTick = 0;
			this.sentryReadyTalk = true;
		}

		if(luckyUsed) {
			luckyUsed = false;
			var5[0].damageItem(1, this.player);
		}

		if(time / 20 == 1) {
			talk = true;
		} else {
			++time;
		}

		if(this.time2 / 20 == 1) {
			this.talk2 = true;
		} else {
			++this.time2;
		}

		if(Keyboard.isKeyDown(mod_AetherExpansion.keyShieldEnable.keyCode) && this.hasShield() && ModLoader.getMinecraftInstance().currentScreen == null) {
			if(this.shieldState && this.talk2 && !var6.multiplayerWorld) {
				this.shieldState = false;
				this.talk2 = false;
				this.time2 = 0;
				this.player.addChatMessage("Shield has been disabled");
			} else if(!this.shieldState && this.talk2 && !var6.multiplayerWorld) {
				this.shieldState = true;
				this.talk2 = false;
				this.time2 = 0;
				this.player.addChatMessage("Shield has been enabled");
			}

			if(var6.multiplayerWorld) {
				ModLoaderMp.SendKey(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), 13);
			}
		}

		if(this.player.isRiding() && this.player.ridingEntity instanceof EntityOrangeMoa && Keyboard.isKeyDown(mod_AetherExpansion.keyOrangeMoa.keyCode) && this.moaTalk && this.minecraft.currentScreen == null) {
			this.moaTalk = false;
			this.isMoaGUI = !this.isMoaGUI;
		}

		if(!var6.multiplayerWorld && this.shieldState && sentryReady && this.sentryReadyTalk && this.hasSentry() && var5[2].getItemDamage() < 50) {
			this.sentryReadyTalk = false;
			this.player.addChatMessage("Sentry Shield is ready!");
		}

		if(ModLoader.getMinecraftInstance().currentScreen == null && !this.player.isRiding() && Keyboard.isKeyDown(mod_AetherExpansion.keySentryShield.keyCode) && this.hasSentry()) {
			if(talk && var6.multiplayerWorld) {
				ModLoaderMp.SendKey(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), 10);
				talk = false;
				time = 0;
			}

			if(!var6.multiplayerWorld) {
				if(this.shieldState && sentryReady && var5[2].getItemDamage() < 50) {
					Aerplosion var11 = new Aerplosion(this.player.worldObj, this.player, (new Double(this.player.posX)).doubleValue(), (new Double(this.player.posY)).doubleValue(), (new Double(this.player.posZ)).doubleValue(), 2.5F);
					var11.isFlaming = false;
					var11.doExplosionA();
					var11.doExplosionB(true);
					var5[2].damageItem(1, this.player);
					sentryReady = false;
					sentryTick = 0;
					this.sentryReadyTalk = true;
				} else if(talk && this.shieldState && var5[2].getItemDamage() < 50) {
					var7 = sentryTick / 20;
					int var8 = 25 - var7;
					if(Math.round((float)var8) != 25) {
						this.player.addChatMessage("You must wait seconds " + var8 + " seconds before doing that.");
						boolean var10 = false;
						boolean var9 = false;
					}

					talk = false;
					time = 0;
				} else if(var5[2].getItemDamage() >= 50 && talk && this.shieldState) {
					this.player.addChatMessage("Insufficient durability!");
					talk = false;
					time = 0;
				}
			}
		}

		return false;
	}

	private boolean isGrav() {
		PlayerBaseAether playerBase = (PlayerBaseAether)PlayerAPI.getPlayerBase(this.player, PlayerBaseAether.class);
		return this.player.inventory.armorInventory[3] != null && this.player.inventory.armorInventory[3].itemID == AetherItems.GravititeHelmet.shiftedIndex && this.player.inventory.armorInventory[2] != null && this.player.inventory.armorInventory[2].itemID == AetherItems.GravititeBodyplate.shiftedIndex && this.player.inventory.armorInventory[1] != null && this.player.inventory.armorInventory[1].itemID == AetherItems.GravititePlatelegs.shiftedIndex && this.player.inventory.armorInventory[0] != null && this.player.inventory.armorInventory[0].itemID == AetherItems.GravititeBoots.shiftedIndex && playerBase.inv.slots[6] != null && playerBase.inv.slots[6].itemID == AetherItems.GravititeGlove.shiftedIndex;
	}

	private void moaTalk() {
		if(this.moaTick < 10 && !this.moaTalk) {
			++this.moaTick;
		} else if(this.moaTick == 10) {
			this.moaTick = 0;
			this.moaTalk = true;
		}

	}

	public boolean reachItemMatches(ItemStack itemstack) {
		if(itemstack != null && this.player.getCurrentEquippedItem() != null && this.player.getCurrentEquippedItem().equals(itemstack) && !(itemstack.getItem() instanceof IReach)) {
			ItemStack[] aeinv = mod_Aether.getPlayer(this.player).inv.slots;
			return aeinv[4] != null && aeinv[4].itemID == mod_AetherExpansion.itemValkyrieRing.shiftedIndex || aeinv[5] != null && aeinv[5].itemID == mod_AetherExpansion.itemValkyrieRing.shiftedIndex;
		} else {
			return false;
		}
	}

	public float getReach(ItemStack itemstack) {
		return 7.0F;
	}

	public boolean setEntityDead() {
		reaches.remove(this);
		reachesEntity.remove(this);
		return false;
	}

	public boolean reachEntityItemMatches(ItemStack itemstack) {
		if(itemstack != null && this.player.getCurrentEquippedItem() != null && this.player.getCurrentEquippedItem().equals(itemstack) && !(itemstack.getItem() instanceof IReachEntity)) {
			ItemStack[] aeinv = mod_Aether.getPlayer(this.player).inv.slots;
			return aeinv[4] != null && aeinv[4].itemID == mod_AetherExpansion.itemValkyrieRing.shiftedIndex || aeinv[5] != null && aeinv[5].itemID == mod_AetherExpansion.itemValkyrieRing.shiftedIndex;
		} else {
			return false;
		}
	}

	public float getReachEntity(ItemStack itemstack) {
		return 7.0F;
	}

	public boolean onDeath(Entity killer) {
		PlayerBaseAether playerBase = (PlayerBaseAether)PlayerAPI.getPlayerBase(this.player, PlayerBaseAether.class);
		if(this.hasResurrection()) {
			AetherExpansionAchievements.giveAchievement(AetherExpansionAchievements.secondChance, this.player);
			this.player.setHealth(15);
			this.player.fire = 0;
			playerBase.inv.slots[0] = null;
			if(!this.player.worldObj.multiplayerWorld) {
				this.player.addChatMessage("\u00a7aYour resurrection pendant has saved you!");
			}

			return true;
		} else {
			if(mod_AetherExpansion.dropAccessories && !this.hasDropped) {
				this.hasDropped = true;

				for(int i = 0; i < playerBase.inv.slots.length; ++i) {
					if(playerBase.inv.slots[i] != null) {
						EntityItem item = new EntityItem(this.player.worldObj, this.player.posX, this.player.posY, this.player.posZ, playerBase.inv.slots[i]);
						this.player.worldObj.entityJoinedWorld(item);
						playerBase.inv.slots[i] = null;
					}
				}
			}

			return false;
		}
	}

	public boolean respawn() {
		if(mod_AetherExpansion.dropAccessories) {
			this.hasDropped = false;
		}

		return false;
	}

	public boolean readEntityFromNBT(NBTTagCompound tag) {
		if(!this.player.worldObj.multiplayerWorld) {
			this.readCustomData();
		}

		return false;
	}

	public boolean writeEntityToNBT(NBTTagCompound tag) {
		if(!this.player.worldObj.multiplayerWorld) {
			this.writeCustomData();
		}

		return false;
	}

	private void writeCustomData() {
		NBTTagCompound data = new NBTTagCompound();
		data.setInteger("minetick", minetick);
		data.setInteger("healtick", healTick);
		data.setInteger("phoenixtick", phoenixTick);
		data.setInteger("sentrytick", sentryTick);
		data.setInteger("unholyswordtick", unholySwordTick);
		data.setInteger("time", time);
		data.setInteger("time2", this.time2);
		data.setInteger("unholybowtick", unholyBowTick);
		data.setInteger("ticks", this.ticks);
		data.setInteger("fly", this.fly);
		data.setInteger("shieldrandomtick", this.shieldRandomTick);
		data.setInteger("luckyrandomtick", this.luckyRandomTick);
		data.setInteger("flamerandomtick", this.flameRandomTick);
		data.setInteger("moatick", this.moaTick);
		data.setBoolean("talk", talk);
		data.setBoolean("talk2", this.talk2);
		data.setBoolean("healready", healReady);
		data.setBoolean("sentryready", sentryReady);
		data.setBoolean("ready", ready);
		data.setBoolean("phoenixready", phoenixReady);
		data.setBoolean("hasjumped", hasJumped);
		data.setBoolean("luckyused", luckyUsed);
		data.setBoolean("unholyswordready", unholySwordReady);
		data.setBoolean("unholybowready", unholyBowReady);
		data.setBoolean("healreadyspoke", healReadySpoke);
		data.setBoolean("shieldstate", this.shieldState);
		data.setBoolean("sentryreadytalk", this.sentryReadyTalk);
		data.setBoolean("shieldrandomready", this.shieldRandomReady);
		data.setBoolean("luckyrandomready", this.luckyRandomReady);
		data.setBoolean("flamerandomready", this.flameRandomReady);
		data.setBoolean("ismoagui", this.isMoaGUI);
		data.setBoolean("moatalk", this.moaTalk);

		try {
			ISaveHandler ioexception = mod_AetherExpansion.getSaveHandler(this.player.worldObj);
			SaveHandler save = (SaveHandler)ioexception;

			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			CompressedStreamTools.writeGzippedCompoundToOutputStream(data, new DataOutputStream(baos));
			File.writeFile(((SaveHandler)this.player.worldObj.saveHandler).getSaveDirectory()+"/aetherexp.dat", baos.toByteArray());			

		} catch (IOException var6) {
			var6.printStackTrace();
			throw new RuntimeException("Failed to create Aether Expansion player data");
		}
	}

	private void readCustomData() {
		new NBTTagCompound();

		try {
			ISaveHandler ioexception = mod_AetherExpansion.getSaveHandler(this.player.worldObj);
			SaveHandler save = (SaveHandler)ioexception;
			String saveFile = mod_AetherExpansion.getSaveDirectory(save);
			File file = new File(saveFile, "aetherexp.dat");
			NBTTagCompound data = CompressedStreamTools.func_1138_a(new DataInputStream(new ByteArrayInputStream(File.readFile(((SaveHandler)this.player.worldObj.saveHandler).getSaveDirectory()+"/aetherexp.dat"))));
			minetick = data.getInteger("minetick");
			healTick = data.getInteger("healtick");
			phoenixTick = data.getInteger("phoenixtick");
			sentryTick = data.getInteger("sentrytick");
			unholySwordTick = data.getInteger("unholyswordtick");
			time = data.getInteger("time");
			this.time2 = data.getInteger("time2");
			unholyBowTick = data.getInteger("unholybowtick");
			this.ticks = data.getInteger("ticks");
			this.fly = data.getInteger("fly");
			this.shieldRandomTick = data.getInteger("shieldrandomtick");
			this.luckyRandomTick = data.getInteger("luckyrandomtick");
			this.flameRandomTick = data.getInteger("flamerandomtick");
			this.moaTick = data.getInteger("moatick");
			talk = data.getBoolean("talk");
			this.talk2 = data.getBoolean("talk2");
			healReady = data.getBoolean("healready");
			sentryReady = data.getBoolean("sentryready");
			ready = data.getBoolean("ready");
			phoenixReady = data.getBoolean("phoenixready");
			hasJumped = data.getBoolean("hasjumped");
			luckyUsed = data.getBoolean("luckyused");
			unholySwordReady = data.getBoolean("unholyswordready");
			unholyBowReady = data.getBoolean("unholybowready");
			healReadySpoke = data.getBoolean("healreadyspoke");
			this.shieldState = data.getBoolean("shieldstate");
			this.sentryReadyTalk = data.getBoolean("sentryreadytalk");
			this.shieldRandomReady = data.getBoolean("shieldrandomready");
			this.luckyRandomReady = data.getBoolean("luckyrandomready");
			this.flameRandomReady = data.getBoolean("flamerandomready");
			this.isMoaGUI = data.getBoolean("ismoagui");
			this.moaTalk = data.getBoolean("moatalk");
		} catch (IOException var6) {
			System.out.println("Failed to read Aether Expansion player data. Making new");
		}

	}

	static {
		reaches = SAPI.reaches;
		reachesEntity = Reforged.reachesEntity;

		minetick = 0;
		healTick = 0;
		phoenixTick = 0;
		sentryTick = 0;
		unholySwordTick = 0;
		time = 0;
		unholyBowTick = 0;
		talk = false;
		healReady = false;
		sentryReady = false;
		ready = false;
		phoenixReady = false;
		hasJumped = true;
		luckyUsed = false;
		isKeyDown = false;
		healReadySpoke = false;
	}
}
