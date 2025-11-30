package net.minecraft.src;

public class MovingObjectPosition {
	public EnumMovingObjectType typeOfHit;
	public int blockX;
	public int blockY;
	public int blockZ;
	public int sideHit;
	public Vec3D hitVec;
	public Entity entityHit;
	public int subHit = -1;

	public MovingObjectPosition(int i, int j, int k, int l, Vec3D vec3d) {
		this.typeOfHit = EnumMovingObjectType.TILE;
		this.blockX = i;
		this.blockY = j;
		this.blockZ = k;
		this.sideHit = l;
		this.hitVec = Vec3D.createVector(vec3d.xCoord, vec3d.yCoord, vec3d.zCoord);
	}

	public MovingObjectPosition(Entity entity) {
		this.typeOfHit = EnumMovingObjectType.ENTITY;
		this.entityHit = entity;
		this.hitVec = Vec3D.createVector(entity.posX, entity.posY, entity.posZ);
	}
}
