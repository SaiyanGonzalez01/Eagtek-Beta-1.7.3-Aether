package net.mine_diver.aethermp.entity;

import java.util.List;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntitySwet;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherMp;

public class EntitySwetMp extends EntitySwet {
	@com.kcx.eagler.Reflectable
	public static EntitySwetMp init(World world) {return new EntitySwetMp(world);}
	public EntitySwetMp(World world) {
		super(world);
	}

	protected void entityInit() {
		this.dataWatcher.addObject(14, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(15, String.valueOf(0.1F));
		this.dataWatcher.addObject(16, String.valueOf(0.1F));
		this.dataWatcher.addObject(17, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(18, String.valueOf(0.0D));
		this.dataWatcher.addObject(19, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(20, "");
		this.dataWatcher.addObject(21, Byte.valueOf((byte)0));
	}

	public void setHops(int i) {
		this.dataWatcher.updateObject(21, Byte.valueOf((byte)i));
	}

	public int getHops() {
		return this.dataWatcher.getWatchableObjectByte(21);
	}

	public String getRiderName() {
		return this.dataWatcher.getWatchableObjectString(20);
	}

	public byte getTexture() {
		return this.dataWatcher.getWatchableObjectByte(14);
	}

	public boolean getIsTamed() {
		return (this.dataWatcher.getWatchableObjectByte(19) & 1) != 0;
	}

	public float getWidth() {
		return Float.valueOf(this.dataWatcher.getWatchableObjectString(15)).floatValue();
	}

	public float getHeight() {
		return Float.valueOf(this.dataWatcher.getWatchableObjectString(16)).floatValue();
	}

	public double getMotY() {
		return Double.valueOf(this.dataWatcher.getWatchableObjectString(18)).doubleValue();
	}

	public boolean getIsRidden() {
		return (this.dataWatcher.getWatchableObjectByte(17) & 1) != 0;
	}

	public void capturePrey(Entity entity) {
		this.splorch();
		this.prevPosX = this.posX = entity.posX;
		this.prevPosY = this.posY = entity.posY + (double)0.01F;
		this.prevPosZ = this.posZ = entity.posZ;
		this.prevRotationYaw = this.rotationYaw = entity.rotationYaw;
		this.prevRotationPitch = this.rotationPitch = entity.rotationPitch;
		this.motionX = entity.motionX;
		this.motionY = entity.motionY;
		this.motionZ = entity.motionZ;
		this.setSize(this.getWidth(), this.getHeight());
		this.setPosition(this.posX, this.posY, this.posZ);
		entity.mountEntity(this);
		this.rotationYaw = this.rand.nextFloat() * 360.0F;
	}

	public void onUpdate() {
		super.onUpdate();
		if(this.getTexture() == 1) {
			this.texture = "/aether/mobs/swets.png";
			this.moveSpeed = 1.5F;
		} else {
			this.texture = "/aether/mobs/goldswets.png";
			this.moveSpeed = 3.0F;
		}

	}

	public void onLivingUpdate() {
		if(this.riddenByEntity != null && this.getIsTamed()) {
			if(this.isMovementBlocked()) {
				this.isJumping = false;
				this.moveStrafing = 0.0F;
				this.moveForward = 0.0F;
				this.randomYawVelocity = 0.0F;
			}

			boolean flag = this.isInWater();
			boolean flag1 = this.handleLavaMovement();
			if(this.isJumping) {
				if(flag) {
					this.motionY += (double)0.04F;
				} else if(flag1) {
					this.motionY += (double)0.04F;
				} else if(this.onGround) {
					this.jump();
				}
			}

			this.moveStrafing *= 0.98F;
			this.moveForward *= 0.98F;
			this.randomYawVelocity *= 0.9F;
			this.moveEntityWithHeading(this.moveStrafing, this.moveForward);
			List list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand((double)0.2F, 0.0D, (double)0.2F));
			if(list != null && list.size() > 0) {
				for(int i = 0; i < list.size(); ++i) {
					Entity entity = (Entity)list.get(i);
					if(entity.canBePushed()) {
						entity.applyEntityCollision(this);
					}
				}
			}

			this.updatePlayerActionState();
		} else {
			super.onLivingUpdate();
		}
	}

	public void updatePlayerActionState() {
		++this.entityAge;
		this.func_27021_X();
		if(this.getIsTamed() && this.riddenByEntity != null) {
			this.d_2();
		} else {
			if(!this.onGround && this.isJumping) {
				this.isJumping = false;
			} else if(this.onGround) {
				if(this.moveForward > 0.05F) {
					this.moveForward *= 12.0F / 16.0F;
				} else {
					this.moveForward = 0.0F;
				}
			}

			if(this.playerToAttack != null && this.riddenByEntity == null && this.health > 0) {
				this.faceEntity(this.playerToAttack, 10.0F, 10.0F);
			}

			if(this.playerToAttack != null && this.playerToAttack.isDead) {
				this.playerToAttack = null;
			}

			if(!this.onGround && this.motionY < (double)0.05F && this.flutter > 0) {
				this.motionY += (double)0.07F;
				--this.flutter;
			}

			if(this.ticker < 4) {
				++this.ticker;
			} else {
				if(this.onGround && this.riddenByEntity == null && this.hops != 0 && this.hops != 3) {
					this.hops = 0;
				}

				if(this.playerToAttack == null && this.riddenByEntity == null) {
					Entity entity = this.getPrey();
					if(entity != null) {
						this.playerToAttack = entity;
					}
				} else if(this.playerToAttack != null && this.riddenByEntity == null) {
					if(this.getDistanceToEntity(this.playerToAttack) <= 9.0F) {
						if(this.onGround && this.canEntityBeSeen(this.playerToAttack)) {
							this.splotch();
							this.flutter = 10;
							this.isJumping = true;
							this.moveForward = 1.0F;
							this.rotationYaw += 5.0F * (this.rand.nextFloat() - this.rand.nextFloat());
						}
					} else {
						this.playerToAttack = null;
						this.isJumping = false;
						this.moveForward = 0.0F;
					}
				} else if(this.riddenByEntity != null && this.onGround) {
					if(this.hops == 0) {
						this.splotch();
						this.onGround = false;
						this.motionY = (double)0.35F;
						this.moveForward = 0.8F;
						this.hops = 1;
						this.flutter = 5;
						this.rotationYaw += 20.0F * (this.rand.nextFloat() - this.rand.nextFloat());
					} else if(this.hops == 1) {
						this.splotch();
						this.onGround = false;
						this.motionY = (double)0.45F;
						this.moveForward = 0.9F;
						this.hops = 2;
						this.flutter = 5;
						this.rotationYaw += 20.0F * (this.rand.nextFloat() - this.rand.nextFloat());
					} else if(this.hops == 2) {
						this.splotch();
						this.onGround = false;
						this.motionY = 1.25D;
						this.moveForward = 1.25F;
						this.hops = 3;
						this.flutter = 5;
						this.rotationYaw += 20.0F * (this.rand.nextFloat() - this.rand.nextFloat());
					}
				}

				this.ticker = 0;
			}

			if(this.onGround && this.hops >= 3) {
				this.dissolve();
			}

		}
	}

	public void d_2() {
		if(this.riddenByEntity != null && this.riddenByEntity instanceof EntityLiving) {
			this.moveForward = 0.0F;
			this.moveStrafing = 0.0F;
			this.isJumping = false;
			mod_AetherMp.PackageAccess.EntityLiving.setFallDistance((EntityLiving)this.riddenByEntity, 0.0F);
			this.prevRotationYaw = this.rotationYaw = this.riddenByEntity.rotationYaw;
			this.prevRotationPitch = this.rotationPitch = 0.0F;
			EntityLiving entityliving = (EntityLiving)this.riddenByEntity;
			float f = 3.141593F;
			float f1 = f / 180.0F;
			float f2 = entityliving.rotationYaw * f1;
			boolean flag = mod_AetherMp.PackageAccess.EntityLiving.getIsJumping(entityliving);
			float forward = mod_AetherMp.PackageAccess.EntityLiving.getMoveForward(entityliving);
			float strafing = mod_AetherMp.PackageAccess.EntityLiving.getMoveStrafing(entityliving);
			if(!this.onGround) {
				if(forward > 0.1F) {
					if(this.getTexture() == 1) {
						this.motionX += (double)forward * -Math.sin((double)f2) * 0.125D;
						this.motionZ += (double)forward * Math.cos((double)f2) * 0.125D;
					} else {
						this.motionX += (double)forward * -Math.sin((double)f2) * 0.325D;
						this.motionZ += (double)forward * Math.cos((double)f2) * 0.125D;
					}
				} else if(forward < -0.1F) {
					if(this.getTexture() == 1) {
						this.motionX += (double)forward * -Math.sin((double)f2) * 0.125D;
						this.motionZ += (double)forward * Math.cos((double)f2) * 0.125D;
					} else {
						this.motionX += (double)forward * -Math.sin((double)f2) * 0.325D;
						this.motionZ += (double)forward * Math.cos((double)f2) * 0.125D;
					}
				}

				if(strafing > 0.1F) {
					if(this.getTexture() == 1) {
						this.motionX += (double)strafing * Math.cos((double)f2) * 0.125D;
						this.motionZ += (double)strafing * Math.sin((double)f2) * 0.125D;
					} else {
						this.motionX += (double)strafing * Math.cos((double)f2) * 0.325D;
						this.motionZ += (double)strafing * Math.sin((double)f2) * 0.125D;
					}
				} else if(strafing < -0.1F) {
					if(this.getTexture() == 1) {
						this.motionX += (double)strafing * Math.cos((double)f2) * 0.125D;
						this.motionZ += (double)strafing * Math.sin((double)f2) * 0.125D;
					} else {
						this.motionX += (double)strafing * Math.cos((double)f2) * 0.325D;
						this.motionZ += (double)strafing * Math.sin((double)f2) * 0.125D;
					}
				}

				if(this.motionY < (double)0.05F && this.flutter > 0 && flag) {
					this.motionY += (double)0.07F;
					--this.flutter;
				}
			} else {
				if(flag) {
					if(this.hops == 0) {
						this.onGround = false;
						this.motionY = (double)0.85F;
						this.hops = 1;
						this.flutter = 5;
					} else if(this.hops == 1) {
						this.onGround = false;
						this.motionY = (double)1.05F;
						this.hops = 2;
						this.flutter = 5;
					} else if(this.hops == 2) {
						this.onGround = false;
						this.motionY = 1.25D;
						this.flutter = 5;
					}
				} else if(forward <= 2.0F / 16.0F && forward >= -(2.0F / 16.0F) && strafing <= 2.0F / 16.0F && strafing >= -(2.0F / 16.0F)) {
					if(this.hops > 0) {
						this.hops = 0;
					}
				} else {
					this.onGround = false;
					this.motionY = (double)0.35F;
					this.hops = 0;
					this.flutter = 0;
				}

				mod_AetherMp.PackageAccess.EntityLiving.setMoveForward(entityliving, 0.0F);
				mod_AetherMp.PackageAccess.EntityLiving.setMoveStrafing(entityliving, 0.0F);
			}

			double d = Math.abs(Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ));
			if(d > (double)0.275F) {
				double d1 = 0.275D / d;
				this.motionX *= d1;
				this.motionZ *= d1;
			}
		}

	}
}
