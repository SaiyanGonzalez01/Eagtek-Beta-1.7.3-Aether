package net.mine_diver.aethermp.entity;

import net.minecraft.src.Entity;
import net.minecraft.src.EntityMiniCloud;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ISpawnable;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;

public class EntityMiniCloudMp extends EntityMiniCloud implements ISpawnable {
	@com.kcx.eagler.Reflectable
	public static EntityMiniCloudMp init(World world) {return new EntityMiniCloudMp(world);}
	public EntityMiniCloudMp(World world) {
		super(world);
		this.isMultiplayerEntity = true;
	}

	public void onLivingUpdate() {
		super.onLivingUpdate();
		this.updatePlayerActionState();
	}

	public void updatePlayerActionState() {
		if(this.dude != null) {
			this.getTargetPos();
			if(this.atShoulder()) {
				this.motionX *= 0.65D;
				this.motionY *= 0.65D;
				this.motionZ *= 0.65D;
				this.rotationYaw = this.dude.rotationYaw + (this.toLeft ? 1.0F : -1.0F);
				this.rotationPitch = this.dude.rotationPitch;
			} else {
				this.approachTarget();
			}

		}
	}

	public void getTargetPos() {
		if(this.dude != null) {
			super.getTargetPos();
		}
	}

	public void spawn(Packet230ModLoader packet) {
		this.entityId = packet.dataInt[0];
		Entity entity = EntityManager.getEntityByID(packet.dataInt[1]);
		EntityPlayer ep = null;
		if(entity != null) {
			if(entity instanceof EntityPlayer) {
				ep = (EntityPlayer)entity;
			}

			boolean flag = packet.dataInt[2] == 1;
			this.posX = (double)packet.dataFloat[0];
			this.posY = (double)packet.dataFloat[1];
			this.posZ = (double)packet.dataFloat[2];
			this.texture = "/aether/mobs/minicloud.png";
			this.setSize(0.5F, 0.45F);
			this.noClip = false;
			this.dude = ep;
			this.toLeft = flag;
			this.lifeSpan = 3600;
			this.getTargetPos();
			this.setPosition(this.targetX, this.targetY, this.targetZ);
			this.serverPosX = (int)(this.posX * 32.0D);
			this.serverPosY = (int)(this.posY * 32.0D);
			this.serverPosZ = (int)(this.posZ * 32.0D);
			this.rotationPitch = this.dude.rotationPitch;
			this.rotationYaw = this.dude.rotationYaw;
			this.entityCollisionReduction = 1.75F;
			this.spawnExplosionParticle();
		}
	}
}
