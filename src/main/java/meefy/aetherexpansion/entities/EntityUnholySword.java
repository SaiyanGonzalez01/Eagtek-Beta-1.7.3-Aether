package meefy.aetherexpansion.entities;

import java.util.List;
import net.minecraft.src.AetherPoison;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityDartPoison;
import net.minecraft.src.EntityLightningBolt;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.EntitySlime;
import net.minecraft.src.ISpawnable;
import net.minecraft.src.MathHelper;
import net.minecraft.src.ModLoader;
import net.minecraft.src.MovingObjectPosition;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;

public class EntityUnholySword extends EntityDartPoison implements ISpawnable {
	@com.kcx.eagler.Reflectable
	public static EntityUnholySword init(World world) {return new EntityUnholySword(world);}
	public EntityUnholySword(World world) {
		super(world);
	}

	public EntityUnholySword(World world, EntityLiving ent) {
		super(world, ent);
	}

	public boolean onHitTarget(Entity entity) {
		if(entity instanceof EntityLiving && AetherPoison.canPoison(entity)) {
			double var10004 = (double)((int)entity.posX);
			double var10005 = (double)((int)entity.posY);
			ModLoader.getMinecraftInstance().theWorld.entityJoinedWorld(new EntityLightningBolt(ModLoader.getMinecraftInstance().theWorld, var10004, var10005, (double)((int)entity.posZ)));
			EntityLiving ent = (EntityLiving)entity;
			if(ent instanceof EntityPlayerSP) {
				AetherPoison.afflictPoison();
				return super.onHitTarget(entity);
			} else {
				List list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, ent.boundingBox.expand(2.0D, 2.0D, 2.0D));

				for(int i = 0; i < list.size(); ++i) {
					Entity lr2 = (Entity)list.get(i);
					if(lr2 instanceof EntityDartPoison) {
						EntityDartPoison arr = (EntityDartPoison)lr2;
						if(arr.victim == ent) {
							arr.poisonTime = 200;
							arr.isDead = false;
							ent.attackEntityFrom(this.shooter, this.dmg);
							this.setEntityDead();
							return false;
						}
					}
				}

				this.victim = ent;
				ent.attackEntityFrom(this.shooter, this.dmg);
				this.poisonTime = 200;
				this.kill();
				return false;
			}
		} else {
			return super.onHitTarget(entity);
		}
	}

	public boolean onHitBlock(MovingObjectPosition mop) {
		if(!this.worldObj.multiplayerWorld) {
			double var10004 = (double)mop.blockX;
			double var10005 = (double)mop.blockY;
			ModLoader.getMinecraftInstance().theWorld.entityJoinedWorld(new EntityLightningBolt(ModLoader.getMinecraftInstance().theWorld, var10004, var10005, (double)mop.blockZ));
		}

		this.kill();
		return this.onHitBlock();
	}

	public void entityInit() {
		super.entityInit();
		this.item = null;
		this.dmg = 3;
	}

	public void spawn(Packet230ModLoader packet) {
		this.entityId = packet.dataInt[0];
		Entity entity = mod_AetherExpansion.getEntityByID(packet.dataInt[1]);
		if(entity instanceof EntityLiving) {
			this.shooter = (EntityLiving)entity;
		}

		this.shotByPlayer = this.shooter instanceof EntityPlayer;
		if(this.shooter != null) {
			this.setLocationAndAngles(this.shooter.posX, this.shooter.posY + (double)this.shooter.getEyeHeight(), this.shooter.posZ, this.shooter.rotationYaw, this.shooter.rotationPitch);
		} else {
			this.setLocationAndAngles((double)packet.dataFloat[0], this.posY = (double)packet.dataFloat[1], (double)packet.dataFloat[2], packet.dataFloat[3], packet.dataFloat[4]);
		}

		this.posX -= (double)(MathHelper.cos(this.rotationYaw / 180.0F * 3.141593F) * 0.16F);
		this.posY -= (double)0.1F;
		this.posZ -= (double)(MathHelper.sin(this.rotationYaw / 180.0F * 3.141593F) * 0.16F);
		this.setPositionAndRotation(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
		this.serverPosX = (int)(this.posX * 32.0D);
		this.serverPosY = (int)(this.posY * 32.0D);
		this.serverPosZ = (int)(this.posZ * 32.0D);
		this.motionX = (double)(-MathHelper.sin(this.rotationYaw / 180.0F * 3.141593F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.141593F));
		this.motionZ = (double)(MathHelper.cos(this.rotationYaw / 180.0F * 3.141593F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.141593F));
		this.motionY = (double)(-MathHelper.sin(this.rotationPitch / 180.0F * 3.141593F));
		this.setArrowHeading(this.motionX, this.motionY, this.motionZ, this.speed, this.precision);
	}
}
