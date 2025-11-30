package meefy.aetherexpansion.blocks;


import meefy.aetherexpansion.items.ItemJebHammer;
import meefy.aetherexpansion.player.PlayerBaseAetherExpansion;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.BlockFloating;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.PlayerAPI;
import net.minecraft.src.Random;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;

public class GravititeOverride extends BlockFloating {
	private static Random random = new Random();

	public GravititeOverride(int ID, int tex, boolean bool) {
		super(ID, tex, bool);
	}

	public void harvestBlock(World world, EntityPlayer entityplayer, int i, int j, int k, int l) {
		super.harvestBlock(world, entityplayer, i, j, k, l);
		PlayerBaseAetherExpansion playerBase = (PlayerBaseAetherExpansion)PlayerAPI.getPlayerBase((EntityPlayerSP)entityplayer, PlayerBaseAetherExpansion.class);
		int amount = random.nextInt(4);
		if(l == 0 && mod_AetherExpansion.equippedJebHammer(entityplayer) && playerBase.isLucky() && !ItemJebHammer.areaMode && !world.multiplayerWorld && amount == 1) {
			this.dropBlockAsItem(world, i, j, k, l);
			PlayerBaseAetherExpansion.luckyUsed = true;
		}

	}
}
