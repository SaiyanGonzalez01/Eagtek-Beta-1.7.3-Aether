package net.mine_diver.aetherapi.api.event.dimension.world.generation;


import java.util.function.Function;
import net.mine_diver.aetherapi.api.event.AetherEvent;
import net.mine_diver.aetherapi.api.event.Event;
import net.minecraft.src.World;
import net.minecraft.src.Random;

public interface AetherPopulator {
	Event<AetherPopulator> EVENT = new AetherEvent(AetherPopulator.class, (java.util.function.Function<AetherPopulator[], AetherPopulator>) (listeners) -> {
		return (world, random, i, j) -> {
			AetherPopulator[] var5 = listeners;
			int var6 = listeners.length;

			for(int var7 = 0; var7 < var6; ++var7) {
				AetherPopulator listener = var5[var7];
				listener.GenerateAether(world, random, i, j);
			}

		};
	});

	void GenerateAether(World var1, Random var2, int var3, int var4);
}
