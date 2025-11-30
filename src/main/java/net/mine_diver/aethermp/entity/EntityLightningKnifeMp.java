package net.mine_diver.aethermp.entity;

import net.minecraft.src.Entity;
import net.minecraft.src.EntityLightningKnife;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.ISpawnable;
import net.minecraft.src.MathHelper;
import net.minecraft.src.ModLoader;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;

public class EntityLightningKnifeMp extends EntityLightningKnife implements ISpawnable {
	@com.kcx.eagler.Reflectable
	public static EntityLightningKnifeMp init(World world) {return new EntityLightningKnifeMp(world);}
	public EntityLightningKnifeMp(World world) {
		super(world);
	}

	public void spawn(Packet230ModLoader packet) {
		this.entityId = packet.dataInt[0];
		Entity entity = EntityManager.getEntityByID(packet.dataInt[1]);
		EntityLiving thrower = null;

		try {
			if(entity instanceof EntityLiving) {
				this.thrower = (EntityLiving)thrower;
			}

			this.xTileSnowball = -1;
			this.yTileSnowball = -1;
			this.zTileSnowball = -1;
			this.inTileSnowball = 0;
			this.inGroundSnowball = false;
			this.ticksInAirSnowball = 0;
			this.shakeSnowball = 0;
		} catch (Exception var5) {
			throw new RuntimeException(var5);
		}

		this.setSize(0.25F, 0.25F);
		this.setLocationAndAngles(thrower.posX, thrower.posY + (double)thrower.getEyeHeight(), thrower.posZ, thrower.rotationYaw, thrower.rotationPitch);
		this.posX -= (double)(MathHelper.cos(this.rotationYaw / 180.0F * 3.141593F) * 0.16F);
		this.posY -= (double)0.1F;
		this.posZ -= (double)(MathHelper.sin(this.rotationYaw / 180.0F * 3.141593F) * 0.16F);
		this.setPositionAndRotation(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
		this.serverPosX = (int)(this.posX * 32.0D);
		this.serverPosY = (int)(this.posY * 32.0D);
		this.serverPosZ = (int)(this.posZ * 32.0D);
		this.yOffset = 0.0F;
		float f = 0.4F;
		this.motionX = (double)(-MathHelper.sin(this.rotationYaw / 180.0F * 3.141593F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.141593F) * f);
		this.motionZ = (double)(MathHelper.cos(this.rotationYaw / 180.0F * 3.141593F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.141593F) * f);
		this.motionY = (double)(-MathHelper.sin(this.rotationPitch / 180.0F * 3.141593F) * f);
		this.setSnowballHeading(this.motionX, this.motionY, this.motionZ, 1.5F, 1.0F);
	}
}
