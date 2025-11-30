package net.mine_diver.aethermp.entity;

import net.minecraft.src.EntityFireMinion;
import net.minecraft.src.World;

public class EntityFireMinionMp extends EntityFireMinion {
	@com.kcx.eagler.Reflectable
	public static EntityFireMinionMp init(World world) {return new EntityFireMinionMp(world);}
	public EntityFireMinionMp(World world) {
		super(world);
		this.isMultiplayerEntity = true;
	}

	public EntityFireMinionMp(World world, double x, double y, double z) {
		super(world);
		this.setPosition(x, y, z);
		this.isMultiplayerEntity = true;
	}
}
