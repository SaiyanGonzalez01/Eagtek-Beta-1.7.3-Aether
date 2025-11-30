package net.mine_diver.aethermp.entity;

import net.minecraft.src.EntitySlider;
import net.minecraft.src.ModLoaderMp;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherMp;

public class EntitySliderMp extends EntitySlider {
	@com.kcx.eagler.Reflectable
	public static EntitySliderMp init(World world) {return (EntitySliderMp)new EntitySlider(world);}
	private boolean constructed;
	private int tick;
	public String name;

	public EntitySliderMp(World world, double x, double y, double z) {
		super(world);
		this.setPosition(x, y, z);
	}

	public void entityInit() {
		super.entityInit();
		this.dataWatcher.addObject(16, "/aether/mobs/sliderSleep.png");
		this.dataWatcher.addObject(17, Integer.valueOf(1));
		this.dataWatcher.addObject(18, "");
	}

	public void onUpdate() {
		super.onUpdate();
		this.chatTime = 1;
		this.texture = this.dataWatcher.getWatchableObjectString(16);
		if(this.tick < 5) {
			++this.tick;
		} else if(!this.constructed) {
			this.constructed = true;
			this.updateSlider();
		}

	}

	public int getBossHP() {
		this.health = this.dataWatcher.getWatchableObjectInt(17);
		return super.getBossHP();
	}

	public String getBossTitle() {
		if(this.name != null && !this.name.equals("")) {
			this.bossName = this.name;
		} else {
			this.bossName = this.dataWatcher.getWatchableObjectString(18);
		}

		return super.getBossTitle();
	}

	private void updateSlider() {
		Packet230ModLoader packet = new Packet230ModLoader();
		packet.packetType = 70;
		packet.dataInt = new int[]{this.entityId};
		ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
	}
}
