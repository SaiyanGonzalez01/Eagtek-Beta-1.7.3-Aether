package net.mine_diver.aethermp.entity;

import net.minecraft.src.Entity;
import net.minecraft.src.EntityFlamingArrow;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ISpawnable;
import net.minecraft.src.MathHelper;
import net.minecraft.src.ModLoader;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;

public class EntityFlamingArrowMp extends EntityFlamingArrow implements ISpawnable {
	@com.kcx.eagler.Reflectable
	public static EntityFlamingArrowMp init(World world) {return new EntityFlamingArrowMp(world);}
	public EntityFlamingArrowMp(World world) {
		super(world);
	}

	public void spawn(Packet230ModLoader packet) {
		this.entityId = packet.dataInt[0];
		Entity entity = EntityManager.getEntityByID(packet.dataInt[1]);
		EntityLiving entityliving = null;
		if(entity instanceof EntityLiving) {
			entityliving = (EntityLiving)entity;
		}

		this.xTile = -1;
		this.yTile = -1;
		this.zTile = -1;
		this.inTile = 0;
		this.field_28019_h = 0;
		this.inGround = false;
		this.ticksInAir = 0;
		this.doesArrowBelongToPlayer = false;
		this.arrowShake = 0;

		this.owner = entityliving;
		this.doesArrowBelongToPlayer = entityliving instanceof EntityPlayer;
		this.setSize(0.5F, 0.5F);
		this.setLocationAndAngles(entityliving.posX, entityliving.posY + (double)entityliving.getEyeHeight(), entityliving.posZ, entityliving.rotationYaw, entityliving.rotationPitch);
		this.posX -= (double)(MathHelper.cos(this.rotationYaw / 180.0F * 3.141593F) * 0.16F);
		this.posY -= (double)0.1F;
		this.posZ -= (double)(MathHelper.sin(this.rotationYaw / 180.0F * 3.141593F) * 0.16F);
		this.setPositionAndRotation(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
		this.serverPosX = (int)(this.posX * 32.0D);
		this.serverPosY = (int)(this.posY * 32.0D);
		this.serverPosZ = (int)(this.posZ * 32.0D);
		this.yOffset = 0.0F;
		this.motionX = (double)(-MathHelper.sin(this.rotationYaw / 180.0F * 3.141593F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.141593F));
		this.motionZ = (double)(MathHelper.cos(this.rotationYaw / 180.0F * 3.141593F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.141593F));
		this.motionY = (double)(-MathHelper.sin(this.rotationPitch / 180.0F * 3.141593F));
		this.setArrowHeading(this.motionX, this.motionY, this.motionZ, 1.5F, 1.0F);
	}
}
