package net.minecraft.src;

import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

import meefy.aetherexpansion.achievements.AetherExpansionAchievements;
import meefy.aetherexpansion.blocks.BlockAdvancedIncubator;
import meefy.aetherexpansion.blocks.BlockLoreBookshelf;
import meefy.aetherexpansion.blocks.BlockVoidLeaves;
import meefy.aetherexpansion.blocks.BlockVoidWood;
import meefy.aetherexpansion.blocks.tileentities.TileEntityAdvancedIncubator;
import meefy.aetherexpansion.blocks.tileentities.TileEntityLoreBookshelf;
import meefy.aetherexpansion.entities.EntityAetherFireBall;
import meefy.aetherexpansion.entities.EntityExplosiveUnholyArrow;
import meefy.aetherexpansion.entities.EntityLightningUnholyArrow;
import meefy.aetherexpansion.entities.EntityMoaStaff;
import meefy.aetherexpansion.entities.EntityMoaStaffMp;
import meefy.aetherexpansion.entities.EntityOrangeMoa;
import meefy.aetherexpansion.entities.EntityUnholyArrow;
import meefy.aetherexpansion.entities.EntityUnholySword;
import meefy.aetherexpansion.gui.GuiAdvancedIncubator;
import meefy.aetherexpansion.gui.GuiLoreBookshelf;
import meefy.aetherexpansion.items.ItemAerFist;
import meefy.aetherexpansion.items.ItemAetherExpansion;
import meefy.aetherexpansion.items.ItemAetherExpansionAccessory;
import meefy.aetherexpansion.items.ItemBaseMoaStaff;
import meefy.aetherexpansion.items.ItemCandy;
import meefy.aetherexpansion.items.ItemCommonHalBag;
import meefy.aetherexpansion.items.ItemHealStaff;
import meefy.aetherexpansion.items.ItemJebHammer;
import meefy.aetherexpansion.items.ItemLegendaryHalBag;
import meefy.aetherexpansion.items.ItemMineFist;
import meefy.aetherexpansion.items.ItemMoaArmor;
import meefy.aetherexpansion.items.ItemOrangeMoaEgg;
import meefy.aetherexpansion.items.ItemPhoenixAxe;
import meefy.aetherexpansion.items.ItemPhoenixPaxel;
import meefy.aetherexpansion.items.ItemPhoenixPickaxe;
import meefy.aetherexpansion.items.ItemPhoenixShovel;
import meefy.aetherexpansion.items.ItemPhoenixSword;
import meefy.aetherexpansion.items.ItemRareHalBag;
import meefy.aetherexpansion.items.ItemUnholyBow;
import meefy.aetherexpansion.items.ItemUnholySword;
import meefy.aetherexpansion.items.ItemVileBlade;
import meefy.aetherexpansion.items.ItemWeakHealStaff;
import meefy.aetherexpansion.player.PlayerBaseAetherExpansion;
import meefy.aetherexpansion.populators.VoidTreeGenerator;
import meefy.aetherexpansion.render.RenderExplosiveUnholyArrow;
import meefy.aetherexpansion.render.RenderLightningUnholyArrow;
import meefy.aetherexpansion.render.RenderOrangeMoa;
import meefy.aetherexpansion.render.RenderUnholyArrow;
import meefy.aetherexpansion.render.RenderUnholySword;
import meefy.aetherexpansion.util.AetherCraftingHandler;
import meefy.aetherexpansion.util.AetherDungeonLoot;
import net.PeytonPlayz585.opengl.GL11;
import net.mine_diver.aetherapi.api.event.dimension.world.generation.AetherPopulator;
import net.mine_diver.aetherapi.api.util.LootType;
import net.minecraft.client.Minecraft;
import net.minecraft.src.forge.Configuration;
import net.minecraft.src.forge.MinecraftForge;
import net.minecraft.src.forge.MinecraftForgeClient;

public class mod_AetherExpansion extends BaseModMp {
	private static Minecraft mc = ModLoader.getMinecraftInstance();
	public static EnumToolMaterial MineFist = EnumToolMaterial.Aer_Fist;
	public static EnumToolMaterial HammerJeb = EnumToolMaterial.Jeb_Hammer;
	public static EnumToolMaterial PhoenixTools = EnumToolMaterial.PhoenixTools;
	public static EnumToolMaterial VileSword = EnumToolMaterial.VileSword;
	public static EnumToolMaterial UnholySword = EnumToolMaterial.UnholySword;
	public static HashMap<Integer, String> armorMap = new HashMap();
	public static Item itemAerFist;
	public static Item itemMineFist;
	public static Item itemJebHammer;
	public static Item itemFlameGem;
	public static Item itemPhoenixSword;
	public static Item itemPhoenixPick;
	public static Item itemPhoenixAxe;
	public static Item itemPhoenixShovel;
	public static Item itemStrongHealStaff;
	public static Item itemWeakHealStaff;
	public static Item itemHealMatrix;
	public static Item itemSpeedRing;
	public static Item itemSentryShield;
	public static Item itemAerShield;
	public static Item itemLuckyPendant;
	public static Item itemValkyrieRing;
	public static Item itemJebShield;
	public static Item itemChainGloves;
	public static Item itemAerCape;
	public static Item itemPhoenixPaxel;
	public static Item itemPinkCape;
	public static Item itemOrangeCape;
	public static Item itemPurpleCape;
	public static Item itemBrownCape;
	public static Item itemTurquoiseCape;
	public static Item itemLimeCape;
	public static Item itemBlackCape;
	public static Item itemCommonHalBag;
	public static Item itemRareHalBag;
	public static Item itemLegendaryHalBag;
	public static Item itemVileEssence;
	public static Item itemVileSword;
	public static Item itemUnholySword;
	public static Item itemUnholyBow;
	public static Item itemCandy;
	public static Item itemHalloweenCape;
	public static Item itemUnholyArrow;
	public static Item itemBlueMoaStaff;
	public static Item itemWhiteMoaStaff;
	public static Item itemBlackMoaStaff;
	public static Item itemOrangeMoaEgg;
	public static Item itemVoidTomato;
	public static Item itemGoldenBrew;
	public static Item itemGoldenElixir;
	public static Item itemMoaArmor;
	public static Item itemResurrectionPendant;
	public static Block blockAdvancedIncubator;
	public static Block blockVoidWood;
	public static Block blockVoidLeaves;
	public static Block blockBookshelfOfLore;
	private static boolean isAerFistEnabled = false;
	private static boolean moreWoolInt = true;
	private static boolean baseCapeCrafting = true;
	private static boolean moreCapeCrafting = true;
	private static boolean moreCapes = true;
	public static boolean dropAccessories = true;
	public static boolean isHal;
	public static boolean forceHal;
	public static boolean changeDungeonLootAmount;
	private static Configuration config;
	public static KeyBinding keyShieldEnable = new KeyBinding("Enable/Disable Shields", 47);
	public static KeyBinding keySentryShield = new KeyBinding("Sentry Shield Activate", 46);
	public static KeyBinding keyOrangeMoa = new KeyBinding("Orange Moa GUI", 45);
	public static KeyBinding keyFireballMoa = new KeyBinding("Moa Fireball", 44);
	public static int idMineFist = 1567;
	public static int idAerFist = 1568;
	public static int idJebHammer = 1569;
	public static int idAerShield = 1570;
	public static int idAerCape = 1571;
	public static int idFlamingGem = 1572;
	public static int idHealingMatrix = 1573;
	public static int idPhoenixSword = 1574;
	public static int idPhoenixPickaxe = 1575;
	public static int idPhoenixAxe = 1576;
	public static int idPhoenixShovel = 1577;
	public static int idPhoenixPaxel = 1578;
	public static int idStrongHealStaff = 1579;
	public static int idWeakHealStaff = 1580;
	public static int idSpeedRing = 1581;
	public static int idSentryShield = 1582;
	public static int idLuckyPendant = 1583;
	public static int idValkyrieRing = 1584;
	public static int idJebShield = 1585;
	public static int idChainGloves = 1586;
	public static int idPinkCape = 1587;
	public static int idPurpleCape = 1588;
	public static int idOrangeCape = 1589;
	public static int idBrownCape = 1590;
	public static int idTurquoiseCape = 1591;
	public static int idLimeCape = 1592;
	public static int idBlackCape = 1593;
	public static int idCommonHalBag = 1594;
	public static int idRareHalBag = 1595;
	public static int idLegendaryHalBag = 1596;
	public static int idVileEssence = 1597;
	public static int idVileSword = 1598;
	public static int idUnholySword = 1599;
	public static int idUnholyBow = 1600;
	public static int idCandy = 1601;
	public static int idHalloweenCape = 1602;
	public static int idUnholyArrow = 1603;
	public static int idBlueMoaStaff = 1604;
	public static int idWhiteMoaStaff = 1605;
	public static int idBlackMoaStaff = 1606;
	public static int idOrangeMoaEgg = 1607;
	public static int idVoidUpgrade = 1608;
	public static int idGoldenBrew = 1609;
	public static int idGoldenElixir = 1610;
	public static int idMoaArmor = 1611;
	public static int idResurrectionPendant = 1612;
	public static int idAdvancedIncubator = 100;
	public static int idVoidWood = 101;
	public static int idVoidLeaves = 102;
	public static int idLoreBookshelf = 103;
	public static int weakHealAmount = 6;
	public static int strongHealAmount = 12;
	public static int advancedIncubatorGuiID = 85;
	public static int loreBookshelfGuiID = 86;
	public static int idFireBall;
	public static int idEntityUnholySword;
	public static int idEntityUnholyBow;
	public static int idEntityExplosiveUnholyBow;
	public static int idEntityLightningUnholyBow;
	public static int idEntityOrangeMoa;
	public static int idEntityMoaStaff;
	private static ArrayList enchantments;

