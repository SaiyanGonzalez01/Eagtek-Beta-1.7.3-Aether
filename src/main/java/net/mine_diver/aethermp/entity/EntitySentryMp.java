package net.mine_diver.aethermp.entity;

import net.minecraft.src.Entity;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntitySentry;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.PathEntity;
import net.minecraft.src.World;

public class EntitySentryMp extends EntitySentry {
	@com.kcx.eagler.Reflectable
	public static EntitySentryMp init(World world) {return new EntitySentryMp(world);}
	public float field_100021_a;
	public float field_100020_b;
	private int jcount;
	public int size;
	public int counter;

	public EntitySentryMp(World world) {
		super(world);
	}

	public void func_100019_e(int i) {
		super.func_100019_e(i);
		this.dataWatcher.addObject(16, Integer.valueOf(0));
		this.dataWatcher.addObject(17, Integer.valueOf(0));
	}

	public void writeEntityToNBT(NBTTagCompound nbttagcompound) {
		super.writeEntityToNBT(nbttagcompound);
		nbttagcompound.setInteger("LostYou", this.dataWatcher.getWatchableObjectInt(16));
		nbttagcompound.setBoolean("Active", this.dataWatcher.getWatchableObjectInt(17) == 1);
	}

	public void readEntityFromNBT(NBTTagCompound nbttagcompound) {
		super.readEntityFromNBT(nbttagcompound);
		this.dataWatcher.updateObject(16, Integer.valueOf(nbttagcompound.getInteger("LostYou")));
		this.dataWatcher.updateObject(17, Integer.valueOf(nbttagcompound.getBoolean("Active") ? 1 : 0));
	}

	public void onUpdate() {
		boolean flag = this.onGround;
		super.onUpdate();
		if(this.onGround && !flag) {
			this.worldObj.playSoundAtEntity(this, "mob.slime", this.getSoundVolume(), ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F) / 0.8F);
		} else if(!this.onGround && flag && this.playerToAttack != null) {
			this.motionX *= 3.0D;
			this.motionZ *= 3.0D;
		}

		if(this.playerToAttack != null && this.playerToAttack.isDead) {
			this.playerToAttack = null;
		}

		if(this.worldObj.multiplayerWorld) {
			if(this.dataWatcher.getWatchableObjectInt(16) >= 4) {
				this.shutdown();
			}

			if(this.dataWatcher.getWatchableObjectInt(16) < 4) {
				this.texture = "/aether/mobs/SentryLit.png";
			}
		}

	}

	public void setEntityDead() {
		if(this.worldObj.multiplayerWorld) {
			this.isDead = true;
		}

		super.setEntityDead();
	}

	public boolean attackEntityFrom(Entity entity, int i) {
		boolean flag = super.attackEntityFrom(entity, i);
		if(flag && entity instanceof EntityLiving) {
			this.dataWatcher.updateObject(17, Integer.valueOf(1));
			this.dataWatcher.updateObject(16, Integer.valueOf(0));
			this.playerToAttack = entity;
			this.texture = "/aether/mobs/SentryLit.png";
		}

		return flag;
	}

	public void shutdown() {
		this.counter = -64;
		this.dataWatcher.updateObject(17, Integer.valueOf(0));
		this.playerToAttack = null;
		this.texture = "/aether/mobs/Sentry.png";
		this.setPathToEntity((PathEntity)null);
		this.moveStrafing = 0.0F;
		this.moveForward = 0.0F;
		this.isJumping = false;
		this.motionX = 0.0D;
		this.motionZ = 0.0D;
	}

	protected void updatePlayerActionState() {
		EntityPlayer entityplayer = this.worldObj.getClosestPlayerToEntity(this, 8.0D);
		if(this.dataWatcher.getWatchableObjectInt(17) == 0 && this.counter >= 8) {
			if(entityplayer != null && this.canEntityBeSeen(entityplayer)) {
				this.faceEntity(entityplayer, 10.0F, 10.0F);
				this.playerToAttack = entityplayer;
				this.dataWatcher.updateObject(17, Integer.valueOf(1));
				this.dataWatcher.updateObject(16, Integer.valueOf(0));
				this.texture = "/aether/mobs/SentryLit.png";
			}

			this.counter = 0;
		} else if(this.dataWatcher.getWatchableObjectInt(17) == 1 && this.counter >= 8) {
			if(this.playerToAttack == null) {
				if(entityplayer != null && this.canEntityBeSeen(entityplayer)) {
					this.playerToAttack = entityplayer;
					this.dataWatcher.updateObject(17, Integer.valueOf(1));
					this.dataWatcher.updateObject(16, Integer.valueOf(0));
				} else {
					this.dataWatcher.updateObject(16, Integer.valueOf(this.dataWatcher.getWatchableObjectInt(16) + 1));
					if(this.dataWatcher.getWatchableObjectInt(16) >= 4) {
						this.shutdown();
					}
				}
			} else if(this.canEntityBeSeen(this.playerToAttack) && this.getDistanceToEntity(this.playerToAttack) < 16.0F) {
				this.dataWatcher.updateObject(16, Integer.valueOf(0));
			} else {
				this.dataWatcher.updateObject(16, Integer.valueOf(this.dataWatcher.getWatchableObjectInt(16) + 1));
				if(this.dataWatcher.getWatchableObjectInt(16) >= 4) {
					this.shutdown();
				}
			}

			this.counter = 0;
		} else {
			++this.counter;
		}

		if(this.dataWatcher.getWatchableObjectInt(17) != 0) {
			if(this.playerToAttack != null) {
				this.faceEntity(this.playerToAttack, 10.0F, 10.0F);
			}

			if(this.onGround && this.jcount-- <= 0) {
				this.jcount = this.rand.nextInt(20) + 10;
				this.isJumping = true;
				this.moveStrafing = 0.5F - this.rand.nextFloat();
				this.moveForward = 1.0F;
				this.worldObj.playSoundAtEntity(this, "mob.slime", this.getSoundVolume(), ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F) * 0.8F);
				if(this.playerToAttack != null) {
					this.jcount /= 2;
					this.moveForward = 1.0F;
				}
			} else {
				this.isJumping = false;
				if(this.onGround) {
					this.moveStrafing = this.moveForward = 0.0F;
				}
			}

		}
	}
}
