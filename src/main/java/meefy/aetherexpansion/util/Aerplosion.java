package meefy.aetherexpansion.util;

import java.util.ArrayList;
import net.minecraft.src.ChunkPosition;
import net.minecraft.src.Entity;
import net.minecraft.src.Explosion;
import net.minecraft.src.MathHelper;
import net.minecraft.src.World;

public class Aerplosion extends Explosion {
	public World aerworldObj;

	public Aerplosion(World world, Entity entity, double d, double d1, double d2, float f) {
		super(world, entity, d, d1, d2, f);
		this.aerworldObj = world;
	}

	public void doExplosionB(boolean aerplosion) {
		this.aerworldObj.playSoundEffect(this.explosionX, this.explosionY, this.explosionZ, "random.explode", 4.0F, (1.0F + (this.aerworldObj.rand.nextFloat() - this.aerworldObj.rand.nextFloat()) * 0.2F) * 0.7F);
		ArrayList var2 = new ArrayList();
		var2.addAll(this.destroyedBlockPositions);

		for(int var3 = var2.size() - 1; var3 >= 0; --var3) {
			ChunkPosition var4 = (ChunkPosition)var2.get(var3);
			int var5 = var4.x;
			int var6 = var4.y;
			int var7 = var4.z;
			this.aerworldObj.getBlockId(var5, var6, var7);
			if(aerplosion) {
				double var9 = (double)((float)var5 + this.aerworldObj.rand.nextFloat());
				double var11 = (double)((float)var6 + this.aerworldObj.rand.nextFloat());
				double var13 = (double)((float)var7 + this.aerworldObj.rand.nextFloat());
				double var15 = var9 - this.explosionX;
				double var17 = var11 - this.explosionY;
				double var19 = var13 - this.explosionZ;
				double var21 = (double)MathHelper.sqrt_double(var15 * var15 + var17 * var17 + var19 * var19);
				var15 /= var21;
				var17 /= var21;
				var19 /= var21;
				double var23 = 0.5D / (var21 / (double)this.explosionSize + 0.1D);
				var23 *= (double)(this.aerworldObj.rand.nextFloat() * this.aerworldObj.rand.nextFloat() + 0.3F);
				var15 *= var23;
				var17 *= var23;
				var19 *= var23;
				if(!this.aerworldObj.multiplayerWorld) {
					this.aerworldObj.spawnParticle("explode", (var9 + this.explosionX * 1.0D) / 2.0D, (var11 + this.explosionY * 1.0D) / 2.0D, (var13 + this.explosionZ * 1.0D) / 2.0D, var15, var17, var19);
					this.aerworldObj.spawnParticle("smoke", var9, var11, var13, var15, var17, var19);
				}
			}
		}

	}
}