	public String Version() {
		return "v0.4.4";
	}

	public String Name() {
		return "Aether Expansion";
	}

	public String Description() {
		return "Expanding on everyone\'s favourite mod!";
	}

	public String Icon() {
		return "/meefy/aetherexpansion/modmenu.png";
	}

	public static void addEnchantment(ItemStack from, ItemStack to, int i) {
		enchantments.add(new Enchantment(from, to, i));
	}

	public mod_AetherExpansion() {
		ModLoader.SetInGameHook(this, true, false);
	}

	public void ModsLoaded() {
		super.ModsLoaded();
		this.isHal();
			itemMineFist = (new ItemMineFist(idMineFist, MineFist)).setIconIndex(0).setItemName("Mine Fist");
			itemJebHammer = (new ItemJebHammer(idJebHammer, HammerJeb)).setIconIndex(2).setItemName("Hammer of Jeb");
			itemPhoenixSword = (new ItemPhoenixSword(idPhoenixSword, PhoenixTools)).setIconIndex(3).setItemName("Phoenix Sword");
			itemPhoenixPick = (new ItemPhoenixPickaxe(idPhoenixPickaxe, PhoenixTools)).setIconIndex(4).setItemName("Phoenix Pickaxe");
			itemPhoenixAxe = (new ItemPhoenixAxe(idPhoenixAxe, PhoenixTools)).setIconIndex(5).setItemName("Phoeix Axe");
			itemPhoenixShovel = (new ItemPhoenixShovel(idPhoenixShovel, PhoenixTools)).setIconIndex(6).setItemName("Phoenix Shovel");
			itemPhoenixPaxel = (new ItemPhoenixPaxel(idPhoenixPaxel, PhoenixTools)).setIconIndex(20).setItemName("Phoenix Paxel");
			itemStrongHealStaff = (new ItemHealStaff(idStrongHealStaff, strongHealAmount, EnumToolMaterial.IRON)).setItemName("Strong Healing Staff").setMaxDamage(1800);
			itemWeakHealStaff = (new ItemWeakHealStaff(idWeakHealStaff, weakHealAmount, EnumToolMaterial.IRON)).setItemName("Weak Healing Staff").setMaxDamage(1500);
			itemFlameGem = (new ItemAetherExpansionAccessory(idFlamingGem, 0, 0, 7)).setIconIndex(8).setItemName("Flaming Gemstone").setMaxStackSize(1);
			itemAerShield = (new ItemAetherExpansionAccessory(idAerShield, 0, 6, 3397631, 6)).setIconIndex(7).setItemName("Aer Shield").setMaxStackSize(1).setMaxDamage(60);
			itemHealMatrix = (new ItemAetherExpansionAccessory(idHealingMatrix, 0, 0, 7)).setIconIndex(10).setItemName("Healing Matrix").setMaxStackSize(1);
			itemSpeedRing = (new ItemAetherExpansionAccessory(idSpeedRing, 8, 2359040)).setIconIndex(17).setItemName("Speed ring").setMaxStackSize(1);
			itemSentryShield = (new ItemAetherExpansionAccessory(idSentryShield, 0, 0, 6)).setIconIndex(13).setItemName("Sentry Shield").setMaxDamage(50).setMaxStackSize(1);
			itemLuckyPendant = (new ItemAetherExpansionAccessory(idLuckyPendant, 0, "/meefy/aetherexpansion/accessories/luckypendant.png", 4)).setIconIndex(12).setItemName("Lucky Pendant").setMaxStackSize(1).setMaxDamage(50);
			itemValkyrieRing = (new ItemAetherExpansionAccessory(idValkyrieRing, 0)).setIconIndex(16).setItemName("Valkyrie Ring").setMaxStackSize(1);
			itemJebShield = (new ItemAetherExpansionAccessory(idJebShield, 0, 0, 6)).setIconIndex(15).setItemName("Shield of Jeb").setMaxDamage(50).setMaxStackSize(1);
			itemChainGloves = (new ItemAetherExpansionAccessory(idChainGloves, 0, "/meefy/aetherexpansion/accessories/chainglove.png", 10)).setIconIndex(18).setItemName("Chain gloves").setMaxDamage(50).setMaxStackSize(1);
			itemAerCape = (new ItemAetherExpansionAccessory(idAerCape, 0, "/meefy/aetherexpansion/capes/AerCape.png", 5)).setIconIndex(19).setItemName("Aer Cape").setMaxStackSize(1).setMaxDamage(51);
			itemPurpleCape = (new ItemAetherExpansionAccessory(idPurpleCape, 0, "/meefy/aetherexpansion/capes/PurpleCape.png", 5, 5445265)).setIconIndex(26).setItemName("Purple Cape").setMaxStackSize(1);
			itemPinkCape = (new ItemAetherExpansionAccessory(idPinkCape, 0, "/meefy/aetherexpansion/capes/PinkCape.png", 5, 9705348)).setIconIndex(26).setItemName("Pink Cape").setMaxStackSize(1);
			itemOrangeCape = (new ItemAetherExpansionAccessory(idOrangeCape, 0, "/meefy/aetherexpansion/capes/OrangeCape.png", 5, 13395456)).setIconIndex(26).setItemName("Orange Cape").setMaxStackSize(1);
			itemBrownCape = (new ItemAetherExpansionAccessory(idBrownCape, 0, "/meefy/aetherexpansion/capes/BrownCape.png", 5, 6237199)).setIconIndex(26).setItemName("Brown Cape").setMaxStackSize(1);
			itemLimeCape = (new ItemAetherExpansionAccessory(idLimeCape, 0, "/meefy/aetherexpansion/capes/GreenCape.png", 5, '\ued18')).setIconIndex(26).setItemName("Green Cape").setMaxStackSize(1);
			itemBlackCape = (new ItemAetherExpansionAccessory(idBlackCape, 0, "/meefy/aetherexpansion/capes/BlackCape.png", 5, 2562843)).setIconIndex(26).setItemName("Black Cape").setMaxStackSize(1);
			itemCommonHalBag = (new ItemCommonHalBag(idCommonHalBag)).setIconIndex(224).setItemName("Common Halloween Bag").setMaxStackSize(8);
			itemRareHalBag = (new ItemRareHalBag(idRareHalBag)).setIconIndex(225).setItemName("Rare Halloween Bag").setMaxStackSize(8);
			itemLegendaryHalBag = (new ItemLegendaryHalBag(idLegendaryHalBag)).setIconIndex(226).setItemName("Legendary Halloween Bag").setMaxStackSize(8);
			itemVileEssence = (new ItemAetherExpansion(idVileEssence)).setIconIndex(243).setItemName("Vile Essence");
			itemVileSword = (new ItemVileBlade(idVileSword, VileSword)).setIconIndex(244).setItemName("Vile Sword");
			itemUnholySword = (new ItemUnholySword(idUnholySword, UnholySword)).setIconIndex(245).setItemName("Unholy Sword");
			itemUnholyBow = (new ItemUnholyBow(idUnholyBow)).setIconIndex(246).setItemName("Unholy Bow").setMaxDamage(1500).setMaxStackSize(1);
			itemCandy = (new ItemCandy(idCandy)).setItemName("Candy").setMaxStackSize(8);
			itemHalloweenCape = (new ItemAetherExpansionAccessory(idHalloweenCape, 0, "/meefy/aetherexpansion/capes/HalloweenCape.png", 5)).setIconIndex(247).setItemName("Halloween Cape");
			itemUnholyArrow = (new ItemAetherExpansion(idUnholyArrow)).setIconIndex(248).setItemName("Unholy Arrow");
			itemBlueMoaStaff = (new ItemBaseMoaStaff(idBlueMoaStaff, MoaColour.getColour(0))).setIconIndex(39).setItemName("Blue Moa Staff").setMaxDamage(40);
			itemWhiteMoaStaff = (new ItemBaseMoaStaff(idWhiteMoaStaff, MoaColour.getColour(2))).setIconIndex(40).setItemName("White Moa Staff").setMaxDamage(40);
			itemBlackMoaStaff = (new ItemBaseMoaStaff(idBlackMoaStaff, MoaColour.getColour(1))).setIconIndex(41).setItemName("Black Moa Staff").setMaxDamage(40);
			itemOrangeMoaEgg = (new ItemOrangeMoaEgg(idOrangeMoaEgg, 15560724)).setIconIndex(32).setItemName("Orange Moa Egg");
			itemVoidTomato = (new ItemAetherExpansion(idVoidUpgrade)).setIconIndex(42).setItemName("Moa Upgrade").setMaxStackSize(8);
			itemGoldenBrew = (new ItemAetherExpansion(idGoldenBrew)).setIconIndex(44).setItemName("Golden Brew").setMaxStackSize(1);
			itemGoldenElixir = (new ItemAetherExpansion(idGoldenElixir)).setIconIndex(38).setItemName("Golden Elixir");
			itemMoaArmor = (new ItemMoaArmor(idMoaArmor)).setItemName("Moa Armor").setMaxStackSize(1);
			itemResurrectionPendant = (new ItemAetherExpansionAccessory(idResurrectionPendant, 0, "/meefy/aetherexpansion/accessories/ResurrectionPendant.png", 4)).setIconIndex(43).setItemName("Resurrection Pendant").setMaxStackSize(1);
			blockAdvancedIncubator = (new BlockAdvancedIncubator(idAdvancedIncubator)).setBlockName("Advanced Incubator").setHardness(2.0F);
			blockVoidWood = (new BlockVoidWood(idVoidWood)).setBlockName("Void Wood").setHardness(2.0F).setStepSound(Block.soundWoodFootstep);
			blockVoidLeaves = (new BlockVoidLeaves(idVoidLeaves, 82)).setBlockName("Void Leaves").setHardness(0.2F).setStepSound(Block.soundGrassFootstep);
			blockBookshelfOfLore = (new BlockLoreBookshelf(idLoreBookshelf)).setBlockName("Lore Bookshelf").setHardness(2.0F).setStepSound(Block.soundWoodFootstep);
			ModLoaderMp.RegisterGUI(this, advancedIncubatorGuiID);
			ModLoaderMp.RegisterGUI(this, loreBookshelfGuiID);
			ModLoader.RegisterBlock(blockAdvancedIncubator);
			ModLoader.RegisterBlock(blockVoidWood);
			ModLoader.RegisterBlock(blockVoidLeaves);
			ModLoader.RegisterBlock(blockBookshelfOfLore);
			ModLoader.RegisterTileEntity(TileEntityAdvancedIncubator.class, "AdvancedIncubator");
			ModLoader.RegisterTileEntity(TileEntityLoreBookshelf.class, "Lore Bookshelf");
			MinecraftForge.setBlockHarvestLevel(blockAdvancedIncubator, "pickaxe", 0);
			MinecraftForge.setBlockHarvestLevel(blockVoidWood, "axe", 0);
			MinecraftForge.setBlockHarvestLevel(blockBookshelfOfLore, "axe", 0);
			ModLoader.RegisterKey(this, keySentryShield, false);
			ModLoader.RegisterKey(this, keyShieldEnable, false);
			ModLoader.RegisterKey(this, keyOrangeMoa, false);
			ModLoader.RegisterKey(this, keyFireballMoa, false);
			MinecraftForge.setToolClass(itemMineFist, "paxel", 3);
			MinecraftForge.setToolClass(itemJebHammer, "paxel", 3);
			MinecraftForge.setToolClass(itemPhoenixPick, "pickaxe", 3);
			MinecraftForge.setToolClass(itemPhoenixAxe, "axe", 3);
			MinecraftForge.setToolClass(itemPhoenixShovel, "shovel", 3);
			MinecraftForge.setToolClass(itemPhoenixPaxel, "paxel", 3);
			TileEntityEnchanter.addEnchantment(new ItemStack(itemSentryShield, 1), new ItemStack(itemSentryShield, 1), 20000);
			TileEntityEnchanter.addEnchantment(new ItemStack(itemLuckyPendant, 1), new ItemStack(itemLuckyPendant, 1), 7500);
			TileEntityEnchanter.addEnchantment(new ItemStack(itemJebShield, 1), new ItemStack(itemJebShield, 1), 12500);
			TileEntityEnchanter.addEnchantment(new ItemStack(itemAerShield, 1), new ItemStack(itemAerShield, 1), 7500);
			TileEntityEnchanter.addEnchantment(new ItemStack(itemChainGloves, 1), new ItemStack(itemChainGloves, 1), 1000);
			TileEntityEnchanter.addEnchantment(new ItemStack(itemAerCape, 1), new ItemStack(itemAerCape, 1), 20000);
			if(isHal) {
				TileEntityEnchanter.addEnchantment(new ItemStack(Block.slowSand, 1), new ItemStack(itemVileEssence, 1), 2500);
				ModLoader.AddRecipe(new ItemStack(itemVileSword, 1), new Object[]{"XXX", "XYX", "XXX", Character.valueOf('Y'), Item.swordGold, Character.valueOf('X'), itemVileEssence});
				System.out.println("[Aether Expansion] Happy Halloween!");
			}

			ModLoader.SetInGameHook(this, true, false);
			PlayerAPI.RegisterPlayerBase(PlayerBaseAetherExpansion.class);
			this.addVanillaDungeonLoot();
			this.RegisterEntities();
			this.RegisterLore();
			this.RegisterNames();
			this.RegisterRecipes();
			new AetherExpansionAchievements();
			MinecraftForge.registerCraftingHandler(new AetherCraftingHandler());
		

		if(isAerFistEnabled) {
			itemAerFist = (new ItemAerFist(idAerFist, MineFist)).setIconIndex(1).setItemName("Aer Fist");
			GuiLore.lores.add(new Lore(itemAerFist, "\u00a7eAer Fist", "Not fully implemented.", "Unfinished item.", "May revisit soon.", "", "", "", 2));
			ModLoader.AddName(itemAerFist, "\u00a7eAer Fist");
			MinecraftForge.setToolClass(itemAerFist, "pickaxe", 3);
			MinecraftForge.setToolClass(itemAerFist, "axe", 3);
			MinecraftForge.setToolClass(itemAerFist, "shovel", 3);
		}

		if(changeDungeonLootAmount) {
			LootType.BRONZE.setMaximumLootPerChest(7);
			LootType.BRONZE.setGuaranteedLootPerChest(4);
			LootType.SILVER.setMaximumLootPerChest(7);
			LootType.SILVER.setGuaranteedLootPerChest(4);
			LootType.GOLD.setMaximumLootPerChest(7);
			LootType.GOLD.setGuaranteedLootPerChest(4);
		}

		net.mine_diver.aetherapi.api.event.dimension.world.generation.dungeon.DungeonLoot.EVENT.register(new AetherDungeonLoot());
		AetherPopulator.EVENT.register(new VoidTreeGenerator());

		MinecraftForgeClient.preloadTexture("/meefy/aetherexpansion/items.png");
	}

