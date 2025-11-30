package meefy.aetherexpansion.entities;

import java.util.HashMap;
import java.util.List;
import meefy.aetherexpansion.achievements.AetherExpansionAchievements;
import net.minecraft.client.Minecraft;
import net.minecraft.src.Achievement;
import net.minecraft.src.AetherItems;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityAetherAnimal;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntitySlime;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ModLoader;
import net.minecraft.src.ModLoaderMp;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;

public class EntityOrangeMoa extends EntityAetherAnimal {
	@com.kcx.eagler.Reflectable
	public static EntityOrangeMoa init(World world) {return new EntityOrangeMoa(world);}
	@com.kcx.eagler.Reflectable
	public static EntityOrangeMoa ride(World world, double x, double y, double z) {return new EntityOrangeMoa(world, x, y, z);}
	public static Minecraft mc = ModLoader.getMinecraftInstance();
	public float field_752_b;
	public float destPos;
	public float field_757_d;
	public float field_756_e;
	public float field_755_h;
	public int jrem;
	boolean followPlayer;
	public boolean jpress;
	public float speedfactor;
	private float jumpFactor;
	public int tickToShoot;
	private String text;
	private static HashMap<Integer, String> armorList = new HashMap();
	private int petalsEaten;
	private boolean wellFed;
	private boolean constructed;
	private int tick;

	public EntityOrangeMoa(World world) {
		this(world, false, false);
	}

	public EntityOrangeMoa(World world, double x, double y, double z) {
		this(world, false, false);
		this.setPosition(x, y, z);
	}

	public EntityOrangeMoa(World world, boolean babyBool, boolean saddleBool) {
		super(world);
		this.speedfactor = 1.0F;
		this.jumpFactor = 1.0F;
		this.tickToShoot = 0;
		this.text = "/meefy/aetherexpansion/mobs/Moa.png";
		this.petalsEaten = 0;
		this.wellFed = false;
		this.tick = 0;
		this.followPlayer = false;
		this.field_755_h = 1.0F;
		this.stepHeight = 1.0F;
		this.jrem = this.getMaxJumps();
		this.texture = this.text;
		if(babyBool) {
			this.setSize(0.4F, 0.5F);
		} else {
			this.setSize(1.0F, 2.0F);
		}

		this.health = 40;
		this.setBaby(babyBool);
		this.setSaddled(saddleBool);
		this.constructed = false;
	}

	public void entityInit() {
		this.dataWatcher.addObject(16, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(17, Byte.valueOf((byte)1));
		this.dataWatcher.addObject(19, Byte.valueOf((byte)-1));
		this.dataWatcher.addObject(23, Byte.valueOf((byte)5));
		this.dataWatcher.addObject(18, Byte.valueOf((byte)3));
		this.dataWatcher.addObject(20, Byte.valueOf((byte)3));
		this.dataWatcher.addObject(21, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(22, Byte.valueOf((byte)0));
	}

	public boolean getShoot() {
		return (this.dataWatcher.getWatchableObjectByte(22) & 1) != 0;
	}

	public void setShoot(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(22, Byte.valueOf((byte)1));
		} else {
			this.dataWatcher.updateObject(22, Byte.valueOf((byte)0));
		}

	}

	public boolean getFireball() {
		return (this.dataWatcher.getWatchableObjectByte(21) & 1) != 0;
	}

	public void setFireball(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(21, Byte.valueOf((byte)1));
		} else {
			this.dataWatcher.updateObject(21, Byte.valueOf((byte)0));
		}

	}

	public byte getUpgradeIncrease() {
		return this.dataWatcher.getWatchableObjectByte(20);
	}

	public void setUpgradeIncrease(int i) {
		this.dataWatcher.updateObject(20, Byte.valueOf((byte)i));
	}

	public byte getUpgrades() {
		return this.dataWatcher.getWatchableObjectByte(18);
	}

	public void setUpgrades(int i) {
		this.dataWatcher.updateObject(18, Byte.valueOf((byte)i));
	}

