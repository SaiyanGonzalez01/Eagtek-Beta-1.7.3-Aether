package net.mine_diver.aethermp.player;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.teavm.interop.Export;

import net.minecraft.src.EntityOtherPlayerMP;

public class OtherPlayerMPAPI {
	public static List<Class<? extends OtherPlayerMPBase>> playerBaseClasses = new ArrayList();
	public static Map<EntityOtherPlayerMP, List<OtherPlayerMPBase>> playerBases = new HashMap();

	public static void RegisterPlayerBase(Class<? extends OtherPlayerMPBase> playerBaseClass) {
		playerBaseClasses.add(playerBaseClass);
	}

	public static OtherPlayerMPBase getPlayerBase(EntityOtherPlayerMP entityotherplayermp, Class<? extends OtherPlayerMPBase> playerBaseClass) {
		checkAndInit(entityotherplayermp);
		Iterator var2 = ((List)playerBases.get(entityotherplayermp)).iterator();

		OtherPlayerMPBase playerBase;
		do {
			if(!var2.hasNext()) {
				return null;
			}

			playerBase = (OtherPlayerMPBase)var2.next();
		} while(!playerBaseClass.isInstance(playerBase));

		return playerBase;
	}

	public static boolean outfitWithItem(EntityOtherPlayerMP entityotherplayermp, int slot, int ID, int meta) {
		checkAndInit(entityotherplayermp);
		boolean flag = false;
		Iterator var5 = ((List)playerBases.get(entityotherplayermp)).iterator();

		while(var5.hasNext()) {
			OtherPlayerMPBase playerBase = (OtherPlayerMPBase)var5.next();
			if(playerBase.outfitWithItem(slot, ID, meta)) {
				flag = true;
			}
		}

		return flag;
	}

	public static void checkAndInit(EntityOtherPlayerMP entityotherplayermp) {
		if(!playerBases.containsKey(entityotherplayermp)) {
			playerBases.put(entityotherplayermp, playerInit(entityotherplayermp));
		}

	}

	public static List<OtherPlayerMPBase> playerInit(EntityOtherPlayerMP entityotherplayermp) {
		ArrayList playerBases = new ArrayList();
		Iterator var2 = playerBaseClasses.iterator();

		while(var2.hasNext()) {
			Class playerBaseClass = (Class)var2.next();

			try {
				if (playerBaseClass == OtherPlayerMPBaseAether.class)
				{
					Object obj = new OtherPlayerMPBaseAether(entityotherplayermp);
					playerBases.add(obj);
				}
			} catch (Exception var5) {
				throw new RuntimeException(var5);
			}
		}

		return playerBases;
	}
}
