package meefy.aetherexpansion.items;

import meefy.aetherexpansion.entities.EntityMoaStaff;
import net.minecraft.src.Block;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityMoa;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemStack;
import net.minecraft.src.MoaColour;
import net.minecraft.src.World;

public class ItemBaseMoaStaff extends ItemAetherExpansionTool {
	private MoaColour color;
	private static Block[] blocksEffectiveAgainst = new Block[0];

	public ItemBaseMoaStaff(int itemID, MoaColour color) {
		super(itemID, 0, EnumToolMaterial.IRON, blocksEffectiveAgainst);
		this.color = color;
	}

	public boolean onItemUse(ItemStack itemstack, EntityPlayer entityplayer, World world, int i, int j, int k, int l) {
		if(itemstack.getItemDamage() != 40 && !world.multiplayerWorld) {
			EntityMoaStaff moa = new EntityMoaStaff(world, false, true, true, this.color);
			moa.setLocationAndAngles((double)i, (double)(j + 1), (double)k, entityplayer.rotationYaw, 0.0F);
			moa.health = 40 - (itemstack.getItemDamageForDisplay() - 3);
			world.entityJoinedWorld(moa);
			itemstack.setItemDamage(40);
			return true;
		} else {
			return false;
		}
	}

	public boolean hitEntity(ItemStack itemstack, EntityLiving entityliving, EntityLiving entityliving1) {
		if(entityliving != null && entityliving1 != null && itemstack.getItemDamage() == 40 && !entityliving1.isRiding() && !entityliving.worldObj.multiplayerWorld) {
			int health;
			if(entityliving instanceof EntityMoaStaff) {
				EntityMoaStaff moa = (EntityMoaStaff)entityliving;
				if(!moa.saddled || moa.baby || !moa.grown || moa.colour != this.color) {
					return false;
				}

				health = moa.health;
				if(health <= 0) {
					health = 1;
				}
			} else {
				if(!(entityliving instanceof EntityMoa)) {
					return false;
				}

				EntityMoa moa1 = (EntityMoa)entityliving;
				if(!moa1.saddled || moa1.baby || moa1.colour != this.color) {
					return false;
				}

				health = moa1.health;
				if(health <= 0) {
					health = 1;
				}
			}

			entityliving.setEntityDead();
			itemstack.damageItem(-health, entityliving1);
			return true;
		} else {
			return false;
		}
	}

	public boolean onBlockDestroyed(ItemStack stack, int blockID, int x, int y, int z, EntityLiving living) {
		return true;
	}
}
