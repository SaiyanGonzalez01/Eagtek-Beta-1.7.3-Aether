package net.mine_diver.aethermp.util;

import net.minecraft.client.Minecraft;
import net.minecraft.src.AetherPoison;
import net.minecraft.src.Entity;

public class AetherPoisonMp extends AetherPoison {
	public static void distractEntity(Entity ent) {
		double gauss = mc.theWorld.rand.nextGaussian();
		double newRotD = rotDFac * gauss;
		rotD = rotTaper * newRotD + (1.0D - rotTaper) * rotD;
		ent.rotationYaw = (float)((double)ent.rotationYaw + rotD);
		ent.rotationPitch = (float)((double)ent.rotationPitch + rotD);
	}

	public static void tickRender(Minecraft game) {
		if(world == game.theWorld && (game.thePlayer == null || !game.thePlayer.isDead && game.thePlayer.health > 0)) {
			if(world != null) {
				if(poisonTime < 0) {
					++poisonTime;
					displayCureEffect();
				} else if(poisonTime != 0) {
					long time = mc.theWorld.getWorldTime();
					int mod = poisonTime % 50;
					if(clock != time) {
						distractEntity(game.thePlayer);
						--poisonTime;
						clock = time;
					}

					displayPoisonEffect(mod);
				}
			}
		} else {
			world = game.theWorld;
			poisonTime = 0;
		}
	}
}
