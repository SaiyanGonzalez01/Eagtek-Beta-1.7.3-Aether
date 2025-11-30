package meefy.aetherexpansion.entities;

import net.mine_diver.aethermp.entity.EntityMoaMp;
import net.minecraft.src.EntitySlime;
import net.minecraft.src.MoaColour;
import net.minecraft.src.World;

public class EntityMoaStaffMp extends EntityMoaMp {
	@com.kcx.eagler.Reflectable
	public static EntityMoaStaffMp init(World world) {return new EntityMoaStaffMp(world);}
	boolean constructed;

	public EntityMoaStaffMp(World world, boolean babyBool, boolean grownBool, boolean saddledBool, MoaColour moaColour) {
		super(world, babyBool, grownBool, saddledBool, moaColour);
		this.constructed = false;
	}

	public EntityMoaStaffMp(World world) {
		this(world, false, true, true, MoaColour.pickRandomMoa());
	}

	public EntityMoaStaffMp(World world, double x, double y, double z) {
		this(world, false, true, true, MoaColour.pickRandomMoa());
		this.setPosition(x, y, z);
	}

	public void onLivingUpdate() {
		super.onLivingUpdate();
		if(!this.constructed) {
			this.texture = MoaColour.getColour(this.getColor()).getTexture(true);
			this.constructed = true;
		}

	}

	protected void dropFewItems() {
	}

	public void onUpdate() {
		if(--this.timeUntilNextEgg <= 0) {
			this.timeUntilNextEgg = Integer.MAX_VALUE;
		}

		if(!this.worldObj.multiplayerWorld && !this.getSaddled()) {
			this.setSaddled(true);
			this.texture = this.colour.getTexture(true);
		}

		super.onUpdate();
	}
}
