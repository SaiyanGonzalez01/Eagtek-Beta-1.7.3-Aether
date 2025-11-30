package meefy.aetherexpansion.achievements;

import net.minecraft.client.Minecraft;
import net.minecraft.src.Achievement;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ModLoader;
import net.minecraft.src.mod_AetherExpansion;

public class AetherExpansionAchievements {
	public static Achievement pimpMoa;
	public static Achievement evolution;
	public static Achievement secondChance;
	public static Achievement knowledge;

	public AetherExpansionAchievements() {
		evolution = (new Achievement(900, "evolution", 0, 0, mod_AetherExpansion.itemOrangeMoaEgg, (Achievement)null)).registerAchievement();
		pimpMoa = (new Achievement(901, "pimpMoa", 2, 0, mod_AetherExpansion.itemGoldenElixir, evolution)).registerAchievement();
		secondChance = (new Achievement(902, "secondChance", 0, 2, mod_AetherExpansion.itemResurrectionPendant, (Achievement)null)).registerAchievement();
		knowledge = (new Achievement(903, "knowledge", 0, -2, mod_AetherExpansion.blockBookshelfOfLore, (Achievement)null)).registerAchievement();
		ModLoader.AddAchievementDesc(evolution, "Evolution", "Incubate an orange moa");
		ModLoader.AddAchievementDesc(pimpMoa, "Pimp my moa", "Upgrade an orange moa");
		ModLoader.AddAchievementDesc(secondChance, "A second chance!", "Use a resurrection pendant");
		ModLoader.AddAchievementDesc(knowledge, "Knowledge is power", "Craft a Bookshelf of Lore");
		AetherExpansionACPage page = new AetherExpansionACPage();
		page.addAchievements(new Achievement[]{evolution, pimpMoa, secondChance, knowledge});
	}

	public static void giveAchievement(Achievement a, EntityPlayer p) {
		Minecraft mc = ModLoader.getMinecraftInstance();
		if(!mc.statFileWriter.hasAchievementUnlocked(a)) {
			mc.sndManager.playSoundFX("aether.sound.other.achievement.achievementGen", 1.0F, 1.0F);
			p.triggerAchievement(a);
		}
	}
}