	private void RegisterEntities() {
		ModLoader.RegisterEntityID(EntityAetherFireBall.class, "Fire Ball", idFireBall);
		ModLoader.RegisterEntityID(EntityUnholySword.class, "Unholy Sword", idEntityUnholySword);
		ModLoader.RegisterEntityID(EntityUnholyArrow.class, "Unholy Arrow", idEntityUnholyBow);
		ModLoader.RegisterEntityID(EntityExplosiveUnholyArrow.class, "Unholy Explosive Arrow", idEntityExplosiveUnholyBow);
		ModLoader.RegisterEntityID(EntityLightningUnholyArrow.class, "Unholy Lightning Arrow", idEntityLightningUnholyBow);
		ModLoader.RegisterEntityID(EntityMoaStaff.class, "Entity Moa Staff", idEntityMoaStaff);
		ModLoader.RegisterEntityID(EntityOrangeMoa.class, "Entity Orange Moa", idEntityOrangeMoa);
		ModLoaderMp.RegisterNetClientHandlerEntity(EntityAetherFireBall.class, idFireBall);
		ModLoaderMp.RegisterNetClientHandlerEntity(EntityExplosiveUnholyArrow.class, idEntityExplosiveUnholyBow);
		ModLoaderMp.RegisterNetClientHandlerEntity(EntityLightningUnholyArrow.class, idEntityLightningUnholyBow);
		ModLoaderMp.RegisterNetClientHandlerEntity(EntityUnholyArrow.class, idEntityUnholyBow);
		ModLoaderMp.RegisterNetClientHandlerEntity(EntityUnholySword.class, idEntityUnholySword);
		ModLoaderMp.RegisterNetClientHandlerEntity(EntityMoaStaffMp.class, idEntityMoaStaff);
		ModLoaderMp.RegisterNetClientHandlerEntity(EntityOrangeMoa.class, idEntityOrangeMoa);
	}

