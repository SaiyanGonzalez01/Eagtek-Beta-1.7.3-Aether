package net.mine_diver.aetherapi.api.event.dimension.world.generation.dungeon;


import java.util.function.Function;
import net.mine_diver.aetherapi.api.event.AetherEvent;
import net.mine_diver.aetherapi.api.event.Event;
import net.mine_diver.aetherapi.api.util.LootType;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Random;

public interface DungeonLoot {
	Event<DungeonLoot> EVENT = new AetherEvent(DungeonLoot.class, (java.util.function.Function<DungeonLoot[], DungeonLoot>) (listeners) -> {
		return (loot, type, random) -> {
			ItemStack ret = loot;
			DungeonLoot[] var5 = listeners;
			int var6 = listeners.length;

			for(int var7 = 0; var7 < var6; ++var7) {
				DungeonLoot listener = var5[var7];
				ret = listener.getLoot(ret, type, random);
			}

			return ret;
		};
	});

	ItemStack getLoot(ItemStack var1, LootType var2, Random var3);
}
