package meefy.aetherexpansion.items;

import meefy.aetherexpansion.entities.EntityOrangeMoa;
import meefy.aetherexpansion.player.PlayerBaseAetherExpansion;
import net.minecraft.src.Block;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityMoa;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ModLoader;
import net.minecraft.src.ToolBase;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;
import net.minecraft.src.reforged.IReachEntity;
import net.minecraft.src.reforged.Reforged;

public class ItemWeakHealStaff extends ItemAetherExpansionTool implements IReachEntity {
	private int healAmount;
	private static Block[] blocksEffectiveAgainst = new Block[0];

	public ItemWeakHealStaff(int itemID, int j, EnumToolMaterial material) {
		super(itemID, 0, material, blocksEffectiveAgainst);
		this.healAmount = j;
		Reforged.reachAdd(this);
	}

	public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
		if(!world.multiplayerWorld) {
			if(itemstack.getItemDamage() < 901 && PlayerBaseAetherExpansion.healReady) {
				itemstack.damageItem(600, entityplayer);
				entityplayer.heal(this.healAmount);
				PlayerBaseAetherExpansion.healReady = false;
				PlayerBaseAetherExpansion.healReadySpoke = false;
			} else if(!PlayerBaseAetherExpansion.healReady) {
				int seconds = PlayerBaseAetherExpansion.healTick / 20;
				int display = 5 - seconds;
				entityplayer.addChatMessage("You must wait seconds " + display + " seconds before doing that.");
				boolean seconds1 = false;
				boolean display1 = false;
			} else if(itemstack.getItemDamage() >= 901) {
				entityplayer.addChatMessage("Insufficient durability!");
			}
		}

		return itemstack;
	}

	public int getHealAmount() {
		return this.healAmount;
	}

	public int getDamageVsEntity(Entity entity) {
		EntityPlayerSP player = ModLoader.getMinecraftInstance().thePlayer;
		ItemStack current = player.getCurrentEquippedItem();
		if(current != null && current.getItem().shiftedIndex == mod_AetherExpansion.itemWeakHealStaff.shiftedIndex) {
			if(!PlayerBaseAetherExpansion.healReady) {
				int seconds = PlayerBaseAetherExpansion.healTick / 20;
				int display = 5 - seconds;
				player.addChatMessage("You must wait seconds " + display + " seconds before doing that.");
				boolean seconds1 = false;
				boolean display1 = false;
				return 0;
			}

			if(current.getItemDamage() >= 901) {
				player.addChatMessage("Insufficient durability!");
				return 0;
			}
		}

		return 1;
	}

	public boolean hitEntity(ItemStack itemstack, EntityLiving entityliving, EntityLiving entityliving1) {
		if(!entityliving.worldObj.multiplayerWorld && itemstack.getItemDamage() < 901 && PlayerBaseAetherExpansion.healReady) {
			itemstack.damageItem(600, entityliving1);
			int health;
			if(entityliving instanceof EntityMoa) {
				EntityMoa moa = (EntityMoa)entityliving;
				health = moa.health;
				if(health + mod_AetherExpansion.weakHealAmount <= 40) {
					moa.health = health + mod_AetherExpansion.weakHealAmount;
				} else {
					moa.health = 40;
				}
			} else if(entityliving instanceof EntityOrangeMoa) {
				EntityOrangeMoa moa1 = (EntityOrangeMoa)entityliving;
				health = moa1.health;
				if(health + mod_AetherExpansion.weakHealAmount <= 40) {
					moa1.health = health + mod_AetherExpansion.weakHealAmount;
				} else {
					moa1.health = 40;
				}
			} else {
				entityliving.heal(this.healAmount);
			}

			PlayerBaseAetherExpansion.healReady = false;
			PlayerBaseAetherExpansion.healReadySpoke = false;
		}

		return true;
	}

	public void onUpdate(ItemStack var1, World var2, Entity var3, int var4, boolean var5) {
		if(var1.getItemDamage() > 0) {
			var1.damageItem(-1, var3);
		}

	}

	public int getIconFromDamage(int i) {
		return i >= 901 ? 11 : (i < 901 && i >= 301 ? 24 : (i < 301 ? 25 : this.iconIndex));
	}

	public ToolBase getToolBase() {
		return ToolBase.Pickaxe;
	}

	public float getStrVsBlock(ItemStack itemstack, Block block) {
		for(int i = 0; i < blocksEffectiveAgainst.length; ++i) {
			if(blocksEffectiveAgainst[i] == block) {
				return this.efficiencyOnProperMaterial;
			}
		}

		return 1.0F;
	}

	public boolean reachEntityItemMatches(ItemStack itemstack) {
		return itemstack != null && itemstack.itemID == mod_AetherExpansion.itemWeakHealStaff.shiftedIndex;
	}

	public float getReachEntity(ItemStack itemstack) {
		return 7.0F;
	}
}
