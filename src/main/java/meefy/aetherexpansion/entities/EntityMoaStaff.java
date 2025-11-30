package meefy.aetherexpansion.entities;

import net.minecraft.src.EntityMoa;
import net.minecraft.src.EntitySlime;
import net.minecraft.src.MoaColour;
import net.minecraft.src.World;

public class EntityMoaStaff extends EntityMoa {
	@com.kcx.eagler.Reflectable
	public static EntityMoaStaff init(World world) {return new EntityMoaStaff(world);}
	public EntityMoaStaff(World world, boolean babyBool, boolean grownBool, boolean saddledBool, MoaColour moaColour) {
		super(world, babyBool, grownBool, saddledBool, moaColour);
	}

	public EntityMoaStaff(World world) {
		super(world);
	}

	public EntityMoaStaff(World world, double x, double y, double z) {
		super(world);
		this.setPosition(x, y, z);
	}

	protected void dropFewItems() {
	}

	public void onUpdate() {
		if(!this.worldObj.multiplayerWorld) {
			if(--this.timeUntilNextEgg <= 0) {
				this.timeUntilNextEgg = Integer.MAX_VALUE;
			}

			if(!this.saddled) {
				this.saddled = true;
				this.texture = this.colour.getTexture(this.saddled);
			}

			super.onUpdate();
		}
	}
}
