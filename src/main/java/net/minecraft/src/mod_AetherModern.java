package net.minecraft.src;

import com.kcx.mods.aether.AetherTallGrassGeneratorHook;
import com.kcx.mods.aether.BlockAetherTallGrass;

import net.mine_diver.aetherapi.api.event.dimension.world.generation.AetherPopulator;
import net.minecraft.client.Minecraft;

public class mod_AetherModern extends BaseMod {
	private static Minecraft mc = ModLoader.getMinecraftInstance();
	public static BlockAetherTallGrass blockTallGrass;

	public String Version() {
		return "v0.0.1";
	}

	public String Name() {
		return "Aether Tall Grass";
	}

	public String Description() {
		return "was kinda lackin";
	}

	public String Icon() {
		return "/meefy/aetherexpansion/modmenu.png";
	}

	public mod_AetherModern() {
		ModLoader.SetInGameHook(this, true, false);
	}

	public void ModsLoaded() {
		super.ModsLoaded();
		blockTallGrass = (BlockAetherTallGrass)(new BlockAetherTallGrass(220, ModLoader.addOverride("/terrain.png", "/aether/blocks/TallGrass.png"))).setHardness(0.0F).setStepSound(Block.soundGrassFootstep).setBlockName("tallgrass");			
		ModLoader.RegisterBlock(blockTallGrass);
		
		AetherPopulator.EVENT.register(new AetherTallGrassGeneratorHook());
	}
}
