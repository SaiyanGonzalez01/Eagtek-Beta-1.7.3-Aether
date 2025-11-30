package net.mine_diver.aethermp.entity;

import net.minecraft.src.Entity;
import net.minecraft.src.EntityAerbunny;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.ModLoader;
import net.minecraft.src.ModLoaderMp;
import net.minecraft.src.Packet230ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherMp;

public class EntityAerbunnyMp extends EntityAerbunny {
	@com.kcx.eagler.Reflectable
	public static EntityAerbunnyMp init(World world) {return new EntityAerbunnyMp(world);}
	public EntityAerbunnyMp(World world) {
		super(world);
	}

	public void onLivingUpdate() {
		super.onLivingUpdate();
		if(this.ridingEntity != null && this.ridingEntity instanceof EntityPlayer) {
			this.updatePlayerActionState();
		}

		EntityPlayer player = this.worldObj.getPlayerEntityByName(this.getPlayer());
		EntityPlayerSP client = ModLoader.getMinecraftInstance().thePlayer;
		if(player != null && client != null && !player.username.equals(client.username) && this.ridingEntity == null && !this.getPlayer().equals("") || this.ridingEntity != null && this.ridingEntity instanceof EntityPlayer && ((EntityPlayer)this.ridingEntity).username != client.username && this.getPlayer().equals("")) {
			if(player != null) {
				this.mountEntity(player);
			} else if(this.ridingEntity != null) {
				this.mountEntity(this.ridingEntity);
			}
		}

		if(this.ridingEntity == null) {
			this.puffiness = this.getPuffiness();
		}

		this.getYOffset();
	}

	public double getYOffset() {
		if(this.ridingEntity instanceof EntityPlayer) {
			EntityPlayer player = (EntityPlayer)this.ridingEntity;
			EntityPlayerSP entityplayer = ModLoader.getMinecraftInstance().thePlayer;
			return player.username.equals(entityplayer.username) ? super.getYOffset() : (double)(this.yOffset + 0.5F);
		} else {
			return (double)this.yOffset;
		}
	}

	public void updatePlayerActionState() {
		super.updatePlayerActionState();
		Packet230ModLoader packetMove = new Packet230ModLoader();
		packetMove.packetType = 69;
		packetMove.dataFloat = new float[]{(float)this.motionX, (float)this.motionY, (float)this.motionZ, (float)this.posX, (float)this.posY, (float)this.posZ, this.rotationYaw, this.rotationPitch, this.puffiness};
		ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packetMove);
	}

	public void entityInit() {
		super.entityInit();
		this.dataWatcher.addObject(16, String.valueOf(0));
		this.dataWatcher.addObject(17, Byte.valueOf((byte)0));
		this.dataWatcher.addObject(18, String.valueOf(""));
	}

	public void runLikeHell() {
	}

	protected Entity findPlayerToRunFrom() {
		return null;
	}

	public void cloudPoop() {
		double a = (double)(this.rand.nextFloat() - 0.5F);
		double d = this.posX + a * (double)0.4F;
		double e = this.boundingBox.minY;
		double f = this.posZ + a * (double)0.4F;
		Packet230ModLoader packet = new Packet230ModLoader();
		packet.packetType = 71;
		packet.dataFloat = new float[]{(float)d, (float)e, (float)f, 0.0F, -0.075F, 0.0F, (float)this.posX, (float)this.posY, (float)this.posZ};
		packet.dataString = new String[]{"explode"};
		ModLoaderMp.SendPacket(ModLoaderMp.GetModInstance(mod_AetherMp.class), packet);
	}

	public void jump() {
	}

	public boolean interact(EntityPlayer entityplayer) {
		if(this.ridingEntity != null && !this.getPlayer().equals(entityplayer.username)) {
			return true;
		} else {
			if(!this.getPlayer().equals("")) {
				this.setPlayer("");
			}

			return super.interact(entityplayer);
		}
	}

	public float getPuffiness() {
		String s = this.dataWatcher.getWatchableObjectString(16);
		if(s == null || s.equals("")) {
			s = "0";
		}

		return Float.valueOf(s).floatValue();
	}

	public void setPuffiness(float value) {
		this.dataWatcher.updateObject(16, String.valueOf(value));
	}

	public boolean getRenderOnGround() {
		return (this.dataWatcher.getWatchableObjectByte(17) & 1) != 0;
	}

	public void setRenderOnGround(boolean flag) {
		if(flag) {
			this.dataWatcher.updateObject(17, Byte.valueOf((byte)1));
		} else {
			this.dataWatcher.updateObject(17, Byte.valueOf((byte)0));
		}

	}

	public String getPlayer() {
		return this.dataWatcher.getWatchableObjectString(18);
	}

	public void setPlayer(String value) {
		this.dataWatcher.updateObject(16, String.valueOf(value));
	}
}
