package meefy.aetherexpansion.items;

import meefy.aetherexpansion.entities.EntityExplosiveUnholyArrow;
import meefy.aetherexpansion.entities.EntityLightningUnholyArrow;
import meefy.aetherexpansion.player.PlayerBaseAetherExpansion;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ItemStack;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;

public class ItemUnholyBow extends ItemAetherExpansion {
	public boolean multiShot = false;
	public boolean lightningShot = true;
	public boolean explosiveShot = false;

	public ItemUnholyBow(int i) {
		super(i);
	}

	public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
		if(entityplayer.isSneaking() && !world.multiplayerWorld) {
			if(!this.multiShot && !this.explosiveShot && this.lightningShot) {
				this.multiShot = false;
				this.lightningShot = false;
				this.explosiveShot = true;
				entityplayer.addChatMessage("\u00a76Explosive shot enabled");
			} else if(this.explosiveShot && !this.multiShot && !this.lightningShot) {
				this.lightningShot = true;
				this.explosiveShot = false;
				this.multiShot = false;
				entityplayer.addChatMessage("\u00a76Lightning shot enabled");
			}
		}

		if(!entityplayer.isSneaking()) {
			if(!this.multiShot && !this.explosiveShot && this.lightningShot) {
				if(PlayerBaseAetherExpansion.unholyBowReady) {
					if(entityplayer.inventory.consumeInventoryItem(mod_AetherExpansion.itemUnholyArrow.shiftedIndex) && PlayerBaseAetherExpansion.unholyBowReady) {
						itemstack.damageItem(1, entityplayer);
						world.playSoundAtEntity(entityplayer, "mob.ghast.fireball", 1.0F, 1.0F / (itemRand.nextFloat() * 0.4F + 0.8F));
						PlayerBaseAetherExpansion.unholyBowTick = 0;
						PlayerBaseAetherExpansion.unholyBowReady = false;
						if(!world.multiplayerWorld) {
							world.entityJoinedWorld(new EntityLightningUnholyArrow(world, entityplayer));
						}
					}
				} else if(!world.multiplayerWorld) {
					entityplayer.addChatMessage("\u00a76Bow is on cooldown");
				}
			}

			if(!this.multiShot && this.explosiveShot && !this.lightningShot) {
				if(PlayerBaseAetherExpansion.unholyBowReady) {
					if(entityplayer.inventory.consumeInventoryItem(mod_AetherExpansion.itemUnholyArrow.shiftedIndex) && PlayerBaseAetherExpansion.unholyBowReady) {
						itemstack.damageItem(1, entityplayer);
						world.playSoundAtEntity(entityplayer, "mob.ghast.fireball", 1.0F, 1.0F / (itemRand.nextFloat() * 0.4F + 0.8F));
						PlayerBaseAetherExpansion.unholyBowTick = 0;
						PlayerBaseAetherExpansion.unholyBowReady = false;
						if(!world.multiplayerWorld) {
							world.entityJoinedWorld(new EntityExplosiveUnholyArrow(world, entityplayer));
						}
					}
				} else if(!world.multiplayerWorld) {
					entityplayer.addChatMessage("\u00a76Bow is on cooldown");
				}
			}
		}

		return itemstack;
	}
}
