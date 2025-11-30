package net.minecraft.src;

import java.util.ArrayList;
import java.util.Iterator;

import net.minecraft.src.forge.IShearable;

public class ItemShears extends Item {
	public ItemShears(int i) {
		super(i);
		this.setMaxStackSize(1);
		this.setMaxDamage(238);
	}

	public boolean onBlockDestroyed(ItemStack itemstack, int i, int j, int k, int l, EntityLiving entityliving) {
		if(i == Block.web.blockID || i == Block.leaves.blockID || Block.blocksList[i] instanceof IShearable) {
			itemstack.damageItem(1, entityliving);
		}

		return super.onBlockDestroyed(itemstack, i, j, k, l, entityliving);
	}

	public boolean canHarvestBlock(Block block) {
		return block.blockID == Block.web.blockID;
	}

	public float getStrVsBlock(ItemStack itemstack, Block block) {
		return block.blockID != Block.web.blockID && block.blockID != Block.leaves.blockID ? (block.blockID == Block.cloth.blockID ? 5.0F : super.getStrVsBlock(itemstack, block)) : 15.0F;
	}

	public void saddleEntity(ItemStack itemstack, EntityLiving entity) {
		if(!entity.worldObj.multiplayerWorld) {
			if(entity instanceof IShearable) {
				IShearable target = (IShearable)entity;
				if(target.isShearable(itemstack, entity.worldObj, (int)entity.posX, (int)entity.posY, (int)entity.posZ)) {
					ArrayList drops = target.onSheared(itemstack, entity.worldObj, (int)entity.posX, (int)entity.posY, (int)entity.posZ);

					EntityItem ent;
					for(Iterator var5 = drops.iterator(); var5.hasNext(); ent.motionZ += (double)((entity.rand.nextFloat() - entity.rand.nextFloat()) * 0.1F)) {
						ItemStack stack = (ItemStack)var5.next();
						ent = entity.entityDropItem(stack, 1.0F);
						ent.motionY += (double)(entity.rand.nextFloat() * 0.05F);
						ent.motionX += (double)((entity.rand.nextFloat() - entity.rand.nextFloat()) * 0.1F);
					}

					itemstack.damageItem(1, entity);
				}
			}

		}
	}

	public boolean onBlockStartBreak(ItemStack itemstack, int X, int Y, int Z, EntityPlayer player) {
		if(player.worldObj.multiplayerWorld) {
			return false;
		} else {
			int id = player.worldObj.getBlockId(X, Y, Z);
			if(Block.blocksList[id] != null && Block.blocksList[id] instanceof IShearable) {
				IShearable target = (IShearable)Block.blocksList[id];
				if(target.isShearable(itemstack, player.worldObj, X, Y, Z)) {
					ArrayList drops = target.onSheared(itemstack, player.worldObj, X, Y, Z);
					Iterator var9 = drops.iterator();

					while(var9.hasNext()) {
						ItemStack stack = (ItemStack)var9.next();
						float f = 0.7F;
						double d = (double)(player.rand.nextFloat() * f) + (double)(1.0F - f) * 0.5D;
						double d1 = (double)(player.rand.nextFloat() * f) + (double)(1.0F - f) * 0.5D;
						double d2 = (double)(player.rand.nextFloat() * f) + (double)(1.0F - f) * 0.5D;
						EntityItem entityitem = new EntityItem(player.worldObj, (double)X + d, (double)Y + d1, (double)Z + d2, stack);
						entityitem.delayBeforeCanPickup = 10;
						player.worldObj.entityJoinedWorld(entityitem);
					}

					itemstack.damageItem(1, player);
					player.addStat(StatList.mineBlockStatArray[id], 1);
				}
			}

			return false;
		}
	}
}
