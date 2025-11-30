package net.mine_diver.aethermp.network;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.UnknownHostException;
import net.mine_diver.aethermp.player.OtherPlayerMPAPI;
import net.minecraft.client.Minecraft;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityOtherPlayerMP;
import net.minecraft.src.NetClientHandler;
import net.minecraft.src.NetworkManager;
import net.minecraft.src.Packet5PlayerInventory;

public class NetClientHandlerAether extends NetClientHandler {
	public NetClientHandlerAether(Minecraft minecraft, String s) throws UnknownHostException, IOException {
		super(minecraft, s);
	}

	public void handlePlayerInventory(Packet5PlayerInventory packet5playerinventory) {
		Entity entity = getEntityByID(packet5playerinventory.entityID);
		
		if(!(entity instanceof EntityOtherPlayerMP) || !OtherPlayerMPAPI.outfitWithItem((EntityOtherPlayerMP)entity, packet5playerinventory.slot, packet5playerinventory.itemID, packet5playerinventory.itemDamage)) {
			super.handlePlayerInventory(packet5playerinventory);
		}

	}
}