	private void RegisterRecipes() {
		ModLoader.AddRecipe(new ItemStack(itemPhoenixPaxel, 1), new Object[]{"XCV", " H ", " H ", Character.valueOf('H'), Block.obsidian, Character.valueOf('X'), itemPhoenixAxe, Character.valueOf('C'), itemPhoenixPick, Character.valueOf('V'), itemPhoenixShovel});
		ModLoader.AddRecipe(new ItemStack(itemPinkCape, 1), new Object[]{"XX", "XX", "XX", Character.valueOf('X'), new ItemStack(Block.cloth, 1, 6)});
		ModLoader.AddRecipe(new ItemStack(itemPinkCape, 1), new Object[]{"XX", "XX", "XX", Character.valueOf('X'), new ItemStack(Block.cloth, 1, 2)});
		ModLoader.AddRecipe(new ItemStack(itemPurpleCape, 1), new Object[]{"XX", "XX", "XX", Character.valueOf('X'), new ItemStack(Block.cloth, 1, 10)});
		ModLoader.AddRecipe(new ItemStack(itemOrangeCape, 1), new Object[]{"XX", "XX", "XX", Character.valueOf('X'), new ItemStack(Block.cloth, 1, 1)});
		ModLoader.AddRecipe(new ItemStack(itemBrownCape, 1), new Object[]{"XX", "XX", "XX", Character.valueOf('X'), new ItemStack(Block.cloth, 1, 12)});
		ModLoader.AddRecipe(new ItemStack(itemLimeCape, 1), new Object[]{"XX", "XX", "XX", Character.valueOf('X'), new ItemStack(Block.cloth, 1, 5)});
		ModLoader.AddRecipe(new ItemStack(itemBlackCape, 1), new Object[]{"XX", "XX", "XX", Character.valueOf('X'), new ItemStack(Block.cloth, 1, 15)});
		ModLoader.AddRecipe(new ItemStack(itemBlackCape, 1), new Object[]{"XX", "XX", "XX", Character.valueOf('X'), new ItemStack(Block.cloth, 1, 7)});
		ModLoader.AddRecipe(new ItemStack(itemLimeCape, 1), new Object[]{"XX", "XX", "XX", Character.valueOf('X'), new ItemStack(Block.cloth, 1, 13)});
		ModLoader.AddRecipe(new ItemStack(itemHealMatrix, 1), new Object[]{"XYX", Character.valueOf('Y'), AetherItems.GoldenAmber, Character.valueOf('X'), AetherItems.RegenerationStone});
		ModLoader.AddRecipe(new ItemStack(itemOrangeMoaEgg, 1), new Object[]{"XXX", "XYX", "XXX", Character.valueOf('X'), itemGoldenElixir, Character.valueOf('Y'), new ItemStack(AetherItems.MoaEgg, 1, 1)});
		ModLoader.AddRecipe(new ItemStack(blockAdvancedIncubator), new Object[]{"XYX", "YZY", "XYX", Character.valueOf('Y'), itemGoldenElixir, Character.valueOf('Z'), AetherBlocks.Incubator, Character.valueOf('X'), AetherBlocks.EnchantedGravitite});
		ModLoader.AddRecipe(new ItemStack(blockBookshelfOfLore), new Object[]{"XXX", "ABC", "XXX", Character.valueOf('X'), AetherBlocks.Plank, Character.valueOf('A'), new ItemStack(AetherItems.LoreBook, 1, 0), Character.valueOf('B'), new ItemStack(AetherItems.LoreBook, 1, 1), Character.valueOf('C'), new ItemStack(AetherItems.LoreBook, 1, 2)});
		ModLoader.AddRecipe(new ItemStack(itemGoldenBrew), new Object[]{"XYX", "YZY", "XYX", Character.valueOf('X'), AetherItems.GoldenAmber, Character.valueOf('Y'), itemGoldenElixir, Character.valueOf('Z'), new ItemStack(AetherItems.Bucket, 1, 3)});
	}

	private void addVanillaDungeonLoot() {
		SAPI.dungeonAddItem(new DungeonLoot(new ItemStack(itemMoaArmor, 1, 2)), 1);
		SAPI.dungeonAddItem(new DungeonLoot(new ItemStack(itemMoaArmor, 1, 1)), 1);
		SAPI.dungeonAddItem(new DungeonLoot(new ItemStack(itemMoaArmor, 1, 0)), 1);
	}

	private void RegisterNames() {
		ModLoader.AddName(itemMineFist, "\u00a7eFist of mine_diver");
		ModLoader.AddName(itemJebHammer, "\u00a7bHammer of Jeb");
		ModLoader.AddName(itemAerShield, "\u00a7aAer Shield");
		ModLoader.AddName(itemFlameGem, "\u00a7eFlaming Gemstone");
		ModLoader.AddName(itemPhoenixSword, "\u00a7aPhoenix Sword");
		ModLoader.AddName(itemPhoenixPick, "\u00a7aPhoenix Pickaxe");
		ModLoader.AddName(itemPhoenixAxe, "\u00a7aPhoenix Axe");
		ModLoader.AddName(itemPhoenixShovel, "\u00a7aPhoenix Shovel");
		ModLoader.AddName(itemPhoenixPaxel, "\u00a7aPhoenix Paxel");
		ModLoader.AddName(itemStrongHealStaff, "\u00a7aStaff of Healing");
		ModLoader.AddName(itemWeakHealStaff, "\u00a7aStaff of Lesser Healing");
		ModLoader.AddName(itemHealMatrix, "\u00a7aHealing Matrix");
		ModLoader.AddName(itemSpeedRing, "\u00a7aRing of Speed");
		ModLoader.AddName(itemSentryShield, "\u00a7aSentry Shield");
		ModLoader.AddName(itemLuckyPendant, "\u00a7aLucky Pendant");
		ModLoader.AddName(itemJebShield, "\u00a7aShield of Jeb");
		ModLoader.AddName(itemValkyrieRing, "\u00a7aValkyrie Ring");
		ModLoader.AddName(itemChainGloves, "Chain Gloves");
		ModLoader.AddName(itemAerCape, "\u00a7aAer Cape");
		ModLoader.AddName(itemPinkCape, "Pink Cape");
		ModLoader.AddName(itemPurpleCape, "Purple Cape");
		ModLoader.AddName(itemOrangeCape, "Orange Cape");
		ModLoader.AddName(itemBrownCape, "Brown Cape");
		ModLoader.AddName(itemLimeCape, "Green Cape");
		ModLoader.AddName(itemBlackCape, "Black Cape");
		ModLoader.AddName(itemCommonHalBag, "\u00a7aCommon Halloween Bag");
		ModLoader.AddName(itemRareHalBag, "\u00a75Rare Halloween Bag");
		ModLoader.AddName(itemLegendaryHalBag, "\u00a76Legendary Halloween Bag");
		ModLoader.AddName(itemVileEssence, "Vile Essence");
		ModLoader.AddName(itemVileSword, "\u00a7aVile Blade");
		ModLoader.AddName(itemUnholySword, "\u00a74Unholy Sword");
		ModLoader.AddName(itemUnholyBow, "\u00a74Unholy Crossbow");
		ModLoader.AddName(new ItemStack(itemCandy, 1, 0), "Candy");
		ModLoader.AddName(new ItemStack(itemCandy, 1, 1), "Candy");
		ModLoader.AddName(new ItemStack(itemCandy, 1, 2), "Candy");
		ModLoader.AddName(new ItemStack(itemCandy, 1, 3), "Candy");
		ModLoader.AddName(itemHalloweenCape, "\u00a74Halloween Cape");
		ModLoader.AddName(itemUnholyArrow, "\u00a74Unholy Arrow");
		ModLoader.AddName(itemBlueMoaStaff, "Blue Moa Staff");
		ModLoader.AddName(itemWhiteMoaStaff, "White Moa Staff");
		ModLoader.AddName(itemBlackMoaStaff, "Black Moa Staff");
		ModLoader.AddName(itemOrangeMoaEgg, "Orange Moa Egg");
		ModLoader.AddName(itemVoidTomato, "\u00a7eVoid Tomato");
		ModLoader.AddName(itemGoldenBrew, "\u00a7aGolden Brew");
		ModLoader.AddName(itemGoldenElixir, "Golden Elixir");
		ModLoader.AddName(new ItemStack(itemMoaArmor, 1, 0), "Golden Moa Armor");
		ModLoader.AddName(new ItemStack(itemMoaArmor, 1, 1), "Iron Moa Armor");
		ModLoader.AddName(new ItemStack(itemMoaArmor, 1, 2), "Diamond Moa Armor");
		ModLoader.AddName(new ItemStack(itemMoaArmor, 1, 3), "Zanite Moa Armor");
		ModLoader.AddName(new ItemStack(itemMoaArmor, 1, 4), "Gravitite Moa Armor");
		ModLoader.AddName(itemResurrectionPendant, "\u00a7aResurrection Pendant");
		ModLoader.AddName(blockAdvancedIncubator, "Advanced Incubator");
		ModLoader.AddName(new ItemStack(blockVoidWood, 1), "Void Log");
		ModLoader.AddName(new ItemStack(blockVoidLeaves, 1), "Void Leaves");
		ModLoader.AddName(blockBookshelfOfLore, "Bookshelf of Lore");
	}

