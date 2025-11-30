package net.mine_diver.aethermp.entity;

import net.minecraft.src.EntityMimic;
import net.minecraft.src.MathHelper;
import net.minecraft.src.World;

public class EntityMimicMp extends EntityMimic {
	@com.kcx.eagler.Reflectable
	public static EntityMimicMp init(World world) {return new EntityMimicMp(world);}
	private float legsDirection = 1.0F;

	public EntityMimicMp(World world) {
		super(world);
	}

	public void onUpdate() {
		super.onUpdate();
		if(this.worldObj.multiplayerWorld && ((double)MathHelper.abs((float)(this.posX - this.prevPosX)) > 0.001D || (double)MathHelper.abs((float)(this.posZ - this.prevPosZ)) > 0.001D)) {
			this.legs += this.legsDirection * 0.2F;
			if(this.legs > 1.0F) {
				this.legsDirection = -1.0F;
			}

			if(this.legs < -1.0F) {
				this.legsDirection = 1.0F;
			}
		}

	}
}
