package net.mine_diver.aethermp.player;

import com.kcx.eagler.Reflectable;

import meefy.aetherexpansion.player.PlayerBaseAetherExpansion;
import net.minecraft.src.EntityOtherPlayerMP;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.ItemStack;

public class OtherPlayerMPBaseAether extends OtherPlayerMPBase {
	public ItemStack[] inv = new ItemStack[4];

	@Reflectable
	public OtherPlayerMPBaseAether create(EntityOtherPlayerMP entityotherplayermp) {return new OtherPlayerMPBaseAether(entityotherplayermp);}

	public OtherPlayerMPBaseAether(EntityOtherPlayerMP entityotherplayermp) {
		super(entityotherplayermp);
	}

	public boolean outfitWithItem(int slot, int ID, int meta) {
		if(slot > 4) {
			this.inv[slot - 5] = new ItemStack(ID, 1, meta);
			return true;
		} else {
			return false;
		}
	}
}
