package net.mine_diver.aethermp.item;

import java.lang.reflect.Field;

import java.util.concurrent.atomic.AtomicLong;
import net.mine_diver.aethermp.proxy.RandomProxy;
import net.minecraft.src.AetherItems;
import net.minecraft.src.Block;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemHolystoneAxe;
import net.minecraft.src.ItemHolystonePickaxe;
import net.minecraft.src.ItemHolystoneSpade;
import net.minecraft.src.mod_Aether;
import net.minecraft.src.Random;

public class ItemManager {
	public static void fixItems() {
/*		try {
			Field e = Random.class.getDeclaredField("seed");
			e.setAccessible(true);
			Field randomField = ItemHolystoneAxe.class.getDeclaredField("random");
			randomField.setAccessible(true);
			randomField.set((Object)null, new RandomProxy(((AtomicLong)e.get(randomField.get((Object)null))).get()));
			randomField = ItemHolystonePickaxe.class.getDeclaredField("random");
			randomField.setAccessible(true);
			randomField.set((Object)null, new RandomProxy(((AtomicLong)e.get(randomField.get((Object)null))).get()));
			randomField = ItemHolystoneSpade.class.getDeclaredField("random");
			randomField.setAccessible(true);
			randomField.set((Object)null, new RandomProxy(((AtomicLong)e.get(randomField.get((Object)null))).get()));
		} catch (SecurityException | IllegalArgumentException | IllegalAccessException | NoSuchFieldException var2) {
			throw new RuntimeException(var2);
		}*/
		System.out.println("ItemManager::fixItems stub");
	}
}
