package meefy.aetherexpansion.entities;

import net.minecraft.src.Block;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityFireMonster;
import net.minecraft.src.EntityFiroBall;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntitySlime;
import net.minecraft.src.ISpawnable;
import net.minecraft.src.MathHelper;
import net.minecraft.src.ModLoader;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;

public class EntityAetherFireBall extends EntityFiroBall implements ISpawnable {
	@com.kcx.eagler.Reflectable
	public static EntityAetherFireBall init(World world) {return new EntityAetherFireBall(world);}
	private Entity shotBy;

	public EntityAetherFireBall(World world) {
		super(world);
		this.setSize(1.2F, 1.2F);
	}

	public EntityAetherFireBall(World world, double d, double d1, double d2, EntityPlayer entityplayer) {
		super(world, d, d1, d2, false);
		this.shotBy = entityplayer;
		this.setSize(1.2F, 1.2F);
	}

	public void applyEntityCollision(Entity entity) {
		if(!ModLoader.getMinecraftInstance().theWorld.multiplayerWorld) {
			if(entity.riddenByEntity == this || entity.ridingEntity == this) {
				return;
			}

			double d = entity.posX - this.posX;
			double d1 = entity.posZ - this.posZ;
			double d2 = MathHelper.abs_max(d, d1);
			if(d2 >= (double)0.01F) {
				d2 = (double)MathHelper.sqrt_double(d2);
				d /= d2;
				d1 /= d2;
				double flag = 1.0D / d2;
				if(flag > 1.0D) {
					flag = 1.0D;
				}

				d *= flag;
				d1 *= flag;
				d *= 0.0500000007450581D;
				d1 *= 0.0500000007450581D;
				d *= (double)(1.0F - this.entityCollisionReduction);
				d1 *= (double)(1.0F - this.entityCollisionReduction);
				this.addVelocity(-d, 0.0D, -d1);
				entity.addVelocity(d, 0.0D, d1);
			}

			boolean flag1 = false;
			if(entity != null && entity instanceof EntityLiving && !(entity instanceof EntityFiroBall) && entity != this.shotBy && !mod_AetherExpansion.isImmuneToFire(entity) && !(entity instanceof EntityFireMonster)) {
				flag1 = entity.attackEntityFrom(this, 10);
				if(flag1 && entity.fire < 100) {
					entity.fire = 100;
				}
			}

			if(flag1) {
				this.splode();
				this.fizzle();
				this.isDead = true;
			}
		}

	}

	public void updatePlayerActionState() {
		this.setSize(1.2F, 1.2F);
		if(!ModLoader.getMinecraftInstance().theWorld.multiplayerWorld) {
			this.motionX = this.smotionX;
			this.motionY = this.smotionY;
			this.motionZ = this.smotionZ;
		}

		for(int i = 0; i < 5; ++i) {
			double d = this.rand.nextGaussian() * (double)0.02F;
			double d1 = this.rand.nextGaussian() * (double)0.02F;
			double d2 = this.rand.nextGaussian() * (double)0.02F;
			this.worldObj.spawnParticle("flame", this.posX, this.posY + 0.45D, this.posZ, d, d1, d2);
		}

		if(this.isCollided) {
			this.splode();
			this.fizzle();
			this.isDead = true;
		}

		this.updateAnims();
	}

	public void splode() {
		if(!ModLoader.getMinecraftInstance().theWorld.multiplayerWorld) {
			super.splode();
			int[] ai = new int[]{(int)this.posX, (int)Math.round(this.posX)};
			int[] ai1 = new int[]{(int)this.posY, (int)Math.round(this.posY)};
			int[] ai2 = new int[]{(int)this.posZ, (int)Math.round(this.posZ)};

			for(int i = 0; i < 2; ++i) {
				for(int j = 0; j < 2; ++j) {
					for(int k = 0; k < 2; ++k) {
						if(this.worldObj.getBlockId(ai[i], ai1[j], ai2[k]) == 0 && this.worldObj.getBlockId(ai[i], ai1[j] - 1, ai2[k]) != 0) {
							this.worldObj.playSoundEffect((double)ai[i] + 0.5D, (double)ai1[j] + 0.5D, (double)ai2[k] + 0.5D, "fire.ignite", 1.0F, this.rand.nextFloat() * 0.4F + 0.8F);
							this.worldObj.setBlockWithNotify(ai[i], ai1[j], ai2[k], Block.fire.blockID);
						}
					}
				}
			}
		}

	}

	public void spawn(Packet230ModLoader packet) {
		this.entityId = packet.dataInt[0];
		boolean flag = packet.dataInt[1] == 1;
		boolean flag2 = packet.dataInt[2] == 1;
		if(packet.dataInt[4] == 0) {
			this.shotBy = mod_AetherExpansion.getEntityByID(packet.dataInt[3]);
		}

		this.setPositionAndRotation((double)packet.dataFloat[0], (double)packet.dataFloat[1], (double)packet.dataFloat[2], this.rotationYaw, this.rotationPitch);
		this.serverPosX = (int)(this.posX * 32.0D);
		this.serverPosY = (int)(this.posY * 32.0D);
		this.serverPosZ = (int)(this.posZ * 32.0D);
		this.smotionX = (double)packet.dataFloat[3];
		this.smotionY = (double)packet.dataFloat[4];
		this.smotionZ = (double)packet.dataFloat[5];
		if(flag) {
			this.frosty = true;
			this.texture = "/aether/mobs/iceyball.png";
		}

		this.fromCloud = flag2;
	}
}
