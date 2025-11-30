package net.minecraft.src;

import java.util.Map;

import net.mine_diver.aethermp.entity.EntityAechorPlantMp;
import net.mine_diver.aethermp.entity.EntityAerbunnyMp;
import net.mine_diver.aethermp.entity.EntityFireMinionMp;
import net.mine_diver.aethermp.entity.EntityFireMonsterMp;
import net.mine_diver.aethermp.entity.EntityFiroBallMp;
import net.mine_diver.aethermp.entity.EntityFlyingCowMp;
import net.mine_diver.aethermp.entity.EntityHomeShotMp;
import net.mine_diver.aethermp.entity.EntityMoaMp;
import net.mine_diver.aethermp.entity.EntityPhygMp;
import net.mine_diver.aethermp.entity.EntitySentryMp;
import net.mine_diver.aethermp.entity.EntitySliderMp;
import net.mine_diver.aethermp.entity.EntitySwetMp;
import net.mine_diver.aethermp.entity.EntityValkyrieMp;
import net.mine_diver.aethermp.entity.WhirlyMp;

public class AetherMobs {
	public AetherMobs() {
		registerEntity(EntityAerwhale.class, "Aerwhale", mod_AetherMp.idEntityAerwhale);
		registerEntity(EntityCockatrice.class, "Cockatrice", mod_AetherMp.idEntityCockatrice);
		registerEntity(EntitySwetMp.class, "Swets", mod_AetherMp.idEntitySwet);
		registerEntity(EntityZephyr.class, "Zephyr", mod_AetherMp.idEntityZephyr);
		registerEntity(EntitySheepuff.class, "Sheepuff", mod_AetherMp.idEntitySheepuff);
		registerEntity(EntityPhygMp.class, "FlyingPig", mod_AetherMp.idEntityPhyg);
		registerEntity(EntityAechorPlantMp.class, "AechorPlant", mod_AetherMp.idEntityAechorPlant);
		registerEntity(EntitySentryMp.class, "Sentry", mod_AetherMp.idEntitySentry);
		registerEntity(EntitySliderMp.class, "Slider", mod_AetherMp.idEntitySlider);
		registerEntity(EntityValkyrieMp.class, "Valkyrie", mod_AetherMp.idEntityValkyrie);
		registerEntity(EntityHomeShotMp.class, "HomeShot", mod_AetherMp.idEntityHomeShot);
		registerEntity(EntityFireMonsterMp.class, "Fire Monster", mod_AetherMp.idEntityFireMonster);
		registerEntity(EntityFireMinionMp.class, "Fire Minion", mod_AetherMp.idEntityFireMinion);
		registerEntity(EntityFiroBallMp.class, "Firo Ball", mod_AetherMp.idEntityFiroBall);
		registerEntity(EntityMoaMp.class, "MoaBase", mod_AetherMp.idEntityMoa);
		registerEntity(EntityFlyingCowMp.class, "FlyingCow", mod_AetherMp.idEntityFlyingCow);
		registerEntity(EntityAerbunnyMp.class, "Aerbunny", mod_AetherMp.idEntityAerBunny);
		registerEntity(WhirlyMp.class, "Whirlwind", mod_AetherMp.idEntityWhirlwind);
	}

	private void registerEntity(Class<? extends Entity> class1, String string, int id)
	{
		ModLoader.RegisterEntityID(class1, string, id);
		ModLoaderMp.RegisterNetClientHandlerEntity(class1, false, id);
	}

	public static void AddRenderer(Map map) {
		map.put(EntityZephyr.class, new RenderZephyr());
		map.put(EntityAerwhale.class, new RenderAerwhale());
		map.put(EntityCockatrice.class, new RenderCockatrice(new ModelCockatrice(), 1.0F));
		map.put(EntitySheepuff.class, new RenderSheepuff(new ModelSheepuff1(), new ModelSheepuff2(), new ModelSheepuff3(), 0.7F));
		map.put(EntityPhygMp.class, new RenderPhyg(new ModelFlyingPig1(), new ModelFlyingPig2(), 0.7F));
		map.put(EntitySwetMp.class, new RenderSwet(new ModelSlime(16), new ModelSlime(0), 0.3F));
		map.put(EntityAechorPlantMp.class, new RenderAechorPlant(new ModelAechorPlant(), 0.3F));
		map.put(EntityZephyrSnowball.class, new RenderZephyrSnowball());
		map.put(EntitySentryMp.class, new RenderSentry(new ModelSlime(0), 0.2F));
		map.put(EntitySliderMp.class, new RenderSlider(new ModelSlider(0.0F, 12.0F), 1.5F));
		map.put(EntityValkyrieMp.class, new RenderValkyrie(new ModelValkyrie(), 0.3F));
		map.put(EntityHomeShotMp.class, new RenderHomeShot(new ModelHomeShot(0.0F, 0.0F), 0.2F));
		map.put(EntityFireMonsterMp.class, new RenderBiped(new ModelFireMonster(0.0F, 0.0F), 0.4F));
		map.put(EntityFireMinionMp.class, new RenderBiped(new ModelFireMinion(0.0F, 0.0F), 0.4F));
		map.put(EntityFiroBallMp.class, new RenderFiroBall(new ModelHomeShot(0.5F, 0.0F), 0.25F));
		map.put(EntityMoaMp.class, new RenderMoa(new ModelMoa(), 1.0F));
		map.put(EntityFlyingCowMp.class, new RenderFlyingCow(new ModelFlyingCow1(), new ModelFlyingCow2(), 0.7F));
		map.put(EntityAerbunnyMp.class, new RenderAerbunny(new ModelAerbunny(), 0.3F));
		map.put(WhirlyMp.class, new RenderWhirly());
	}
}