	private void RegisterLore() {
		GuiLore.lores.add(new Lore(itemLuckyPendant, "\u00a7aLucky Pendant", "A pendant that has", "a 15% chance to", "negate damage that", "isn\'t from a mob.", "Also drops more ore", "with Jeb Hammer.", 2));
		GuiLore.lores.add(new Lore(itemSentryShield, "\u00a7aSentry Shield", "Has 15% chance to", "block damage and", "create an explosion", "around the player.", "Press button for", "ability.", 2));
		GuiLore.lores.add(new Lore(itemStrongHealStaff, "\u00a7aStaff of Healing", "Heals any player", "or mob. Right click to", "heal. Hit a mob or", "player to heal", "them. Unbreakable", "but has a cooldown.", 2));
		GuiLore.lores.add(new Lore(itemWeakHealStaff, "\u00a7aStaff of Lesser Healing", "Like the Staff of", "Healing but heals", "less and has a", "smaller durability", "buffer.", "", 2));
		GuiLore.lores.add(new Lore(itemMineFist, "\u00a7eFist of mine_diver", "Has extended reach.", "Can break any", "block. Right clicking", "destroys area.", "Has a 10 cooldown", "on the ability though.", 2));
		GuiLore.lores.add(new Lore(itemJebHammer, "\u00a7bJeb Hammer", "Mines any block at", "fast speeds. Also", "has area mode. 25%", "chance to double", "aether ore drops", "with Lucky Pendant.", 2));
		GuiLore.lores.add(new Lore(itemValkyrieRing, "\u00a7aValkyrie Ring", "Extends reach of", "every tool by 3", "blocks. Also extends", "block placement", "range.", "", 2));
		GuiLore.lores.add(new Lore(itemChainGloves, "Chain Gloves", "Has no use, added", "just because.", "", "", "", "", 0));
		GuiLore.lores.add(new Lore(itemPhoenixSword, "\u00a7aPhoenix Sword", "Lights mobs on fire.", "can be used as a", "flint and steel.", "Can also shoot a", "fireball projectile if", "durability isn\'t low.", 2));
		GuiLore.lores.add(new Lore(itemPhoenixPick, "\u00a7aPhoenix Pickaxe", "Smelts pickaxe", "stuff. Yay!", "", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemPhoenixAxe, "\u00a7aPhoenix Axe", "Smelts axe stuff.", "Yay!", "", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemPhoenixShovel, "\u00a7aPhoenix Shovel", "Smelts shovel", "stuff. Yay!", "", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemPhoenixPaxel, "\u00a7aPhoenix Paxel", "Smelts all stuff.", "Yay!", "", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemHealMatrix, "\u00a7aHealing Matrix", "Generates health", "at a rate that is", "twice as fast as", "the healing stone.", "Does not stack with", "the healing stone.", 2));
		GuiLore.lores.add(new Lore(itemFlameGem, "\u00a7eFlaming Gemstone", "Has a 25% chance", "to set the attacker", "on fire for 10", "seconds.", "", "", 2));
		GuiLore.lores.add(new Lore(itemSpeedRing, "\u00a7aRing of Speed", "Increases the", "player\'s speed.", "", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemJebShield, "\u00a7aShield of Jeb", "Has a 20% chance to", "block damage from", "attacker and deal", "4x more damage", "back to the", " attacker.", 2));
		GuiLore.lores.add(new Lore(itemAerShield, "\u00a7aAer Shield", "Has a 25% chance to", "block damage from", "attacker and launch", "the attacker in the", "air.", "", 2));
		GuiLore.lores.add(new Lore(itemAerCape, "\u00a7aAer Cape", "Ability to jump 3", "times midair. Negates", "fall damage. Must be", "repaired in the", "enchanter for more", "uses. Unbreakable.", 2));
		GuiLore.lores.add(new Lore(itemPinkCape, "Pink Cape", "Worn in cape", "slot.", "Purely decorative.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemPurpleCape, "Purple Cape", "Worn in cape", "slot.", "Purely decorative.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemLimeCape, "Green Cape", "Worn in cape", "slot.", "Purely decorative.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemOrangeCape, "Orange Cape", "Worn in cape", "slot.", "Purely decorative.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemBrownCape, "Brown Cape", "Worn in cape", "slot.", "Purely decorative.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemBlackCape, "Black Cape", "Worn in cape", "slot.", "Purely decorative.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemCommonHalBag, "\u00a7aCommon Halloween Bag", "Found during the", "spoopy season.", "Has some cool stuff.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemRareHalBag, "\u00a75Rare Halloween Bag", "Found during the", "spoopy season.", "Has some cool stuff.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemLegendaryHalBag, "\u00a76Legendary Halloween Bag", "Found during the", "spoopy season.", "Has some cool stuff.", "", "", "", 2));
		GuiLore.lores.add(new Lore(new ItemStack(itemCandy, 1, 0), "Candy", "Known to be healthy.", "Eat them all at", "once.", "", "", "", 2));
		GuiLore.lores.add(new Lore(new ItemStack(itemCandy, 1, 1), "Candy", "Known to be healthy.", "Eat them all at", "once.", "", "", "", 2));
		GuiLore.lores.add(new Lore(new ItemStack(itemCandy, 1, 2), "Candy", "Known to be healthy.", "Eat them all at", "once.", "", "", "", 2));
		GuiLore.lores.add(new Lore(new ItemStack(itemCandy, 1, 3), "Candy", "Known to be healthy.", "Eat them all at", "once.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemVileEssence, "Vile Essence", "Useless and gross.", "Maybe it has a", "purpose?", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemVileSword, "\u00a7aVile Blade", "Killing mobs during", "the spoopy season", "has a chance to", "drop some good", "loot! Lucky pendant", "increases chances.", 2));
		GuiLore.lores.add(new Lore(itemHalloweenCape, "\u00a74Halloween Cape", "Exclusive cape that", "is purely cosmetic.", "", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemUnholyArrow, "\u00a74Unholy Arrow", "Ammunition for the", "\u00a74Unholy Crossbow", "Found in halloween", "bags.", "", "", 2));
		GuiLore.lores.add(new Lore(itemUnholyBow, "\u00a74Unholy Crossbow", "Shoots lightning", "or explosive bolts.", "Use sneak+right", "click to swap", "modes. Uses unholy", "arrows as ammo.", 2));
		GuiLore.lores.add(new Lore(itemUnholySword, "\u00a74Unholy Sword", "Has a chance to", "create an explosion", "when fighting. Right", "clicking shoots a", "poisonous lightning", "dart.", 2));
		GuiLore.lores.add(new Lore(itemBlueMoaStaff, "Blue Moa Staff", "Used for capturing", "a blue moa. This is", "pog. Found in", "bronze dungeons.", "", "", 2));
		GuiLore.lores.add(new Lore(itemWhiteMoaStaff, "White Moa Staff", "Used for capturing", "a white moa. This is", "pog. Found in silver", "dungeons.", "", "", 2));
		GuiLore.lores.add(new Lore(itemBlackMoaStaff, "Black Moa Staff", "Used for capturing", "a black moa. This is", "pog. Found in gold", "dungeons.", "", "", 2));
		GuiLore.lores.add(new Lore(itemOrangeMoaEgg, "Orange Moa Egg", "Used in advanced", "incubator. Orange", "moa can be", "upgraded.", "", "", 2));
		GuiLore.lores.add(new Lore(itemGoldenElixir, "Golden Elixir", "Has many uses.", "Use sparingly. This", "is not pog.", "", "", "", 2));
		GuiLore.lores.add(new Lore(new ItemStack(itemMoaArmor, 1, 0), "Golden Moa Armor", "Weakest Moa armor.", "Side note: if it\'s", "like 2050, is Intel", "still releasing 14 NM", "CPUs?", "", 2));
		GuiLore.lores.add(new Lore(new ItemStack(itemMoaArmor, 1, 1), "Iron Moa Armor", "Strong Moa armor.", "I am stronk.", "Stronks = Stonks", "", "", "", 2));
		GuiLore.lores.add(new Lore(new ItemStack(itemMoaArmor, 1, 2), "Diamond Moa Armor", "Strongest Moa", "armor. Does anyone", "actually read these?", "", "", "", 2));
		GuiLore.lores.add(new Lore(new ItemStack(itemMoaArmor, 1, 3), "Zanite Moa Armor", "Strong Moa armor.", "Oh it\'s purple! So", "cute like Meefy-", "Chan! Ok sorry I\'m", "cringe.", "", 2));
		GuiLore.lores.add(new Lore(new ItemStack(itemMoaArmor, 1, 4), "Gravitite Moa Armor", "Strongest Moa", "armor. Also makes", "moa jump higher.", "Proof that la", "cronge will prevail.", "", 2));
		GuiLore.lores.add(new Lore(blockVoidLeaves, "Void Leaves", "This is unobtainable.", "The fact that", "you\'re reading this", "is maaaad sus.", "", "", 2));
		GuiLore.lores.add(new Lore(blockVoidWood, "Void Wood", "Unobtainable. But!", "La cronge shall", "prevail.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemVoidTomato, "\u00a7eVoid Tomato", "If it\'s in the void,", "how are you reading", "this? Ok seriously", "it upgrades orange", "moas. Happy? K", "cool.", 2));
		GuiLore.lores.add(new Lore(itemGoldenBrew, "\u00a7aGolden Brew", "When the imposter is", "sus, give him this.", "He will be speeedy", "", "", "", 2));
		GuiLore.lores.add(new Lore(blockAdvancedIncubator, "Advanced Incubator", "Incubates orange", "moa eggs. Evolution", "is great isn\'t it.", "", "", "", 2));
		GuiLore.lores.add(new Lore(itemResurrectionPendant, "\u00a7aResurrection Pendant", "Will save your life", "once when you die.", "Oh what a hero!", "Give him a bread", "sandwich. ", "", 2));
		GuiLore.lores.add(new Lore(blockBookshelfOfLore, "Bookshelf of Lore", "Contains secrets", "to the universe, it", "knows all.", "", "", "", 0));
		GuiLore.lores.add(new Lore(blockBookshelfOfLore, "Bookshelf of Lore", "Contains secrets", "to the universe, it", "knows all.", "", "", "", 1));
		GuiLore.lores.add(new Lore(blockBookshelfOfLore, "Bookshelf of Lore", "Contains secrets", "to the universe, it", "knows all.", "", "", "", 2));
	}

	private void isHal() {
		Calendar cal = Calendar.getInstance();
		int day = cal.get(5);
		int month = cal.get(2);
		if(day >= 18 && day <= 31 && month == 9) {
			isHal = true;
		} else {
			isHal = false;
		}

		if(forceHal) {
			isHal = forceHal;
		}

	}

	public static ISaveHandler getSaveHandler(World world) {
		return world.saveHandler;
	}

	public static String getSaveDirectory(SaveHandler save) {
		return save.getSaveDirectory();
	}

	public static int damageDropped(Block block, int md) {
		return block.damageDropped(md);
	}

	public static boolean isImmuneToFire(EntityLiving living) {
		return living.isImmuneToFire;
	}

	public static boolean isImmuneToFire(Entity living) {
		return living.isImmuneToFire;
	}

	public static Random getRand(EntityLiving living) {
		return living.rand;
	}

	public static boolean isInWater(EntityPlayer player) {
		return player.isInWater();
	}

	public static boolean isJumping(EntityPlayer player) {
		return player.isJumping;
	}

	public static boolean isJumpingEntity(EntityLiving living) {
		return living.isJumping;
	}

	public static void setFallDistance(EntityPlayer player, float i) {
		player.fallDistance = i;
	}

	public static void setFallDistanceEntity(Entity player, float i) {
		player.fallDistance = i;
	}

	public static float getMoveForward(EntityLiving entity) {
		return entity.moveForward;
	}

	public static float getMoveStrafing(EntityLiving entity) {
		return entity.moveStrafing;
	}

	private void renderJumps() {
		if(mc.thePlayer != null && mc.thePlayer.ridingEntity instanceof EntityOrangeMoa) {
			PlayerBaseAetherExpansion playerBase = (PlayerBaseAetherExpansion)PlayerAPI.getPlayerBase(mc.thePlayer, PlayerBaseAetherExpansion.class);
			if(mc.playerController.shouldDrawHUD() && mc.inGameHasFocus) {
				ScaledResolution scaledresolution = new ScaledResolution(mc.gameSettings, mc.displayWidth, mc.displayHeight);
				EntityOrangeMoa moa = (EntityOrangeMoa)mc.thePlayer.ridingEntity;
				int width = scaledresolution.getScaledWidth();
				int height = scaledresolution.getScaledHeight();
				GL11.glBindTexture(GL11.GL_TEXTURE_2D, mc.renderEngine.getTexture("/aether/gui/jumps.png"));
				GL11.glEnable(GL11.GL_BLEND);
				GL11.glBlendFunc(GL11.GL_ONE_MINUS_DST_COLOR, GL11.GL_ONE_MINUS_SRC_COLOR);
				GL11.glColor3f(1.0F, 1.0F, 1.0F);
				GL11.glDisable(GL11.GL_BLEND);

				for(int jump = 0; jump < moa.getMaxJumps(); ++jump) {
					int yPos = height - 44;
					int xPos = width / 2 + 1 + 9 * (jump + 1);
					if(jump < moa.jrem) {
						playerBase.drawTexturedModalRect(xPos, yPos, 0, 0, 9, 11);
					} else {
						playerBase.drawTexturedModalRect(xPos, yPos, 10, 0, 9, 11);
					}
				}
			}

			GL11.glDisable(GL11.GL_BLEND);
		}
	}

	public static boolean equippedJebHammer(EntityPlayer player) {
		ItemStack itemstack = player.inventory.getCurrentItem();
		return itemstack != null && itemstack.itemID == itemJebHammer.shiftedIndex;
	}

	public static boolean equippedSkyrootPaxel(EntityPlayer player) {
		return false;
	}

	public boolean OnTickInGame(Minecraft game) {
		EntityPlayerSP player = game.thePlayer;
		if(player != null) {
			PlayerBaseAetherExpansion playerBase = (PlayerBaseAetherExpansion)PlayerAPI.getPlayerBase(player, PlayerBaseAetherExpansion.class);
			PlayerBaseAether playerBaseAether = (PlayerBaseAether)PlayerAPI.getPlayerBase(player, PlayerBaseAether.class);
			if(!player.isRiding() && playerBaseAether.inv.slots[1] != null && playerBaseAether.inv.slots[1].itemID == itemAerCape.shiftedIndex) {
				playerBase.renderJumps();
			}

			if(player.isRiding() && player.ridingEntity instanceof EntityOrangeMoa) {
				this.renderJumps();
				if(playerBase.isMoaGUI) {
					this.drawText(game);
				}
			}
		}

		return true;
	}

	public void drawText(Minecraft mc) {
		if(!mc.isGamePaused && mc.currentScreen == null) {
			FontRenderer font = mc.fontRenderer;
			EntityOrangeMoa moa = (EntityOrangeMoa)mc.thePlayer.ridingEntity;
			String armor = (String)armorMap.get(Integer.valueOf(moa.getArmor()));
			String ballStatus;
			if(!moa.getFireball()) {
				ballStatus = "Locked";
			} else {
				ballStatus = "Unlocked";
			}

			String ready;
			if(moa.getShoot()) {
				ready = "Ready";
			} else {
				ready = "Not Ready";
			}

			font.drawStringWithShadow("\u00a7cMoa Stats", 2, 2, 16777215);
			font.drawStringWithShadow("\u00a7aUpgrades Available: " + moa.getUpgrades(), 2, 15, 16777215);
			DecimalFormat df = new DecimalFormat("#.##");
			font.drawStringWithShadow("\u00a7aSpeed Factor: " + df.format((double)moa.speedfactor) + "x", 2, 28, 16777215);
			font.drawStringWithShadow("\u00a7aJumps: " + moa.getMaxJumps(), 2, 41, 16777215);
			font.drawStringWithShadow("\u00a7aUpgrade Increase: " + moa.getUpgradeIncrease(), 2, 54, 16777215);
			font.drawStringWithShadow("\u00a7aArmor: " + armor, 2, 67, 16777215);
			font.drawStringWithShadow("\u00a7aHealth: " + moa.health, 2, 80, 16777215);
			font.drawStringWithShadow("\u00a7aFireball: " + ballStatus, 2, 93, 16777215);
			if(moa.getFireball()) {
				font.drawStringWithShadow("\u00a7aFireball Status: " + ready, 2, 106, 16777215);
			}

		}
	}

	public void HandlePacket(Packet230ModLoader packet) {
		World world = mc.theWorld;
		EntityPlayerSP player = mc.thePlayer;
		EntityOrangeMoa ent3;
		switch(packet.packetType) {
		case 4:
			world.spawnParticle(packet.dataString[0], (double)packet.dataFloat[0], (double)packet.dataFloat[1], (double)packet.dataFloat[2], (double)packet.dataFloat[3], (double)packet.dataFloat[4], (double)packet.dataFloat[5]);
			break;
		case 5:
			if(packet.dataInt[0] == 1) {
				ItemJebHammer.areaMode = true;
			} else if(packet.dataInt[0] == 2) {
				ItemJebHammer.areaMode = false;
			}
			break;
		case 6:
			if(packet.dataInt[0] == 1) {
				PlayerBaseAetherExpansion.ready = true;
			}
			break;
		case 7:
			world.playSoundAtEntity(getEntityByID(packet.dataInt[0]), packet.dataString[0], packet.dataFloat[0], packet.dataFloat[1]);
			PlayerBaseAetherExpansion.phoenixReady = false;
		case 8:
		case 11:
		case 12:
		case 13:
		default:
			break;
		case 9:
			world.playSoundEffect((double)packet.dataFloat[0], (double)packet.dataFloat[1], (double)packet.dataFloat[2], packet.dataString[0], packet.dataFloat[3], packet.dataFloat[4]);
			break;
		case 10:
			world.playSoundEffect((double)packet.dataInt[0], (double)packet.dataInt[1], (double)packet.dataInt[2], packet.dataString[0], packet.dataFloat[0], packet.dataFloat[1]);
			break;
		case 14:
			world.playSoundAtEntity(getEntityByID(packet.dataInt[0]), packet.dataString[0], packet.dataFloat[0], packet.dataFloat[1]);
			break;
		case 15:
			if(player != null && player.isRiding() && player.ridingEntity instanceof EntityOrangeMoa) {
				ent3 = (EntityOrangeMoa)player.ridingEntity;
				ent3.speedfactor = packet.dataFloat[0];
			}
			break;
		case 16:
			if(player != null && player.isRiding() && player.ridingEntity instanceof EntityOrangeMoa) {
				ent3 = (EntityOrangeMoa)player.ridingEntity;
				ent3.health = packet.dataInt[0];
				ent3.jrem = packet.dataInt[1];
			}
			break;
		case 17:
			PlayerBaseAetherExpansion ent2 = (PlayerBaseAetherExpansion)PlayerAPI.getPlayerBase((EntityPlayerSP)player, PlayerBaseAetherExpansion.class);
			ent2.fly = packet.dataInt[0];
			break;
		case 18:
			Achievement ent1 = (Achievement)StatList.func_27361_a(packet.dataInt[0]);
			if(ent1 == null || mc.statFileWriter.hasAchievementUnlocked(ent1)) {
				return;
			}

			Packet200Statistic moa1 = new Packet200Statistic();
			moa1.field_27052_a = ent1.statId;
			moa1.field_27051_b = 1;
			mc.sndManager.playSoundFX("aether.sound.other.achievement.achievementGen", 1.0F, 1.0F);
			moa1.processPacket(((EntityClientPlayerMP)player).sendQueue);
			break;
		case 19:
			Entity ent = getEntityByID(packet.dataInt[0]);
			if(ent == null || !(ent instanceof EntityOrangeMoa)) {
				return;
			}

			EntityOrangeMoa moa = (EntityOrangeMoa)ent;
			boolean saddled = intToBool(packet.dataInt[1]);
			boolean baby = intToBool(packet.dataInt[2]);
			moa.setSaddled(saddled);
			moa.setBaby(baby);
			moa.setArmor(packet.dataInt[3]);
			moa.setUpgrades(packet.dataInt[4]);
			moa.setUpgradeIncrease(packet.dataInt[5]);
			moa.setMaxJumps(packet.dataInt[6]);
			moa.setFireball(intToBool(packet.dataInt[7]));
			moa.setShoot(intToBool(packet.dataInt[8]));
		}

	}

	public static boolean intToBool(int i) {
		return i == 1;
	}

	public static Entity getEntityByID(int i) {
		return (Entity)(i == mc.thePlayer.entityId ? mc.thePlayer : ((WorldClient)mc.theWorld).func_709_b(i));
	}

	public void KeyboardEvent(KeyBinding event) {
		EntityPlayerSP player = mc.thePlayer;
		if(player != null && player.isRiding() && event.keyCode == keyFireballMoa.keyCode) {
			if(player.worldObj.multiplayerWorld && player.ridingEntity instanceof EntityOrangeMoa) {
				ModLoaderMp.SendKey(this, 14);
			} else {
				if(player.ridingEntity instanceof EntityOrangeMoa) {
					EntityOrangeMoa moa = (EntityOrangeMoa)player.ridingEntity;
					if(moa.getFireball() && moa.getShoot() && mc.currentScreen == null && !mc.isGamePaused) {
						moa.setShoot(false);
						Vec3D vec3d = moa.getLookVec();
						double d = moa.posX + vec3d.xCoord * 2.5D;
						double d1 = moa.posY + 1.65D + vec3d.yCoord * 1.5D;
						double d2 = moa.posZ + vec3d.zCoord * 2.5D;
						EntityAetherFireBall entityinfernoball = new EntityAetherFireBall(player.worldObj, d, d1, d2, player);
						player.worldObj.entityJoinedWorld(entityinfernoball);
						if(vec3d != null) {
							entityinfernoball.smotionX = vec3d.xCoord * 2.5D;
							entityinfernoball.smotionY = vec3d.yCoord * 2.5D;
							entityinfernoball.smotionZ = vec3d.zCoord * 2.5D;
						}

						player.worldObj.playSoundAtEntity(moa, "mob.ghast.fireball", 1.0F, 1.0F / (player.worldObj.rand.nextFloat() * 0.4F + 0.8F));
					}
				}

			}
		}
	}

	public void AddRenderer(Map map) {
		map.put(EntityExplosiveUnholyArrow.class, new RenderExplosiveUnholyArrow());
		map.put(EntityLightningUnholyArrow.class, new RenderLightningUnholyArrow());
		map.put(EntityUnholyArrow.class, new RenderUnholyArrow());
		map.put(EntityUnholySword.class, new RenderUnholySword());
		map.put(EntityOrangeMoa.class, new RenderOrangeMoa(new ModelMoa(), 1.0F));
	}

	public GuiScreen HandleGUI(int i) {
		return (GuiScreen)(i == advancedIncubatorGuiID ? new GuiAdvancedIncubator(mc.thePlayer.inventory, new TileEntityAdvancedIncubator()) : (i == loreBookshelfGuiID ? new GuiLoreBookshelf(mc.thePlayer.inventory, new TileEntityLoreBookshelf()) : null));
	}

	static {
		armorMap.put(Integer.valueOf(-1), "None");
		armorMap.put(Integer.valueOf(0), "Gold");
		armorMap.put(Integer.valueOf(1), "Iron");
		armorMap.put(Integer.valueOf(2), "Diamond");
		armorMap.put(Integer.valueOf(3), "Zanite");
		armorMap.put(Integer.valueOf(4), "Gravitite");

		try {
			(config = new Configuration(new File("./config/Aether Expansion.cfg"))).load();
		} catch (Exception var1) {
			System.out.println("[Aether Expansion] Error while trying to access configuration!");
			throw new RuntimeException(var1);
		}

		isAerFistEnabled = Boolean.parseBoolean(config.getOrCreateBooleanProperty("Is AerFist Enabled WIP", 0, false).value);
		moreWoolInt = Boolean.parseBoolean(config.getOrCreateBooleanProperty("More Wool Integration", 0, true).value);
		baseCapeCrafting = Boolean.parseBoolean(config.getOrCreateBooleanProperty("Should more wools add recipes to existing capes from the Aether", 0, true).value);
		moreCapeCrafting = Boolean.parseBoolean(config.getOrCreateBooleanProperty("Should more wools add recipes to existing capes from this mod", 0, true).value);
		moreCapes = Boolean.parseBoolean(config.getOrCreateBooleanProperty("Should more capes be added made from more wool mod", 0, true).value);
		dropAccessories = Boolean.parseBoolean(config.getOrCreateBooleanProperty("Should Aether Accessories drop on death", 0, true).value);
		forceHal = Boolean.parseBoolean(config.getOrCreateBooleanProperty("Should the Halloween event always be enabled", 0, false).value);
		changeDungeonLootAmount = Boolean.parseBoolean(config.getOrCreateBooleanProperty("Should Aether Expansion increase the amount of loot in aether dungeons", 0, true).value);
		idMineFist = Integer.valueOf(config.getOrCreateIntProperty("Fist of minediver ID", 2, 1567).value).intValue();
		idJebHammer = Integer.valueOf(config.getOrCreateIntProperty("Jeb Hammer ID", 2, 1569).value).intValue();
		idAerShield = Integer.valueOf(config.getOrCreateIntProperty("Aer Shield ID", 2, 1570).value).intValue();
		idAerCape = Integer.valueOf(config.getOrCreateIntProperty("Aer Cape ID", 2, 1571).value).intValue();
		idFlamingGem = Integer.valueOf(config.getOrCreateIntProperty("Flaming Gem ID", 2, 1572).value).intValue();
		idHealingMatrix = Integer.valueOf(config.getOrCreateIntProperty("Healing Matrix ID", 2, 1573).value).intValue();
		idPhoenixSword = Integer.valueOf(config.getOrCreateIntProperty("Phoenix Sword ID", 2, 1574).value).intValue();
		idPhoenixPickaxe = Integer.valueOf(config.getOrCreateIntProperty("Phoenix Pickaxe ID", 2, 1575).value).intValue();
		idPhoenixAxe = Integer.valueOf(config.getOrCreateIntProperty("Phoenix Axe ID", 2, 1576).value).intValue();
		idPhoenixShovel = Integer.valueOf(config.getOrCreateIntProperty("Phoenix Shovel ID", 2, 1577).value).intValue();
		idPhoenixPaxel = Integer.valueOf(config.getOrCreateIntProperty("Phoenix Paxel ID", 2, 1578).value).intValue();
		idStrongHealStaff = Integer.valueOf(config.getOrCreateIntProperty("Strong Healing Staff ID", 2, 1579).value).intValue();
		idWeakHealStaff = Integer.valueOf(config.getOrCreateIntProperty("Weak Healing Staff ID", 2, 1580).value).intValue();
		idSpeedRing = Integer.valueOf(config.getOrCreateIntProperty("Speed Ring ID", 2, 1581).value).intValue();
		idSentryShield = Integer.valueOf(config.getOrCreateIntProperty("Sentry Shield ID", 2, 1582).value).intValue();
		idLuckyPendant = Integer.valueOf(config.getOrCreateIntProperty("Lucky Pendant ID", 2, 1583).value).intValue();
		idValkyrieRing = Integer.valueOf(config.getOrCreateIntProperty("Valkyrie Ring ID", 2, 1584).value).intValue();
		idJebShield = Integer.valueOf(config.getOrCreateIntProperty("Jeb Shield ID", 2, 1585).value).intValue();
		idFireBall = Integer.valueOf(config.getOrCreateIntProperty("FireBall Entity ID", 0, 58).value).intValue();
		idEntityUnholySword = Integer.valueOf(config.getOrCreateIntProperty("UnholySword Entity ID", 0, 75).value).intValue();
		idEntityUnholyBow = Integer.valueOf(config.getOrCreateIntProperty("UnholyBow Entity ID", 0, 76).value).intValue();
		idEntityExplosiveUnholyBow = Integer.valueOf(config.getOrCreateIntProperty("UnholyBow Explosive Entity ID", 0, 77).value).intValue();
		idEntityLightningUnholyBow = Integer.valueOf(config.getOrCreateIntProperty("UnholyBow Lightning Entity ID", 0, 78).value).intValue();
		idEntityOrangeMoa = Integer.valueOf(config.getOrCreateIntProperty("Orange Moa Entity ID", 0, 79).value).intValue();
		idEntityMoaStaff = Integer.valueOf(config.getOrCreateIntProperty("Moa Staff Entity ID", 0, 59).value).intValue();
		idCommonHalBag = Integer.valueOf(config.getOrCreateIntProperty("Common Halloween Bag ID", 2, 1594).value).intValue();
		idRareHalBag = Integer.valueOf(config.getOrCreateIntProperty("Rare Halloween Bag ID", 2, 1595).value).intValue();
		idLegendaryHalBag = Integer.valueOf(config.getOrCreateIntProperty("Legendary Halloween Bag ID", 2, 1596).value).intValue();
		idVileEssence = Integer.valueOf(config.getOrCreateIntProperty("Vile Essence ID", 2, 1597).value).intValue();
		idVileSword = Integer.valueOf(config.getOrCreateIntProperty("Vile Sword ID", 2, 1598).value).intValue();
		idUnholySword = Integer.valueOf(config.getOrCreateIntProperty("Unholy Sword ID", 2, 1599).value).intValue();
		idUnholyBow = Integer.valueOf(config.getOrCreateIntProperty("Unholy Bow ID", 2, 1600).value).intValue();
		idCandy = Integer.valueOf(config.getOrCreateIntProperty("Candy ID", 2, 1601).value).intValue();
		idHalloweenCape = Integer.valueOf(config.getOrCreateIntProperty("Halloween Cape ID", 2, 1602).value).intValue();
		idUnholyArrow = Integer.valueOf(config.getOrCreateIntProperty("Unholy Arrow ID", 2, 1603).value).intValue();
		idBlueMoaStaff = Integer.valueOf(config.getOrCreateIntProperty("Blue Moa Staff ID", 2, 1604).value).intValue();
		idWhiteMoaStaff = Integer.valueOf(config.getOrCreateIntProperty("White Moa Staff ID", 2, 1605).value).intValue();
		idBlackMoaStaff = Integer.valueOf(config.getOrCreateIntProperty("Black Moa Staff ID", 2, 1606).value).intValue();
		idOrangeMoaEgg = Integer.valueOf(config.getOrCreateIntProperty("Orange Moa Egg ID", 2, 1607).value).intValue();
		idVoidUpgrade = Integer.valueOf(config.getOrCreateIntProperty("Void Tomato ID", 2, 1608).value).intValue();
		idGoldenBrew = Integer.valueOf(config.getOrCreateIntProperty("Golden Brew ID", 2, 1609).value).intValue();
		idGoldenElixir = Integer.valueOf(config.getOrCreateIntProperty("Golden Elixir ID", 2, 1610).value).intValue();
		idMoaArmor = Integer.valueOf(config.getOrCreateIntProperty("Moa Armor ID", 2, 1611).value).intValue();
		idResurrectionPendant = Integer.valueOf(config.getOrCreateIntProperty("Resurrection Pendant ID", 2, 1612).value).intValue();
		idAerFist = Integer.valueOf(config.getOrCreateIntProperty("Aer Fist ID", 2, 1568).value).intValue();
		idChainGloves = Integer.valueOf(config.getOrCreateIntProperty("Chain Gloves ID", 2, 1586).value).intValue();
		idPinkCape = Integer.valueOf(config.getOrCreateIntProperty("Pink Cape ID", 2, 1587).value).intValue();
		idPurpleCape = Integer.valueOf(config.getOrCreateIntProperty("Purple Cape ID", 2, 1588).value).intValue();
		idOrangeCape = Integer.valueOf(config.getOrCreateIntProperty("Orange Cape ID", 2, 1589).value).intValue();
		idBrownCape = Integer.valueOf(config.getOrCreateIntProperty("Brown Cape ID", 2, 1590).value).intValue();
		idTurquoiseCape = Integer.valueOf(config.getOrCreateIntProperty("Turquoise Cape ID", 2, 1591).value).intValue();
		idLimeCape = Integer.valueOf(config.getOrCreateIntProperty("Lime Cape ID", 2, 1592).value).intValue();
		idBlackCape = Integer.valueOf(config.getOrCreateIntProperty("Black Cape ID", 2, 1593).value).intValue();
		idAdvancedIncubator = Integer.valueOf(config.getOrCreateIntProperty("Advanced Incubator ID", 1, 100).value).intValue();
		idVoidWood = Integer.valueOf(config.getOrCreateIntProperty("Void Wood ID", 1, 101).value).intValue();
		idVoidLeaves = Integer.valueOf(config.getOrCreateIntProperty("Void Leaves ID", 1, 102).value).intValue();
		idLoreBookshelf = Integer.valueOf(config.getOrCreateIntProperty("Bookshelf of Lore ID", 1, 103).value).intValue();
		weakHealAmount = Integer.valueOf(config.getOrCreateIntProperty("Heal amount for weak heal staff", 0, 6).value).intValue();
		strongHealAmount = Integer.valueOf(config.getOrCreateIntProperty("Heal amount for strong heal staff", 0, 12).value).intValue();
		advancedIncubatorGuiID = Integer.valueOf(config.getOrCreateIntProperty("Advanced Incubator Gui ID", 0, 85).value).intValue();
		loreBookshelfGuiID = Integer.valueOf(config.getOrCreateIntProperty("Bookshelf of Lore Gui ID", 0, 86).value).intValue();
		if(config != null) {
			config.save();
		}

		enchantments = new ArrayList();
	}
}
