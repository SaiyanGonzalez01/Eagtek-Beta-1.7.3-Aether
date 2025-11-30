package net.mine_diver.aethermp.entity;

import java.util.List;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityFlyingCow;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ModLoader;
import net.minecraft.src.ModLoaderMp;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherMp;

public class EntityFlyingCowMp extends EntityFlyingCow {
	@com.kcx.eagler.Reflectable
	public static EntityFlyingCowMp init(World world) {return new EntityFlyingCowMp(world);}
	private boolean touchedGround = true;

	public EntityFlyingCowMp(World world) {
		super(world);
	}

	public void onUpdate() {
		super.onUpdate();
		if(this.getSaddled() && this.texture != "/aether/mobs/Mob_FlyingCowSaddle.png") {
			this.texture = "/aether/mobs/Mob_FlyingCowSaddle.png";
		}

		if(this.worldObj.multiplayerWorld) {
			this.updatePlayerActionState();
		}

	}

	public void onLivingUpdate() {
		if(this.riddenByEntity == null) {
			super.onLivingUpdate();
		} else {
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

		}
	}

	public void updatePlayerActionState() {
		if(this.worldObj.multiplayerWorld && this.riddenByEntity != null && this.riddenByEntity instanceof EntityLiving) {
			Packet230ModLoader packet = new Packet230ModLoader();
			packet.packetType = 61;
			EntityLiving entityliving = (EntityLiving)this.riddenByEntity;
			this.moveForward = 0.0F;
			this.moveStrafing = 0.0F;
			this.isJumping = false;
			mod_AetherMp.PackageAccess.EntityLiving.setFallDistance(entityliving, 0.0F);
			this.prevRotationYaw = this.rotationYaw = this.riddenByEntity.rotationYaw;
			this.prevRotationPitch = this.rotationPitch = this.riddenByEntity.rotationPitch;
			float f = 3.141593F;
			float f1 = f / 180.0F;
			float forward = mod_AetherMp.PackageAccess.EntityLiving.getMoveForward(entityliving);
			float strafing = mod_AetherMp.PackageAccess.EntityLiving.getMoveStrafing(entityliving);
			boolean jump = mod_AetherMp.PackageAccess.EntityLiving.getIsJumping(entityliving);
			float d;
			if(forward > 0.1F) {
				d = entityliving.rotationYaw * f1;
				this.motionX += (double)forward * -Math.sin((double)d) * (double)0.175F;
				this.motionZ += (double)forward * Math.cos((double)d) * (double)0.175F;
			} else if(forward < -0.1F) {
				d = entityliving.rotationYaw * f1;
				this.motionX += (double)forward * -Math.sin((double)d) * (double)0.175F;
				this.motionZ += (double)forward * Math.cos((double)d) * (double)0.175F;
			}

			if(strafing > 0.1F) {
				d = entityliving.rotationYaw * f1;
				this.motionX += (double)strafing * Math.cos((double)d) * (double)0.175F;
				this.motionZ += (double)strafing * Math.sin((double)d) * (double)0.175F;
			} else if(strafing < -0.1F) {
				d = entityliving.rotationYaw * f1;
				this.motionX += (double)strafing * Math.cos((double)d) * (double)0.175F;
				this.motionZ += (double)strafing * Math.sin((double)d) * (double)0.175F;
			}

			if(this.onGround && jump) {
				this.onGround = false;
				this.motionY = 1.4D;
				jpress = true;
				--this.jrem;
				packet.dataInt = new int[]{1, this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
			} else if(this.handleWaterMovement() && jump) {
				this.motionY = 0.5D;
				jpress = true;
				--this.jrem;
				packet.dataInt = new int[]{1, this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
			} else if(this.jrem > 0 && !this.jpress && jump) {
				this.motionY = 1.2D;
				jpress = true;
				--this.jrem;
				packet.dataInt = new int[]{1, this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
			} else if(this.onGround && !this.touchedGround) {
				this.touchedGround = true;
				packet.dataInt = new int[]{0, this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
			}

			if(jpress && !jump) {
				jpress = false;
			}

			if(this.touchedGround && !this.onGround) {
				this.touchedGround = false;
			}

			double d1 = Math.abs(Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ));
			if(d1 > 0.375D) {
				double packetMove = 0.375D / d1;
				this.motionX *= packetMove;
				this.motionZ *= packetMove;
			}

			this.rotationYaw = entityliving.rotationYaw;
			Packet230ModLoader packetMove1 = new Packet230ModLoader();
			packetMove1.packetType = 69;
			packetMove1.dataFloat = new float[]{(float)this.motionX, (float)this.motionY, (float)this.motionZ, (float)this.posX, (float)this.posY, (float)this.posZ, this.rotationYaw, this.rotationPitch};
			ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packetMove1);
		}
	}

	public boolean interact(EntityPlayer entityplayer) {
		if(!this.getSaddled() && entityplayer.inventory.getCurrentItem() != null && entityplayer.inventory.getCurrentItem().itemID == Item.saddle.shiftedIndex) {
			entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, (ItemStack)null);
			this.setSaddled(true);
			return true;
		} else if(!this.getSaddled() || this.worldObj.multiplayerWorld || this.riddenByEntity != null && this.riddenByEntity != entityplayer) {
			return false;
		} else {
			entityplayer.mountEntity(this);
			return true;
		}
	}

	public boolean getSaddled() {
		return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
	}

	public void setSaddled(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(16, Byte.valueOf((byte)1));
			this.texture = "/aether/mobs/Mob_FlyingCowSaddle.png";
		} else {
			this.dataWatcher.updateObject(16, Byte.valueOf((byte)0));
			this.texture = "/aether/mobs/Mob_FlyingCowBase.png";
		}

	}
}
