package meefy.aetherexpansion.items;

import meefy.aetherexpansion.entities.EntityAetherFireBall;
import meefy.aetherexpansion.player.PlayerBaseAetherExpansion;
import net.minecraft.src.Block;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemStack;
import net.minecraft.src.MathHelper;
import net.minecraft.src.ModLoader;
import net.minecraft.src.Vec3D;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;

public class ItemPhoenixSword extends ItemAetherExpansionSword {
	public ItemPhoenixSword(int i, EnumToolMaterial enumtoolmaterial) {
		super(i, enumtoolmaterial);
	}

	public boolean onItemUse(ItemStack itemstack, EntityPlayer entityplayer, World world, int i, int j, int k, int l) {
		if(l == 0) {
			--j;
		}

		if(l == 1) {
			++j;
		}

		if(l == 2) {
			--k;
		}

		if(l == 3) {
			++k;
		}

		if(l == 4) {
			--i;
		}

		if(l == 5) {
			++i;
		}

		int i1 = world.getBlockId(i, j, k);
		if(i1 == 0) {
			itemstack.damageItem(1, entityplayer);
			world.playSoundEffect((double)i + 0.5D, (double)j + 0.5D, (double)k + 0.5D, "fire.ignite", 1.0F, itemRand.nextFloat() * 0.4F + 0.8F);
			world.setBlockWithNotify(i, j, k, Block.fire.blockID);
		}

		if(entityplayer.isSneaking() && itemstack.getItemDamage() == 0) {
			itemstack.damageItem(150, entityplayer);
			double d = (double)MathHelper.cos(entityplayer.rotationYaw / 180.0F * 3.141593F);
			double d1 = (double)MathHelper.sin(entityplayer.rotationYaw / 180.0F * 3.141593F);
			double d2 = Math.sqrt(d * d + d1 * d1);
			d /= d2;
			d1 /= d2;
			double d3 = (double)i;
			double d4 = (double)k;

			int k1;
			for(k1 = 0; k1 < 5; ++k1) {
				if(world.getBlockId((int)Math.round(d3 + (double)k1 * d), j, (int)Math.round(d4 + (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 + (double)k1 * d), j, (int)Math.round(d4 + (double)k1 * d1), Block.fire.blockID);
				}

				if(world.getBlockId((int)Math.round(d3 + (double)k1 * d), j - 1, (int)Math.round(d4 + (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 + (double)k1 * d), j - 1, (int)Math.round(d4 + (double)k1 * d1), Block.fire.blockID);
				}

				if(world.getBlockId((int)Math.round(d3 + (double)k1 * d), j + 1, (int)Math.round(d4 + (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 + (double)k1 * d), j + 1, (int)Math.round(d4 + (double)k1 * d1), Block.fire.blockID);
				}

				if(world.getBlockId((int)Math.round(d3 - (double)k1 * d), j, (int)Math.round(d4 - (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 - (double)k1 * d), j, (int)Math.round(d4 - (double)k1 * d1), Block.fire.blockID);
				}

				if(world.getBlockId((int)Math.round(d3 - (double)k1 * d), j - 1, (int)Math.round(d4 - (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 - (double)k1 * d), j - 1, (int)Math.round(d4 - (double)k1 * d1), Block.fire.blockID);
				}

				if(world.getBlockId((int)Math.round(d3 - (double)k1 * d), j + 1, (int)Math.round(d4 - (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 - (double)k1 * d), j + 1, (int)Math.round(d4 - (double)k1 * d1), Block.fire.blockID);
				}
			}

			d3 = (double)i;

			for(d4 = (double)k; (int)Math.round(d3) == Math.round((float)i) && (int)Math.round(d4) == Math.round((float)k); d4 += d) {
				d3 -= d1;
			}

			for(k1 = 0; k1 < 5; ++k1) {
				if(world.getBlockId((int)Math.round(d3 + (double)k1 * d), j, (int)Math.round(d4 + (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 + (double)k1 * d), j, (int)Math.round(d4 + (double)k1 * d1), Block.fire.blockID);
				}

				if(world.getBlockId((int)Math.round(d3 + (double)k1 * d), j - 1, (int)Math.round(d4 + (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 + (double)k1 * d), j - 1, (int)Math.round(d4 + (double)k1 * d1), Block.fire.blockID);
				}

				if(world.getBlockId((int)Math.round(d3 + (double)k1 * d), j + 1, (int)Math.round(d4 + (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 + (double)k1 * d), j + 1, (int)Math.round(d4 + (double)k1 * d1), Block.fire.blockID);
				}

				if(world.getBlockId((int)Math.round(d3 - (double)k1 * d), j, (int)Math.round(d4 - (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 - (double)k1 * d), j, (int)Math.round(d4 - (double)k1 * d1), Block.fire.blockID);
				}

				if(world.getBlockId((int)Math.round(d3 - (double)k1 * d), j - 1, (int)Math.round(d4 - (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 - (double)k1 * d), j - 1, (int)Math.round(d4 - (double)k1 * d1), Block.fire.blockID);
				}

				if(world.getBlockId((int)Math.round(d3 - (double)k1 * d), j + 1, (int)Math.round(d4 - (double)k1 * d1)) == 0) {
					world.setBlockWithNotify((int)Math.round(d3 - (double)k1 * d), j + 1, (int)Math.round(d4 - (double)k1 * d1), Block.fire.blockID);
				}
			}
		}

		return true;
	}

	public boolean hitEntity(ItemStack itemstack, EntityLiving entityliving, EntityLiving entityliving1) {
		if(entityliving != null && entityliving1 != null) {
			int j;
			if(mod_AetherExpansion.isImmuneToFire(entityliving)) {
				itemstack.damageItem(1, entityliving);
				entityliving.worldObj.playSoundAtEntity(entityliving, "random.fizz", 0.5F, 2.6F + (mod_AetherExpansion.getRand(entityliving).nextFloat() - mod_AetherExpansion.getRand(entityliving).nextFloat()) * 0.8F);

				for(j = 0; j < 30; ++j) {
					entityliving.worldObj.spawnParticle("largesmoke", entityliving.posX + mod_AetherExpansion.getRand(entityliving).nextGaussian() / 1.5D, entityliving.posY + 1.0D + mod_AetherExpansion.getRand(entityliving).nextGaussian() / 3.0D, entityliving.posZ + mod_AetherExpansion.getRand(entityliving).nextGaussian() / 1.5D, 0.0D, 0.0D, 0.0D);
				}

				return true;
			} else {
				itemstack.damageItem(1, entityliving);
				if(entityliving.fire < 200) {
					entityliving.fire = 200;
				}

				entityliving.attackEntityFrom(entityliving1, 4 + EnumToolMaterial.EMERALD.getDamageVsEntity());
				entityliving.worldObj.playSoundAtEntity(entityliving, "mob.ghast.fireball", 5.0F, (mod_AetherExpansion.getRand(entityliving).nextFloat() - mod_AetherExpansion.getRand(entityliving).nextFloat()) * 0.2F + 1.0F);

				for(j = 0; j < 30; ++j) {
					ModLoader.getMinecraftInstance().theWorld.spawnParticle("flame", entityliving.posX + mod_AetherExpansion.getRand(entityliving).nextGaussian() / 1.5D, entityliving.posY + 1.0D + mod_AetherExpansion.getRand(entityliving).nextGaussian() / 3.0D, entityliving.posZ + mod_AetherExpansion.getRand(entityliving).nextGaussian() / 1.5D, 0.0D, 0.0D, 0.0D);
				}

				return true;
			}
		} else {
			itemstack.damageItem(1, entityliving);
			return false;
		}
	}

	public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
		if(!world.multiplayerWorld) {
			if(itemstack.getItemDamage() < 1400 && PlayerBaseAetherExpansion.phoenixReady) {
				world.playSoundAtEntity(entityplayer, "mob.ghast.fireball", 1.0F, 1.0F / (itemRand.nextFloat() * 0.4F + 0.8F));
				Vec3D seconds2 = entityplayer.getLookVec();
				double display2 = entityplayer.posX + seconds2.xCoord * 1.5D;
				double d1 = entityplayer.posY - 0.5D + seconds2.yCoord * 1.5D;
				double d2 = entityplayer.posZ + seconds2.zCoord * 1.5D;
				EntityAetherFireBall entityinfernoball = new EntityAetherFireBall(world, display2, d1, d2, entityplayer);
				world.entityJoinedWorld(entityinfernoball);
				itemstack.damageItem(15, entityplayer);
				entityplayer.swingItem();
				if(seconds2 != null) {
					entityinfernoball.smotionX = seconds2.xCoord * 2.5D;
					entityinfernoball.smotionY = seconds2.yCoord * 2.5D;
					entityinfernoball.smotionZ = seconds2.zCoord * 2.5D;
				}

				PlayerBaseAetherExpansion.phoenixReady = false;
				PlayerBaseAetherExpansion.phoenixTick = 0;
			} else if(itemstack.getItemDamage() < 1400) {
				int seconds = PlayerBaseAetherExpansion.phoenixTick / 20;
				int display = 3 - seconds;
				entityplayer.addChatMessage("You must wait seconds " + display + " seconds before doing that.");
				boolean display1 = false;
				boolean seconds1 = false;
			} else {
				entityplayer.addChatMessage("Insufficient durability!");
			}
		}

		return itemstack;
	}

	public boolean shouldReturn() {
		return true;
	}
}
