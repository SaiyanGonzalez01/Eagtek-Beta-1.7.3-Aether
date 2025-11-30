package net.mine_diver.aethermp.entity;

import net.minecraft.src.EntityFiroBall;
import net.minecraft.src.ISpawnable;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;

public class EntityFiroBallMp extends EntityFiroBall implements ISpawnable {
	@com.kcx.eagler.Reflectable
	public static EntityFiroBallMp init(World world) {return new EntityFiroBallMp(world);}
	public EntityFiroBallMp(World world) {
		super(world);
		this.isMultiplayerEntity = true;
	}

	public void onUpdate() {
		super.onUpdate();
		this.updateAnims();
	}

	public void spawn(Packet230ModLoader packet) {
		this.entityId = packet.dataInt[0];
		boolean flag = packet.dataInt[1] == 1;
		boolean flag2 = packet.dataInt[2] == 1;
		this.setPositionAndRotation((double)packet.dataFloat[0], (double)packet.dataFloat[1], (double)packet.dataFloat[2], this.rotationYaw, this.rotationPitch);
		this.serverPosX = (int)(this.posX * 32.0D);
		this.serverPosY = (int)(this.posY * 32.0D);
		this.serverPosZ = (int)(this.posZ * 32.0D);
		this.smotionX = (double)packet.dataFloat[3];
		this.smotionY = (double)packet.dataFloat[4];
		this.smotionZ = (double)packet.dataFloat[5];
		if(flag) {
			this.frosty = true;
			this.texture = "/aether/mobs/iceyball.png";
		}

		this.fromCloud = flag2;
	}
}
