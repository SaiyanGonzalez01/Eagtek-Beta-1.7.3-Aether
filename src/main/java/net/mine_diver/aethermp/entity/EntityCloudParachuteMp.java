package net.mine_diver.aethermp.entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityCloudParachute;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.ISpawnable;
import net.minecraft.src.Material;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.WorldClient;
import net.minecraft.src.mod_AetherMp;

public class EntityCloudParachuteMp extends EntityCloudParachute implements ISpawnable {
	@com.kcx.eagler.Reflectable
	public static EntityCloudParachuteMp init(World world) {return new EntityCloudParachuteMp(world);}
	private boolean justServerSpawned;
	private EntityLiving entityUsing;
	private static Map<EntityLiving, EntityCloudParachute> cloudMap = new HashMap();

	public EntityCloudParachuteMp(World world) {
		super(world);
		this.setSize(1.0F, 1.0F);
	}

	public EntityCloudParachuteMp(World world, double d, double d1, double d2) {
		this(world);
		this.setPositionAndRotation(d, d1, d2, this.rotationYaw, this.rotationPitch);
	}

	public EntityCloudParachuteMp(World world, EntityLiving entityliving, boolean flag) {
		this(world);
		if(entityliving == null) {
			throw new IllegalArgumentException("entityliving cannot be null.");
		} else {
			this.entityUsing = entityliving;
			cloudMap.put(entityliving, this);
			this.prevPosX = this.posX;
			this.prevPosY = this.posY;
			this.prevPosZ = this.posZ;
			this.moveToEntityUsing();
			this.gold = flag;
		}
	}

	public static EntityCloudParachute getCloudBelongingToEntity(EntityLiving entityliving) {
		return (EntityCloudParachute)cloudMap.get(entityliving);
	}

	public void closeParachute() {
		if(this.entityUsing != null) {
			if(cloudMap.containsKey(this.entityUsing)) {
				cloudMap.remove(this.entityUsing);
			}

			for(int i = 0; i < 32; ++i) {
				doCloudSmoke(this.worldObj, this.entityUsing, true);
			}

			this.worldObj.playSoundAtEntity(this.entityUsing, "cloud", 1.0F, 1.0F / (this.rand.nextFloat() * 0.1F + 0.95F));
		}

		this.entityUsing = null;
		this.isDead = true;
		if(this.worldObj.multiplayerWorld) {
			((WorldClient)this.worldObj).setEntityDead(this);
		}

	}

	public static void doCloudSmoke(World world, EntityLiving entityliving, boolean onlySinglePlayer) {
		if((!onlySinglePlayer || !world.multiplayerWorld) && entityliving != null) {
			EntityCloudParachute.doCloudSmoke(world, entityliving);
		}

	}

	public boolean isInRangeToRenderDist(double d) {
		return this.entityUsing != null ? this.entityUsing.isInRangeToRenderDist(d) : super.isInRangeToRenderDist(d);
	}

	public void onUpdate() {
		if(!this.isDead) {
			if(this.justServerSpawned) {
				this.entityUsing = this.findUser();
				if(this.entityUsing == null) {
					return;
				}

				cloudMap.put(this.entityUsing, this);
				this.justServerSpawned = false;
			}

			if(this.entityUsing == null || this.entityUsing.isDead) {
				this.entityUsing = this.findUser();
				if(this.entityUsing == null) {
					this.closeParachute();
					return;
				}

				cloudMap.put(this.entityUsing, this);
			}

			if(this.entityUsing.motionY < -0.25D) {
				this.entityUsing.motionY = -0.25D;
			}

			mod_AetherMp.PackageAccess.Entity.setFallDistance(this.entityUsing, 0.0F);
			doCloudSmoke(this.worldObj, this.entityUsing, true);
			this.moveToEntityUsing();
		}
	}

	private EntityLiving findUser() {
		EntityLiving entityliving = null;
		List list = this.worldObj.getEntitiesWithinAABB(EntityLiving.class, this.boundingBox.copy().offset(0.0D, 1.0D, 0.0D));
		double d = -1.0D;

		for(int i = 0; i < list.size(); ++i) {
			EntityLiving entityliving1 = (EntityLiving)list.get(i);
			if(entityliving1.isEntityAlive()) {
				double d1 = this.posX - entityliving1.posX;
				double d2 = this.boundingBox.maxY - entityliving1.boundingBox.minY;
				double d3 = this.posZ - entityliving1.posZ;
				double d4 = d1 * d1 + d2 * d2 + d3 * d3;
				if(d == -1.0D || d4 < d) {
					d = d4;
					entityliving = entityliving1;
				}
			}
		}

		return entityliving;
	}

	private void moveToEntityUsing() {
		this.setPositionAndRotation(this.entityUsing.posX, this.entityUsing.boundingBox.minY - (double)(this.height / 2.0F), this.entityUsing.posZ, this.entityUsing.rotationYaw, this.entityUsing.rotationPitch);
		this.motionX = this.entityUsing.motionX;
		this.motionY = this.entityUsing.motionY;
		this.motionZ = this.entityUsing.motionZ;
		this.rotationYaw = this.entityUsing.rotationYaw;
		if(this.isCollided()) {
			this.closeParachute();
		}

	}

	private boolean isCollided() {
		return this.worldObj.getCollidingBoundingBoxes(this, this.boundingBox).size() > 0 || this.worldObj.isAABBInMaterial(this.boundingBox, Material.water);
	}

	public void spawn(Packet230ModLoader packet) {
		Entity entity = EntityManager.getEntityByID(packet.dataInt[0]);
		this.entityUsing = entity instanceof EntityLiving ? (EntityLiving)entity : null;
		if(this.entityUsing == null) {
			this.justServerSpawned = true;
		}

		this.gold = packet.dataInt[1] != 0;
		this.posX = (double)packet.dataFloat[0];
		this.posY = (double)packet.dataFloat[1];
		this.posZ = (double)packet.dataFloat[2];
	}
}
