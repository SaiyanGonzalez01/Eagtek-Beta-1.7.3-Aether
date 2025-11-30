package net.mine_diver.aethermp.player;

import com.kcx.eagler.Reflectable;

import net.minecraft.src.EntityOtherPlayerMP;
public class OtherPlayerMPBase {
	public EntityOtherPlayerMP player;
	@Reflectable
	public OtherPlayerMPBase create(EntityOtherPlayerMP entityotherplayermp) {return new OtherPlayerMPBase(entityotherplayermp);}

	public OtherPlayerMPBase(EntityOtherPlayerMP entityotherplayermp) {
		this.player = entityotherplayermp;
	}

	public boolean outfitWithItem(int slot, int ID, int meta) {
		return false;
	}
}
