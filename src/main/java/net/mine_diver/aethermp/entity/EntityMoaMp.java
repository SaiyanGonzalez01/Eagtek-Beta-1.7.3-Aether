package net.mine_diver.aethermp.entity;

import java.util.List;
import net.minecraft.src.AetherItems;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityMoa;
import net.minecraft.src.EntityOtherPlayerMP;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.MoaColour;
import net.minecraft.src.ModLoader;
import net.minecraft.src.ModLoaderMp;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherMp;

public class EntityMoaMp extends EntityMoa {
	@com.kcx.eagler.Reflectable
	public static EntityMoaMp init(World world) {return new EntityMoaMp(world);}
	public EntityMoaMp(World world) {
		this(world, false, false, false);
	}

	public EntityMoaMp(World world, boolean babyBool, boolean grownBool, boolean saddledBool) {
		this(world, babyBool, grownBool, saddledBool, MoaColour.pickRandomMoa());
	}

	public EntityMoaMp(World world, boolean babyBool, boolean grownBool, boolean saddledBool, MoaColour moaColour) {
		super(world);
		this.dataWatcher.addObject(16, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(17, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(18, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(19, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(20, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(21, Byte.valueOf((byte)0));
		this.setPetalsEaten(0);
		this.setWellFed(false);
		this.followPlayer = false;
		this.baby = false;
		this.grown = false;
		this.saddled = false;
		this.destPos = 0.0F;
		this.field_755_h = 1.0F;
		this.stepHeight = 1.0F;
		this.jrem = 0;
		this.setBaby(babyBool);
		this.setGrown(grownBool);
		this.setSaddled(saddledBool);
		this.setColor(moaColour.ID);
		if(this.getBaby()) {
			this.setSize(0.4F, 0.5F);
		} else {
			this.setSize(1.0F, 2.0F);
		}

		this.colour = moaColour;
		this.texture = this.colour.getTexture(this.saddled);
		this.health = 40;
		this.timeUntilNextEgg = this.rand.nextInt(6000) + 6000;
		this.texture = MoaColour.getColour(this.getColor()).getTexture(this.getSaddled());
	}

	public void onLivingUpdate() {
		this.onLivingUpdateMP();
		if(this.getBaby()) {
			this.setSize(0.4F, 0.5F);
		} else {
			this.setSize(1.0F, 2.0F);
		}

		this.texture = MoaColour.getColour(this.getColor()).getTexture(this.getSaddled());
		this.field_756_e = this.field_752_b;
		this.field_757_d = this.destPos;
		this.destPos = (float)((double)this.destPos + (double)(this.onGround ? -1 : 4) * 0.05D);
		if(this.destPos < 0.01F) {
			this.destPos = 0.01F;
		}

		if(this.destPos > 1.0F) {
			this.destPos = 1.0F;
		}

		if(this.onGround) {
			this.destPos = 0.0F;
			this.jpress = false;
			if(this.riddenByEntity != null && this.riddenByEntity instanceof EntityPlayer) {
				this.jrem = MoaColour.getColour(this.getColor()).jumps;
				Packet230ModLoader packet = new Packet230ModLoader();
				packet.packetType = 60;
				packet.dataInt = new int[]{this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
			}
		}

		if(!this.onGround && this.field_755_h < 1.0F) {
			this.field_755_h = 1.0F;
		}

		this.field_755_h = (float)((double)this.field_755_h * 0.9D);
		if(!this.onGround && this.motionY < 0.0D) {
			if(this.riddenByEntity == null) {
				this.motionY *= 0.6D;
			} else {
				this.motionY *= 0.6375D;
			}
		}

		this.field_752_b += this.field_755_h * 2.0F;
		if(!this.worldObj.multiplayerWorld && !this.getBaby() && --this.timeUntilNextEgg <= 0) {
			this.worldObj.playSoundAtEntity(this, "mob.chickenplop", 1.0F, (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F);
			this.entityDropItem(new ItemStack(AetherItems.MoaEgg, 1, this.getColor()), 0.0F);
			this.timeUntilNextEgg = this.rand.nextInt(6000) + 6000;
		}

		if(this.getWellFed() && this.rand.nextInt(2000) == 0) {
			this.setWellFed(false);
		}

		if(this.getSaddled() && this.riddenByEntity == null) {
			this.moveSpeed = 0.0F;
		} else {
			this.moveSpeed = 0.7F;
		}

		this.updatePlayerActionState();
	}

	public void onLivingUpdateMP() {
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
		if(this.riddenByEntity != null && this.riddenByEntity instanceof EntityLiving) {
			this.moveForward = 0.0F;
			this.moveStrafing = 0.0F;
			this.isJumping = false;
			mod_AetherMp.PackageAccess.EntityLiving.setFallDistance((EntityLiving)this.riddenByEntity, 0.0F);
			this.prevRotationYaw = this.rotationYaw = this.riddenByEntity.rotationYaw;
			this.prevRotationPitch = this.rotationPitch = this.riddenByEntity.rotationPitch;
			EntityLiving entityliving = (EntityLiving)this.riddenByEntity;
			float f = 3.141593F;
			float f1 = f / 180.0F;
			float forward = mod_AetherMp.PackageAccess.EntityLiving.getMoveForward(entityliving);
			float strafing = mod_AetherMp.PackageAccess.EntityLiving.getMoveStrafing(entityliving);
			boolean jump = mod_AetherMp.PackageAccess.EntityLiving.getIsJumping(entityliving);
			Packet230ModLoader packet = new Packet230ModLoader();
			packet.packetType = 60;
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
				this.motionY = 0.875D;
				this.jpress = true;
				--this.jrem;
				packet.dataInt = new int[]{this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
			} else if(this.handleWaterMovement() && jump) {
				this.motionY = 0.5D;
				this.jpress = true;
				--this.jrem;
				packet.dataInt = new int[]{this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
			} else if(this.jrem > 0 && !this.jpress && jump) {
				this.motionY = 0.75D;
				this.jpress = true;
				--this.jrem;
				packet.dataInt = new int[]{this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
			}

			if(this.jpress && !jump) {
				this.jpress = false;
			}

			double d1 = Math.abs(Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ));
			if(d1 > 0.375D) {
				double packetMove = 0.375D / d1;
				this.motionX *= packetMove;
				this.motionZ *= packetMove;
			}

			Packet230ModLoader packetMove1 = new Packet230ModLoader();
			packetMove1.packetType = 69;
			packetMove1.dataFloat = new float[]{(float)this.motionX, (float)this.motionY, (float)this.motionZ, (float)this.posX, (float)this.posY, (float)this.posZ, this.rotationYaw, this.rotationPitch};
			ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packetMove1);
		} else {
			super.updatePlayerActionState();
		}
	}

	public void writeEntityToNBT(NBTTagCompound nbttagcompound) {
		super.writeEntityToNBT(nbttagcompound);
		nbttagcompound.setBoolean("Baby", this.getBaby());
		nbttagcompound.setBoolean("Grown", this.getGrown());
		nbttagcompound.setBoolean("Saddled", this.getSaddled());
		nbttagcompound.setInteger("ColorNumber", this.getColor());
		nbttagcompound.setBoolean("WellFed", this.getWellFed());
		nbttagcompound.setInteger("PetalsEaten", this.getPetalsEaten());
	}

	public void readEntityFromNBT(NBTTagCompound nbttagcompound) {
		super.readEntityFromNBT(nbttagcompound);
		this.setBaby(nbttagcompound.getBoolean("Baby"));
		this.setGrown(nbttagcompound.getBoolean("Grown"));
		this.setSaddled(nbttagcompound.getBoolean("Saddled"));
		this.setColor(nbttagcompound.getInteger("ColorNumber"));
		this.setWellFed(nbttagcompound.getBoolean("WellFed"));
		this.setPetalsEaten(nbttagcompound.getInteger("PetalsEaten"));
		if(this.getBaby()) {
			this.setGrown(false);
			this.setSaddled(false);
		}

		if(this.getGrown()) {
			this.setBaby(false);
			this.setSaddled(false);
		}

		if(this.getSaddled()) {
			this.setBaby(false);
			this.setGrown(false);
		}

		this.texture = MoaColour.getColour(this.getColor()).getTexture(this.getSaddled());
	}

	public boolean interact(EntityPlayer entityplayer) {
		if(!this.getSaddled() && this.getGrown() && !this.getBaby() && entityplayer.inventory.getCurrentItem() != null && entityplayer.inventory.getCurrentItem().itemID == Item.saddle.shiftedIndex) {
			entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, (ItemStack)null);
			this.setSaddled(true);
			this.setGrown(false);
			this.texture = MoaColour.getColour(this.getColor()).getTexture(this.getSaddled());
			return true;
		} else if(!this.getSaddled() || this.worldObj.multiplayerWorld || this.riddenByEntity != null && this.riddenByEntity != entityplayer) {
			if(!this.getSaddled() || !(entityplayer instanceof EntityOtherPlayerMP) || this.riddenByEntity != null && this.riddenByEntity != entityplayer) {
				if(!this.getWellFed() && !this.getSaddled() && this.getBaby() && !this.getGrown()) {
					ItemStack itemstack = entityplayer.inventory.getCurrentItem();
					if(itemstack != null && itemstack.itemID == AetherItems.AechorPetal.shiftedIndex) {
						this.setPetalsEaten(this.getPetalsEaten() + 1);
						entityplayer.inventory.decrStackSize(entityplayer.inventory.currentItem, 1);
						if(this.getPetalsEaten() > MoaColour.getColour(this.getColor()).jumps) {
							this.setGrown(true);
							this.setBaby(false);
						}

						this.setWellFed(true);
					}

					return true;
				} else {
					if(!this.getSaddled() && (this.getBaby() || this.getGrown())) {
						if(!this.followPlayer) {
							this.followPlayer = true;
							this.playerToAttack = entityplayer;
						} else {
							this.followPlayer = false;
							this.playerToAttack = null;
						}
					}

					return true;
				}
			} else {
				entityplayer.mountEntity(this);
				return true;
			}
		} else {
			entityplayer.mountEntity(this);
			entityplayer.prevRotationYaw = entityplayer.rotationYaw = this.rotationYaw;
			return true;
		}
	}

	public boolean canDespawn() {
		return !this.getBaby() && !this.getGrown() && !this.getSaddled();
	}

	public boolean getBaby() {
		return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
	}

	public void setBaby(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(16, Byte.valueOf((byte)1));
		} else {
			this.dataWatcher.updateObject(16, Byte.valueOf((byte)0));
		}

	}

	public boolean getSaddled() {
		return (this.dataWatcher.getWatchableObjectByte(17) & 1) != 0;
	}

	public void setSaddled(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(17, Byte.valueOf((byte)1));
		} else {
			this.dataWatcher.updateObject(17, Byte.valueOf((byte)0));
		}

	}

	public boolean getGrown() {
		return (this.dataWatcher.getWatchableObjectByte(18) & 1) != 0;
	}

	public void setGrown(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(18, Byte.valueOf((byte)1));
		} else {
			this.dataWatcher.updateObject(18, Byte.valueOf((byte)0));
		}

	}

	public int getColor() {
		return this.dataWatcher.getWatchableObjectByte(19);
	}

	public void setColor(int i) {
		this.dataWatcher.updateObject(19, Byte.valueOf((byte)i));
	}

	public int getPetalsEaten() {
		return this.dataWatcher.getWatchableObjectByte(20);
	}

	public void setPetalsEaten(int i) {
		this.dataWatcher.updateObject(20, Byte.valueOf((byte)i));
	}

	public boolean getWellFed() {
		return (this.dataWatcher.getWatchableObjectByte(21) & 1) != 0;
	}

	public void setWellFed(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(21, Byte.valueOf((byte)1));
		} else {
			this.dataWatcher.updateObject(21, Byte.valueOf((byte)0));
		}

	}
}
