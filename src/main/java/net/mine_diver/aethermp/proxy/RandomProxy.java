package net.mine_diver.aethermp.proxy;


import net.minecraft.src.ModLoader;
import net.minecraft.src.Random;

public class RandomProxy extends Random {
	private static final long serialVersionUID = 8363739975700685186L;

	public RandomProxy(long seed) {
		super(seed);
	}

	public int nextInt(int bound) {
		return ModLoader.getMinecraftInstance().theWorld.multiplayerWorld ? 1 : super.nextInt(bound);
	}
}
