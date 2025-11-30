package net.mine_diver.aethermp.entity;

import net.minecraft.src.EntityFireMonster;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntityValkyrie;
import net.minecraft.src.ModLoaderMp;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherMp;

public class EntityFireMonsterMp extends EntityFireMonster {
	@com.kcx.eagler.Reflectable
	public static EntityFireMonsterMp init(World world) {return (EntityFireMonsterMp)new EntityFireMonster(world);}
	public boolean constructed = false;
	public int ticks = 0;
	public int yCoord;
	public String name;

	public EntityFireMonsterMp(World world, double x, double y, double z) {
		super(world);
		this.setPosition(x, y, z);
		this.isMultiplayerEntity = true;
	}

	public void entityInit() {
		this.dataWatcher.addObject(12, Integer.valueOf(1));
		this.dataWatcher.addObject(13, Integer.valueOf(1));
		this.dataWatcher.addObject(14, Integer.valueOf(1));
		this.dataWatcher.addObject(15, Byte.valueOf((byte)1));
		this.dataWatcher.addObject(16, Integer.valueOf(1));
	}

	public void setTexture() {
		byte i = this.dataWatcher.getWatchableObjectByte(15);
		if(i == 1) {
			this.texture = "/aether/mobs/firemonster.png";
		} else {
			this.texture = "/aether/mobs/firemonsterHurt.png";
		}

	}

	public int getBossHP() {
		int hp = this.dataWatcher.getWatchableObjectInt(16);
		if(hp != 1) {
			this.health = this.dataWatcher.getWatchableObjectInt(16);
		}

		return super.getBossHP();
	}

	public void updatePlayerActionState() {
	}

	public String getBossTitle() {
		if(this.name != null && !this.name.equals("")) {
			this.bossName = this.name;
		} else {
			this.bossName = "";
		}

		return super.getBossTitle();
	}

	public void onUpdate() {
		super.onUpdate();
		this.setTexture();
		if(this.ticks < 10) {
			++this.ticks;
		} else if(!this.constructed) {
			this.constructed = true;
			Packet230ModLoader packet = new Packet230ModLoader();
			packet.packetType = 70;
			packet.dataInt = new int[]{this.entityId};
			ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
		}

		this.posY = (double)this.orgY;
	}

	public boolean interact(EntityPlayer ep) {
		return false;
	}
}
