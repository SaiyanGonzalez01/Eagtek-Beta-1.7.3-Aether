package net.mine_diver.aethermp.entity;

import net.minecraft.src.Entity;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntityPoisonNeedle;
import net.minecraft.src.ISpawnable;
import net.minecraft.src.MathHelper;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;

public class EntityPoisonNeedleMp extends EntityPoisonNeedle implements ISpawnable {
	@com.kcx.eagler.Reflectable
	public static EntityPoisonNeedleMp init(World world) {return new EntityPoisonNeedleMp(world);}
	public EntityPoisonNeedleMp(World world) {
		super(world);
	}

	public boolean onHitTarget(Entity entity) {
		return true;
	}

	public void spawn(Packet230ModLoader packet) {
		this.entityId = packet.dataInt[0];
		Entity entity = EntityManager.getEntityByID(packet.dataInt[1]);
		if(entity instanceof EntityLiving) {
			this.shooter = (EntityLiving)entity;
		}

		this.shotByPlayer = this.shooter instanceof EntityPlayer;
		if(this.shooter != null) {
			this.setLocationAndAngles(this.shooter.posX, this.shooter.posY + (double)this.shooter.getEyeHeight(), this.shooter.posZ, this.shooter.rotationYaw, this.shooter.rotationPitch);
		} else {
			this.setLocationAndAngles((double)packet.dataFloat[0], this.posY = (double)packet.dataFloat[1], (double)packet.dataFloat[2], packet.dataFloat[3], packet.dataFloat[4]);
		}

		this.posX -= (double)(MathHelper.cos(this.rotationYaw / 180.0F * 3.141593F) * 0.16F);
		this.posY -= (double)0.1F;
		this.posZ -= (double)(MathHelper.sin(this.rotationYaw / 180.0F * 3.141593F) * 0.16F);
		this.setPositionAndRotation(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
		this.serverPosX = (int)(this.posX * 32.0D);
		this.serverPosY = (int)(this.posY * 32.0D);
		this.serverPosZ = (int)(this.posZ * 32.0D);
		this.motionX = (double)(-MathHelper.sin(this.rotationYaw / 180.0F * 3.141593F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.141593F));
		this.motionZ = (double)(MathHelper.cos(this.rotationYaw / 180.0F * 3.141593F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.141593F));
		this.motionY = (double)(-MathHelper.sin(this.rotationPitch / 180.0F * 3.141593F));
		this.setArrowHeading(this.motionX, this.motionY, this.motionZ, this.speed, this.precision);
	}
}
