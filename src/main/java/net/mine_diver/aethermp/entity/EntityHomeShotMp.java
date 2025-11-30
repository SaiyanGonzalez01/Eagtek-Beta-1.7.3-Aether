package net.mine_diver.aethermp.entity;

import net.minecraft.src.Entity;
import net.minecraft.src.EntityHomeShot;
import net.minecraft.src.ISpawnable;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;

public class EntityHomeShotMp extends EntityHomeShot implements ISpawnable {
	@com.kcx.eagler.Reflectable
	public static EntityHomeShotMp init(World world) {return new EntityHomeShotMp(world);}
	public EntityHomeShotMp(World world) {
		super(world);
	}

	public void spawn(Packet230ModLoader packet) {
		this.entityId = packet.dataInt[0];
		this.setPositionAndRotation((double)packet.dataFloat[0], (double)packet.dataFloat[1], (double)packet.dataFloat[2], this.rotationYaw, this.rotationPitch);
		this.serverPosX = (int)(this.posX * 32.0D);
		this.serverPosY = (int)(this.posY * 32.0D);
		this.serverPosZ = (int)(this.posZ * 32.0D);
		this.motionX = (double)packet.dataFloat[3];
		this.motionY = (double)packet.dataFloat[4];
		this.motionZ = (double)packet.dataFloat[5];
	}

	public void moveIt(Entity e1, double sped) {
	}

	public void faceIt() {
	}

	public void onUpdate() {
		super.onUpdate();
		this.life = 2;
	}
}
