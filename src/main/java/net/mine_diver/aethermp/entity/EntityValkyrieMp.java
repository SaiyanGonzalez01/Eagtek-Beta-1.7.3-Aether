package net.mine_diver.aethermp.entity;

import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntityValkyrie;
import net.minecraft.src.ModLoaderMp;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherMp;

public class EntityValkyrieMp extends EntityValkyrie {
	@com.kcx.eagler.Reflectable
	public static EntityValkyrieMp init(World world) {return (EntityValkyrieMp)new EntityValkyrie(world);}
	private boolean constructed = false;
	private int ticks = 0;
	public String name;

	public EntityValkyrieMp(World world, double x, double y, double z) {
		super(world);
		this.setPosition(x, y, z);
	}

	protected void entityInit() {
		this.dataWatcher.addObject(19, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(16, Integer.valueOf(1));
		this.dataWatcher.addObject(17, "");
	}

	public int getBossHP() {
		this.health = this.dataWatcher.getWatchableObjectInt(16);
		return super.getBossHP();
	}

	public String getBossTitle() {
		String dataName = this.dataWatcher.getWatchableObjectString(17);
		if(dataName.equals("") && this.name != null) {
			this.bossName = this.name;
		} else {
			this.bossName = dataName;
		}

		return super.getBossTitle();
	}

	public boolean isBoss() {
		return (this.dataWatcher.getWatchableObjectByte(19) & 1) != 0;
	}

	public void setBoss(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(19, Byte.valueOf((byte)1));
		} else {
			this.dataWatcher.updateObject(19, Byte.valueOf((byte)0));
		}

	}

	public void updatePlayerActionState() {
	}

	public void onUpdate() {
		super.onUpdate();
		if(this.ticks < 5) {
			++this.ticks;
		} else if(!this.constructed) {
			this.constructed = true;
			Packet230ModLoader packet = new Packet230ModLoader();
			packet.packetType = 70;
			packet.dataInt = new int[]{this.entityId};
			ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
		}

		this.timeLeft = Integer.MAX_VALUE;
		if(this.isBoss()) {
			this.texture = "/aether/mobs/valkyrie2.png";
		} else {
			this.texture = "/aether/mobs/valkyrie.png";
		}

	}

	public void teleport(double x, double y, double z, int rad) {
	}

	public boolean interact(EntityPlayer entityplayer) {
		return true;
	}

	public boolean otherDimension() {
		return false;
	}
}