	public int getArmor() {
		byte i = this.dataWatcher.getWatchableObjectByte(19);
		return i;
	}

	public void setArmor(int i) {
		this.dataWatcher.updateObject(19, Byte.valueOf((byte)i));
	}

	public byte getMaxJumps() {
		return this.dataWatcher.getWatchableObjectByte(23);
	}

	public void setMaxJumps(int i) {
		this.dataWatcher.updateObject(23, Byte.valueOf((byte)i));
	}

	public boolean getSaddled() {
		return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
	}

	public void setSaddled(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(16, Byte.valueOf((byte)1));
		} else {
			this.dataWatcher.updateObject(16, Byte.valueOf((byte)0));
		}

	}

	public boolean getBaby() {
		return (this.dataWatcher.getWatchableObjectByte(17) & 1) != 0;
	}

	public void setBaby(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(17, Byte.valueOf((byte)1));
		} else {
			this.dataWatcher.updateObject(17, Byte.valueOf((byte)0));
		}

	}

	public void onUpdate() {
		super.onUpdate();
		if(!this.getBaby() && this.getSaddled()) {
			this.texture = (String)armorList.get(Integer.valueOf(this.getArmor()));
		}

		this.ignoreFrustumCheck = this.riddenByEntity == mc.thePlayer;
	}

	private void onLivingUpdateMP() {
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

	protected void func_31026_E() {
		if(!this.worldObj.multiplayerWorld) {
			super.func_31026_E();
		}

	}

	public void onLivingUpdate() {
		if(!this.worldObj.multiplayerWorld) {
			if(this.getBaby()) {
				this.setSize(0.4F, 0.5F);
			} else {
				this.setSize(1.0F, 2.0F);
			}

			super.onLivingUpdate();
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
				this.jrem = this.getMaxJumps();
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
			if(this.getSaddled() && this.riddenByEntity == null) {
				this.moveSpeed = 0.0F;
			} else {
				this.moveSpeed = 0.7F;
			}

			if(this.wellFed && this.rand.nextInt(2000) == 0) {
				this.wellFed = false;
			}

			if(this.getFireball()) {
				if(this.tickToShoot < 100 && !this.getShoot()) {
					++this.tickToShoot;
				} else if(this.tickToShoot == 100 && !this.getShoot()) {
					this.setShoot(true);
					this.tickToShoot = 0;
				}
			}
		} else {
			Packet230ModLoader packet;
			if(this.tick < 5) {
				++this.tick;
			} else if(!this.constructed && this.tick >= 5) {
				this.constructed = true;
				packet = new Packet230ModLoader();
				packet.packetType = 42;
				packet.dataInt = new int[]{this.entityId};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), packet);
			}

			this.onLivingUpdateMP();
			if(this.getBaby()) {
				this.setSize(0.4F, 0.5F);
			} else {
				this.setSize(1.0F, 2.0F);
			}

			if(!this.getBaby() && this.getSaddled()) {
				this.texture = (String)armorList.get(Integer.valueOf(this.getArmor()));
			} else {
				this.texture = this.text;
			}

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
					this.jrem = this.getMaxJumps();
					packet = new Packet230ModLoader();
					packet.packetType = 40;
					packet.dataInt = new int[]{this.jrem};
					ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), packet);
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
			if(this.getSaddled() && this.riddenByEntity == null) {
				this.moveSpeed = 0.0F;
			} else {
				this.moveSpeed = 0.7F;
			}

			this.updatePlayerActionState();
		}

	}

	protected void fall(float f1) {
	}

	public boolean attackEntityFrom(Entity entity, int i) {
		int armor = this.getArmor();
		if(armor == 1 || armor == 3) {
			i = (int)Math.round((double)i * 0.8D);
		}

		if(armor == 2 || armor == 4) {
			i = (int)Math.round((double)i * 0.75D);
		}

		if(armor == 0) {
			i = (int)Math.round((double)i * 0.85D);
		}

		boolean flag = super.attackEntityFrom(entity, i);
		if(flag && this.riddenByEntity != null && (this.health <= 0 || this.rand.nextInt(3) == 0)) {
			this.riddenByEntity.mountEntity(this);
		}

		return flag;
	}

	public void updatePlayerActionState() {
		if(this.riddenByEntity != null && this.riddenByEntity instanceof EntityLiving) {
			this.moveForward = 0.0F;
			this.moveStrafing = 0.0F;
			this.isJumping = false;
			mod_AetherExpansion.setFallDistanceEntity(this.riddenByEntity, 0.0F);
			this.prevRotationYaw = this.rotationYaw = this.riddenByEntity.rotationYaw;
			this.prevRotationPitch = this.rotationPitch = this.riddenByEntity.rotationPitch;
			EntityLiving entityliving = (EntityLiving)this.riddenByEntity;
			float f = 3.141593F;
			float f1 = f / 180.0F;
			float forward = mod_AetherExpansion.getMoveForward(entityliving);
			float strafing = mod_AetherExpansion.getMoveStrafing(entityliving);
			boolean jumping = mod_AetherExpansion.isJumpingEntity(entityliving);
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

			Packet230ModLoader d1;
			if(this.onGround && jumping) {
				this.onGround = false;
				if(this.getArmor() == 4) {
					this.jumpFactor = 1.25F;
				} else {
					this.jumpFactor = 1.0F;
				}

				this.motionY = 0.875D * (double)this.jumpFactor;
				this.jpress = true;
				--this.jrem;
				d1 = new Packet230ModLoader();
				d1.packetType = 40;
				d1.dataInt = new int[]{this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), d1);
			} else if(this.handleWaterMovement() && jumping) {
				if(this.getArmor() == 4) {
					this.jumpFactor = 1.25F;
				} else {
					this.jumpFactor = 1.0F;
				}

				this.motionY = 0.5D * (double)this.jumpFactor;
				this.jpress = true;
				--this.jrem;
				d1 = new Packet230ModLoader();
				d1.packetType = 40;
				d1.dataInt = new int[]{this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), d1);
			} else if(this.jrem > 0 && !this.jpress && jumping) {
				if(this.getArmor() == 4) {
					this.jumpFactor = 1.25F;
				} else {
					this.jumpFactor = 1.0F;
				}

				this.motionY = 0.75D * (double)this.jumpFactor;
				this.jpress = true;
				--this.jrem;
				d1 = new Packet230ModLoader();
				d1.packetType = 40;
				d1.dataInt = new int[]{this.jrem};
				ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), d1);
			}

			if(this.jpress && !jumping) {
				this.jpress = false;
			}

			double d2 = Math.abs(Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ));
			if(d2 > 0.375D) {
				double packetMove = 0.375D / d2;
				this.motionX = this.motionX * packetMove * (double)this.speedfactor;
				this.motionZ = this.motionZ * packetMove * (double)this.speedfactor;
			}

			Packet230ModLoader packetMove1 = new Packet230ModLoader();
			packetMove1.packetType = 41;
			packetMove1.dataString = new String[]{String.valueOf(this.motionX), String.valueOf(this.motionY), String.valueOf(this.motionZ), String.valueOf(this.posX), String.valueOf(this.posY), String.valueOf(this.posZ), String.valueOf(this.rotationYaw), String.valueOf(this.rotationPitch)};
			ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherExpansion.class), packetMove1);
		} else {
			super.updatePlayerActionState();
		}
	}

	public void writeEntityToNBT(NBTTagCompound nbttagcompound) {
		super.writeEntityToNBT(nbttagcompound);
		nbttagcompound.setShort("Remaining", (short)this.jrem);
		nbttagcompound.setBoolean("followPlayer", this.followPlayer);
		nbttagcompound.setInteger("Upgrades", this.getUpgrades());
		nbttagcompound.setInteger("MaxJumps", this.getMaxJumps());
		nbttagcompound.setFloat("SpeedFactor", this.speedfactor);
		nbttagcompound.setInteger("UpgradeIncrease", this.getUpgradeIncrease());
		nbttagcompound.setInteger("Armor", this.getArmor());
		nbttagcompound.setInteger("FireballTicks", this.tickToShoot);
		nbttagcompound.setBoolean("CanShoot", this.getFireball());
		nbttagcompound.setBoolean("HasShoot", this.getShoot());
		nbttagcompound.setBoolean("Baby", this.getBaby());
		nbttagcompound.setBoolean("Saddled", this.getSaddled());
		nbttagcompound.setInteger("PetalsEaten", this.petalsEaten);
		nbttagcompound.setBoolean("WellFed", this.wellFed);
	}

	public void readEntityFromNBT(NBTTagCompound nbttagcompound) {
		super.readEntityFromNBT(nbttagcompound);
		this.jrem = nbttagcompound.getShort("Remaining");
		this.followPlayer = nbttagcompound.getBoolean("followPlayer");
		this.setUpgrades(nbttagcompound.getInteger("Upgrades"));
		this.setMaxJumps(nbttagcompound.getInteger("MaxJumps"));
		this.speedfactor = nbttagcompound.getFloat("SpeedFactor");
		this.setUpgradeIncrease(nbttagcompound.getInteger("UpgradeIncrease"));
		this.setArmor(nbttagcompound.getInteger("Armor"));
		this.tickToShoot = nbttagcompound.getInteger("FireballTicks");
		this.setFireball(nbttagcompound.getBoolean("CanShoot"));
		this.setShoot(nbttagcompound.getBoolean("HasShoot"));
		this.setBaby(nbttagcompound.getBoolean("Baby"));
		this.setSaddled(nbttagcompound.getBoolean("Saddled"));
		this.petalsEaten = nbttagcompound.getInteger("PetalsEaten");
		this.wellFed = nbttagcompound.getBoolean("WellFed");
	}

	protected String getLivingSound() {
		return "aether.sound.mobs.moa.idleCall";
	}

	protected String getHurtSound() {
		return "aether.sound.mobs.moa.idleCall";
	}

	protected String getDeathSound() {
		return "aether.sound.mobs.moa.idleCall";
	}

	public boolean interact(EntityPlayer entityplayer) {
		if(this.worldObj.multiplayerWorld) {
			return true;
		} else {
			ItemStack stack = entityplayer.inventory.getCurrentItem();
			if(!this.wellFed && this.getBaby() && stack != null && stack.itemID == mod_AetherExpansion.itemGoldenElixir.shiftedIndex) {
				if(stack.stackSize == 1) {
					entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, (ItemStack)null);
				} else {
					--stack.stackSize;
					entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, stack);
				}

				++this.petalsEaten;
				if(this.petalsEaten > 10) {
					this.setBaby(false);
				}

				this.wellFed = true;
			}

			if(!this.getBaby() && !this.getSaddled() && stack != null && stack.itemID == Item.saddle.shiftedIndex) {
				entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, (ItemStack)null);
				this.setSaddled(true);
				this.texture = "/meefy/aetherexpansion/mobs/OrangeSaddledMoa.png";
				return true;
			} else if(this.getSaddled() && !this.getBaby()) {
				Achievement a = AetherExpansionAchievements.pimpMoa;
				if(entityplayer.isSneaking()) {
					if(stack != null && stack.itemID == mod_AetherExpansion.itemMoaArmor.shiftedIndex && this.getArmor() == -1) {
						AetherExpansionAchievements.giveAchievement(a, entityplayer);
						this.setArmor(stack.getItemDamage());
						this.texture = (String)armorList.get(Integer.valueOf(this.getArmor()));
						entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, (ItemStack)null);
					} else if(stack == null && this.getArmor() != -1) {
						AetherExpansionAchievements.giveAchievement(a, entityplayer);
						this.texture = "/meefy/aetherexpansion/mobs/OrangeSaddledMoa.png";
						ItemStack itemstack = new ItemStack(mod_AetherExpansion.itemMoaArmor, 1, this.getArmor());
						this.setArmor(-1);
						entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, itemstack);
					}
				} else if(stack != null && stack.itemID == mod_AetherExpansion.itemGoldenElixir.shiftedIndex) {
					if(this.health >= 40) {
						return true;
					}

					if(stack.stackSize == 1) {
						entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, (ItemStack)null);
					} else {
						--stack.stackSize;
						entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, stack);
					}

					if(this.health <= 30) {
						this.health += 10;
					} else {
						this.health = 40;
					}
				} else if(stack != null && stack.itemID == mod_AetherExpansion.itemVoidTomato.shiftedIndex) {
					if(this.getUpgradeIncrease() <= 0) {
						return true;
					}

					AetherExpansionAchievements.giveAchievement(a, entityplayer);
					if(stack.stackSize == 1) {
						entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, (ItemStack)null);
					} else {
						--stack.stackSize;
						entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, stack);
					}

					this.setUpgradeIncrease(this.getUpgradeIncrease() - 1);
					this.setUpgrades(this.getUpgrades() + 1);
				} else if(stack != null && stack.itemID == AetherItems.GoldenFeather.shiftedIndex) {
					if(this.getUpgrades() <= 0 || this.getMaxJumps() >= 10) {
						return true;
					}

					AetherExpansionAchievements.giveAchievement(a, entityplayer);
					if(stack.stackSize == 1) {
						entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, (ItemStack)null);
					} else {
						--stack.stackSize;
						entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, stack);
					}

					this.setUpgrades(this.getUpgrades() - 1);
					this.setMaxJumps(this.getMaxJumps() + 1);
				} else if(stack != null && stack.itemID == mod_AetherExpansion.itemFlameGem.shiftedIndex) {
					if(this.getUpgrades() <= 0 || this.getFireball()) {
						return true;
					}

					AetherExpansionAchievements.giveAchievement(a, entityplayer);
					if(stack.stackSize == 1) {
						entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, (ItemStack)null);
					} else {
						--stack.stackSize;
						entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, stack);
					}

					this.setUpgrades(this.getUpgrades() - 1);
					this.setFireball(true);
				} else if(stack != null && stack.itemID == mod_AetherExpansion.itemGoldenBrew.shiftedIndex) {
					if(this.getUpgrades() <= 0 || (double)this.speedfactor >= 1.4D) {
						return true;
					}

					AetherExpansionAchievements.giveAchievement(a, entityplayer);
					entityplayer.inventory.setInventorySlotContents(entityplayer.inventory.currentItem, new ItemStack(AetherItems.Bucket, 1, 0));
					this.setUpgrades(this.getUpgrades() - 1);
					this.speedfactor = (float)((double)this.speedfactor + 0.1D);
				} else if(!this.worldObj.multiplayerWorld && (this.riddenByEntity == null || this.riddenByEntity == entityplayer)) {
					entityplayer.mountEntity(this);
					entityplayer.prevRotationYaw = entityplayer.rotationYaw = this.rotationYaw;
					return true;
				}

				return true;
			} else {
				return true;
			}
		}
	}

	public boolean canDespawn() {
		return false;
	}

	protected boolean canTriggerWalking() {
		return false;
	}

	static {
		armorList.put(Integer.valueOf(-1), "/meefy/aetherexpansion/mobs/OrangeSaddledMoa.png");
		armorList.put(Integer.valueOf(0), "/meefy/aetherexpansion/mobs/Gold_Armored_Moa_Saddled.png");
		armorList.put(Integer.valueOf(1), "/meefy/aetherexpansion/mobs/MosSaddle.png");
		armorList.put(Integer.valueOf(2), "/meefy/aetherexpansion/mobs/Diamond_Armored_Moa_Saddled.png");
		armorList.put(Integer.valueOf(3), "/meefy/aetherexpansion/mobs/Zanite_Armored_Moa_Saddled.png");
		armorList.put(Integer.valueOf(4), "/meefy/aetherexpansion/mobs/Gravitite_Armored_Moa_Saddled.png");
	}
}
