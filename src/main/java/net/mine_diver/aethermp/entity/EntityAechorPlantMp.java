package net.mine_diver.aethermp.entity;

import net.minecraft.src.EntityAechorPlant;
import net.minecraft.src.World;

public class EntityAechorPlantMp extends EntityAechorPlant {
	@com.kcx.eagler.Reflectable
	public static EntityAechorPlantMp init(World world) {return new EntityAechorPlantMp(world);}
	public EntityAechorPlantMp(World world1) {
		super(world1);
	}

	public void shootTarget() {
		if(!this.worldObj.multiplayerWorld) {
			super.shootTarget();
		}

	}
}
