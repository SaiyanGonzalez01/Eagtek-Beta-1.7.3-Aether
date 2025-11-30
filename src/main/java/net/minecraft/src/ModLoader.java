package net.minecraft.src;

import net.PeytonPlayz585.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import java.util.Map.Entry;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.PeytonPlayz585.awt.image.ImageIO;
import net.minecraft.client.Minecraft;
import net.PeytonPlayz585.input.Keyboard;

public final class ModLoader {
	private static final List<TextureFX> animList = new LinkedList();
	private static final Map<Integer, BaseMod> blockModels = new HashMap();
	private static final Map<Integer, Boolean> blockSpecialInv = new HashMap();
	private static final File cfgdir = new File(Minecraft.getMinecraftDir(), "/config/");
	private static final File cfgfile = new File(cfgdir, "ModLoader.cfg");
	private static Map<String, Class<? extends Entity>> classMap = null;
	private static long clock = 0L;
	public static final boolean DEBUG = false;
	
	private static boolean hasInit = false;
	private static int highestEntityId = 3000;
	private static final Map<BaseMod, Boolean> inGameHooks = new HashMap();
	private static final Map<BaseMod, Boolean> inGUIHooks = new HashMap();
	private static Minecraft instance = null;
	private static int itemSpriteIndex = 0;
	private static int itemSpritesLeft = 0;
	public static final Map<BaseMod, Map<KeyBinding, boolean[]>> keyList = new HashMap();
	private static final File logfile = new File(Minecraft.getMinecraftDir(), "ModLoader.txt");
	private static final GhettoLog logger = new GhettoLog();
	private static final File modDir = new File(Minecraft.getMinecraftDir(), "/mods/");
	private static final LinkedList<BaseMod> modList = new LinkedList();
	private static int nextBlockModelID = 1000;
	private static final Map<Integer, Map<String, Integer>> overrides = new HashMap();
	public static final Properties props = new Properties();
	private static BiomeGenBase[] standardBiomes;
	private static int terrainSpriteIndex = 0;
	private static int terrainSpritesLeft = 0;
	private static String texPack = null;
	private static boolean texturesAdded = false;
	private static final boolean[] usedItemSprites = new boolean[256];
	private static final boolean[] usedTerrainSprites = new boolean[256];
	public static final String VERSION = "ModLoader Beta 1.7.3";

	public static void AddAchievementDesc(Achievement achievement, String name, String description) {
		if(achievement.statName.contains(".")) {
			String[] e = achievement.statName.split("\\.");
			if(e.length == 2) {
				String key = e[1];
				AddLocalization("achievement." + key, name);
				AddLocalization("achievement." + key + ".desc", description);
				
				achievement.statName = StringTranslate.getInstance().translateKey("achievement." + key);
				achievement.achievementDescription = StringTranslate.getInstance().translateKey("achievement." + key + ".desc");
			} else {
				achievement.statName = name;
				achievement.achievementDescription = description;
			}
		} else {
			achievement.statName = name;
			achievement.achievementDescription = description;
		}
	}

	public static int AddAllFuel(int id) {
		logger.finest("Finding fuel for " + id);
		int result = 0;

		for(Iterator iter = modList.iterator(); iter.hasNext() && result == 0; result = ((BaseMod)iter.next()).AddFuel(id)) {
		}

		if(result != 0) {
			logger.finest("Returned " + result);
		}

		return result;
	}

	public static void AddAllRenderers(Map<Class<? extends Entity>, Render> o) {
		if(!hasInit) {
			init();
			logger.fine("Initialized");
		}

		Iterator var2 = modList.iterator();

		while(var2.hasNext()) {
			BaseMod mod = (BaseMod)var2.next();
			mod.AddRenderer(o);
		}

	}

	public static void addAnimation(TextureFX anim) {
		logger.finest("Adding animation " + anim.toString());
		Iterator var2 = animList.iterator();

		while(var2.hasNext()) {
			TextureFX oldAnim = (TextureFX)var2.next();
			if(oldAnim.tileImage == anim.tileImage && oldAnim.iconIndex == anim.iconIndex) {
				animList.remove(anim);
				break;
			}
		}

		animList.add(anim);
	}

	public static int AddArmor(String armor) {
			
			List existingArmorList = Arrays.asList(RenderPlayer.armorFilenamePrefix);
			ArrayList combinedList = new ArrayList();
			combinedList.addAll(existingArmorList);
			if(!combinedList.contains(armor)) {
				combinedList.add(armor);
			}

			int index = combinedList.indexOf(armor);
			RenderPlayer.armorFilenamePrefix = (String[]) combinedList.toArray(new String[0]);
			return index;
	
	}

	public static void AddLocalization(String key, String value) {
		Properties props = StringTranslate.getInstance().translateTable;
		props.put(key, value);
	}

	private static void addMod(BaseMod mod) {
		modList.add(mod);
		logger.fine("Mod Loaded: \"" + mod.toString());
		System.out.println("Mod Loaded: " + mod.toString());
	}

	public static void AddName(Object instance, String name) {
		String tag = null;
		Exception e3;
		if(instance instanceof Item) {
			Item e = (Item)instance;
			if(e.getItemName() != null) {
				tag = e.getItemName() + ".name";
			}
		} else if(instance instanceof Block) {
			Block e1 = (Block)instance;
			if(e1.getBlockName() != null) {
				tag = e1.getBlockName() + ".name";
			}
		} else if(instance instanceof ItemStack) {
			ItemStack e2 = (ItemStack)instance;
			if(e2.getItemName() != null) {
				tag = e2.getItemName() + ".name";
			}
		} else {
			e3 = new Exception(instance.getClass().getName() + " cannot have name attached to it!");
			logger.throwing("ModLoader", "AddName", e3);
			ThrowException(e3);
		}

		if(tag != null) {
			AddLocalization(tag, name);
		} else {
			e3 = new Exception(instance + " is missing name tag!");
			logger.throwing("ModLoader", "AddName", e3);
			ThrowException(e3);
		}

	}

	public static int addOverride(String fileToOverride, String fileToAdd) {
		try {
			int e = getUniqueSpriteIndex(fileToOverride);
			addOverride(fileToOverride, fileToAdd, e);
			return e;
		} catch (Throwable var3) {
			logger.throwing("ModLoader", "addOverride", var3);
			ThrowException(var3);
			throw new RuntimeException(var3);
		}
	}

	public static void addOverride(String path, String overlayPath, int index) {
		boolean dst = true;
		boolean left = false;
		byte dst1;
		int left1;
		if(path.equals("/terrain.png")) {
			dst1 = 0;
			left1 = terrainSpritesLeft;
		} else {
			if(!path.equals("/gui/items.png")) {
				return;
			}

			dst1 = 1;
			left1 = itemSpritesLeft;
		}

		System.out.println("Overriding " + path + " with " + overlayPath + " @ " + index + ". " + left1 + " left.");
		logger.finer("addOverride(" + path + "," + overlayPath + "," + index + "). " + left1 + " left.");
		Map<String, Integer> overlays = overrides.get(Integer.valueOf(dst1));
		if(overlays == null) {
			overlays = new HashMap();
			overrides.put(Integer.valueOf(dst1), overlays);
		}

		overlays.put(overlayPath, Integer.valueOf(index));
	}

	public static void AddRecipe(ItemStack output, Object... params) {
		CraftingManager.getInstance().addRecipe(output, params);
	}

	public static void AddShapelessRecipe(ItemStack output, Object... params) {
		CraftingManager.getInstance().addShapelessRecipe(output, params);
	}

	public static void AddSmelting(int input, ItemStack output) {
		FurnaceRecipes.smelting().addSmelting(input, output);
	}

	public static void AddSpawn(Class<? extends EntityLiving> entityClass, int weightedProb, EnumCreatureType spawnList) {
		AddSpawn((Class)entityClass, weightedProb, spawnList, (BiomeGenBase[])null);
	}

	public static void AddSpawn(Class<? extends EntityLiving> entityClass, int weightedProb, EnumCreatureType spawnList, BiomeGenBase... biomes) {
		if(entityClass == null) {
			throw new IllegalArgumentException("entityClass cannot be null");
		} else if(spawnList == null) {
			throw new IllegalArgumentException("spawnList cannot be null");
		} else {
			if(biomes == null) {
				biomes = standardBiomes;
			}

			for(int i = 0; i < biomes.length; ++i) {
				List list = biomes[i].getSpawnableList(spawnList);
				if(list != null) {
					boolean exists = false;
					Iterator var8 = list.iterator();

					while(var8.hasNext()) {
						SpawnListEntry entry = (SpawnListEntry)var8.next();
						if(entry.entityClass == entityClass) {
							entry.spawnRarityRate = weightedProb;
							exists = true;
							break;
						}
					}

					if(!exists) {
						list.add(new SpawnListEntry(entityClass, weightedProb));
					}
				}
			}

		}
	}

	public static void AddSpawn(String entityName, int weightedProb, EnumCreatureType spawnList) {
		AddSpawn((String)entityName, weightedProb, spawnList, (BiomeGenBase[])null);
	}

	public static void AddSpawn(String entityName, int weightedProb, EnumCreatureType spawnList, BiomeGenBase... biomes) {
		Class entityClass = (Class)classMap.get(entityName);
		if(entityClass != null && EntityLiving.class.isAssignableFrom(entityClass)) {
			AddSpawn(entityClass, weightedProb, spawnList, biomes);
		}

	}

	public static boolean DispenseEntity(World world, double x, double y, double z, int xVel, int zVel, ItemStack item) {
		boolean result = false;

		for(Iterator iter = modList.iterator(); iter.hasNext() && !result; result = ((BaseMod)iter.next()).DispenseEntity(world, x, y, z, xVel, zVel, item)) {
		}

		return result;
	}

	public static List<BaseMod> getLoadedMods() {
		return Collections.unmodifiableList(modList);
	}

	public static GhettoLog getLogger() {
		return logger;
	}

	public static Minecraft getMinecraftInstance() {
		return instance;
	}

	public static int getUniqueBlockModelID(BaseMod mod, boolean full3DItem) {
		int id = nextBlockModelID++;
		blockModels.put(Integer.valueOf(id), mod);
		blockSpecialInv.put(Integer.valueOf(id), Boolean.valueOf(full3DItem));
		return id;
	}

	public static int getUniqueEntityId() {
		return highestEntityId++;
	}

	private static int getUniqueItemSpriteIndex() {
		while(itemSpriteIndex < usedItemSprites.length) {
			if(!usedItemSprites[itemSpriteIndex]) {
				usedItemSprites[itemSpriteIndex] = true;
				--itemSpritesLeft;
				return itemSpriteIndex++;
			}

			++itemSpriteIndex;
		}

		Exception e = new Exception("No more empty item sprite indices left!");
		logger.throwing("ModLoader", "getUniqueItemSpriteIndex", e);
		ThrowException(e);
		return 0;
	}

	public static int getUniqueSpriteIndex(String path) {
		if(path.equals("/gui/items.png")) {
			return getUniqueItemSpriteIndex();
		} else if(path.equals("/terrain.png")) {
			return getUniqueTerrainSpriteIndex();
		} else {
			Exception e = new Exception("No registry for this texture: " + path);
			logger.throwing("ModLoader", "getUniqueItemSpriteIndex", e);
			ThrowException(e);
			return 0;
		}
	}

	private static int getUniqueTerrainSpriteIndex() {
		while(terrainSpriteIndex < usedTerrainSprites.length) {
			if(!usedTerrainSprites[terrainSpriteIndex]) {
				usedTerrainSprites[terrainSpriteIndex] = true;
				--terrainSpritesLeft;
				return terrainSpriteIndex++;
			}

			++terrainSpriteIndex;
		}

		Exception e = new Exception("No more empty terrain sprite indices left!");
		logger.throwing("ModLoader", "getUniqueItemSpriteIndex", e);
		ThrowException(e);
		return 0;
	}

	private static void init() {
		hasInit = true;
		String usedItemSpritesString = "1111111111111111111111111111111111111101111111011111111111111001111111111111111111111111111011111111100110000011111110000000001111111001100000110000000100000011000000010000001100000000000000110000000000000000000000000000000000000000000000001100000000000000";
		String usedTerrainSpritesString = "1111111111111111111111111111110111111111111111111111110111111111111111111111000111111011111111111111001111111110111111111111100011111111000010001111011110000000111111000000000011111100000000001111000000000111111000000000001101000000000001111111111111000011";

		for(int e = 0; e < 256; ++e) {
			usedItemSprites[e] = usedItemSpritesString.charAt(e) == 49;
			if(!usedItemSprites[e]) {
				++itemSpritesLeft;
			}

			usedTerrainSprites[e] = usedTerrainSpritesString.charAt(e) == 49;
			if(!usedTerrainSprites[e]) {
				++terrainSpritesLeft;
			}
		}

		instance = Minecraft.getMinecraft();
		instance.entityRenderer = new EntityRendererProxy(instance);
		standardBiomes = BiomeGenBase.biomeLookupTable;

		try {
			loadConfig();
			System.out.println("cfg load");
			
			if(props.containsKey("grassFix")) {
				RenderBlocks.cfgGrassFix = Boolean.parseBoolean(props.getProperty("grassFix"));
			}
			System.out.println("grass fix");		

			logger.fine("ModLoader Beta 1.7.3 Initializing...");
			System.out.println("ModLoader Beta 1.7.3 Initializing...");

			modDir.mkdirs();
			System.out.println("mod dir");
			
			readFromClassPath();
			System.out.println("read mods");		
			
			System.out.println("Done.");
			props.setProperty("grassFix", Boolean.toString(RenderBlocks.cfgGrassFix));
			Iterator var18 = modList.iterator();

			while(var18.hasNext()) {
				BaseMod var17 = (BaseMod)var18.next();
				var17.ModsLoaded();
				if(!props.containsKey(var17.getClass().getName())) {
					props.setProperty(var17.getClass().getName(), "on");
				}
			}

			instance.gameSettings.keyBindings = RegisterAllKeys(instance.gameSettings.keyBindings);
			instance.gameSettings.loadOptions();
			initStats();
			saveConfig();
		} catch (Throwable var9) {
			logger.throwing("ModLoader", "init", var9);
			ThrowException("ModLoader has failed to initialize.", var9);
			System.out.println(var9.getClass().getName());
			System.out.println(var9.getMessage());

			throw new RuntimeException(var9);
		}
	}

	private static void initStats() {
		int idHashSet;
		String id;
		for(idHashSet = 0; idHashSet < Block.blocksList.length; ++idHashSet) {
			if(!StatList.field_25169_C.containsKey(Integer.valueOf(16777216 + idHashSet)) && Block.blocksList[idHashSet] != null && Block.blocksList[idHashSet].getEnableStats()) {
				id = StringTranslate.getInstance().translateKeyFormat("stat.mineBlock", new Object[]{Block.blocksList[idHashSet].translateBlockName()});
				StatList.mineBlockStatArray[idHashSet] = (new StatCrafting(16777216 + idHashSet, id, idHashSet)).registerStat();
				StatList.field_25185_d.add(StatList.mineBlockStatArray[idHashSet]);
			}
		}

		for(idHashSet = 0; idHashSet < Item.itemsList.length; ++idHashSet) {
			if(!StatList.field_25169_C.containsKey(Integer.valueOf(16908288 + idHashSet)) && Item.itemsList[idHashSet] != null) {
				id = StringTranslate.getInstance().translateKeyFormat("stat.useItem", new Object[]{Item.itemsList[idHashSet].getStatName()});
				StatList.field_25172_A[idHashSet] = (new StatCrafting(16908288 + idHashSet, id, idHashSet)).registerStat();
				if(idHashSet >= Block.blocksList.length) {
					StatList.field_25186_c.add(StatList.field_25172_A[idHashSet]);
				}
			}

			if(!StatList.field_25169_C.containsKey(Integer.valueOf(16973824 + idHashSet)) && Item.itemsList[idHashSet] != null && Item.itemsList[idHashSet].isDamagable()) {
				id = StringTranslate.getInstance().translateKeyFormat("stat.breakItem", new Object[]{Item.itemsList[idHashSet].getStatName()});
				StatList.field_25170_B[idHashSet] = (new StatCrafting(16973824 + idHashSet, id, idHashSet)).registerStat();
			}
		}

		HashSet var4 = new HashSet();
		Iterator var2 = CraftingManager.getInstance().getRecipeList().iterator();

		Object var5;
		while(var2.hasNext()) {
			var5 = var2.next();
			var4.add(Integer.valueOf(((IRecipe)var5).getRecipeOutput().itemID));
		}

		var2 = FurnaceRecipes.smelting().getSmeltingList().values().iterator();

		while(var2.hasNext()) {
			var5 = var2.next();
			var4.add(Integer.valueOf(((ItemStack)var5).itemID));
		}

		var2 = var4.iterator();

		while(var2.hasNext()) {
			int var6 = ((Integer)var2.next()).intValue();
			if(!StatList.field_25169_C.containsKey(Integer.valueOf(16842752 + var6)) && Item.itemsList[var6] != null) {
				String str = StringTranslate.getInstance().translateKeyFormat("stat.craftItem", new Object[]{Item.itemsList[var6].getStatName()});
				StatList.field_25158_z[var6] = (new StatCrafting(16842752 + var6, str, var6)).registerStat();
			}
		}

	}

	public static boolean isGUIOpen(Class<? extends GuiScreen> gui) {
		Minecraft game = getMinecraftInstance();
		return gui == null ? game.currentScreen == null : (game.currentScreen == null && gui != null ? false : gui.isInstance(game.currentScreen));
	}

	public static boolean isModLoaded(String modname) {
		Class chk = null;

		try {
			chk = Class.forName(modname);
		} catch (ClassNotFoundException var4) {
			return false;
		}

		if(chk != null) {
			Iterator var3 = modList.iterator();

			while(var3.hasNext()) {
				BaseMod mod = (BaseMod)var3.next();
				if(chk.isInstance(mod)) {
					return true;
				}
			}
		}

		return false;
	}

	public static void loadConfig() throws IOException {
		/*cfgdir.mkdir();
		if(cfgfile.exists() || cfgfile.createNewFile()) {
			if(cfgfile.canRead()) {
				FileInputStream in = new FileInputStream(cfgfile);
				props.load(in);
				in.close();
			}

		}*/
	}

	public static BufferedImage loadImage(RenderEngine texCache, String path) throws Exception {
		TexturePackList pack = getMinecraftInstance().renderEngine.texturePack;
		InputStream input = pack.selectedTexturePack.getResourceAsStream(path);
		if(input == null) {
			throw new Exception("Image not found: " + path);
		} else {
			BufferedImage image = ImageIO.read(input);
			if(image == null) {
				throw new Exception("Image corrupted: " + path);
			} else {
				return image;
			}
		}
	}

	public static void OnItemPickup(EntityPlayer player, ItemStack item) {
		Iterator var3 = modList.iterator();

		while(var3.hasNext()) {
			BaseMod mod = (BaseMod)var3.next();
			mod.OnItemPickup(player, item);
		}

	}

	public static void OnTick(Minecraft game) {
		if(!hasInit) {
			init();
			logger.fine("Initialized");
		}

		if(texPack == null || game.gameSettings.skin != texPack) {
			texturesAdded = false;
			texPack = game.gameSettings.skin;
		}

		if(!texturesAdded && game.renderEngine != null) {
			RegisterAllTextureOverrides(game.renderEngine);
			texturesAdded = true;
		}

		long newclock = 0L;
		Iterator modSet;
		Entry modSet1;
		if(game.theWorld != null) {
			newclock = game.theWorld.getWorldTime();
			modSet = inGameHooks.entrySet().iterator();

			label93:
			while(true) {
				do {
					if(!modSet.hasNext()) {
						break label93;
					}

					modSet1 = (Entry)modSet.next();
				} while(clock == newclock && ((Boolean)modSet1.getValue()).booleanValue());

				if(!((BaseMod)modSet1.getKey()).OnTickInGame(game)) {
					modSet.remove();
				}
			}
		}

		if(game.currentScreen != null) {
			modSet = inGUIHooks.entrySet().iterator();

			label80:
			while(true) {
				do {
					if(!modSet.hasNext()) {
						break label80;
					}

					modSet1 = (Entry)modSet.next();
				} while(clock == newclock && ((Boolean)modSet1.getValue()).booleanValue() & game.theWorld != null);

				if(!((BaseMod)modSet1.getKey()).OnTickInGUI(game, game.currentScreen)) {
					modSet.remove();
				}
			}
		}

		if(clock != newclock) {
			Iterator modSet3 = keyList.entrySet().iterator();

			label66:
			while(modSet3.hasNext()) {
				Entry modSet2 = (Entry)modSet3.next();
				Iterator var6 = ((Map)modSet2.getValue()).entrySet().iterator();

				while(true) {
					Entry keySet;
					boolean state;
					boolean[] keyInfo;
					boolean oldState;
					do {
						do {
							if(!var6.hasNext()) {
								continue label66;
							}

							keySet = (Entry)var6.next();
							state = Keyboard.isKeyDown(((KeyBinding)keySet.getKey()).keyCode);
							keyInfo = (boolean[])keySet.getValue();
							oldState = keyInfo[1];
							keyInfo[1] = state;
						} while(!state);
					} while(oldState && !keyInfo[0]);

					((BaseMod)modSet2.getKey()).KeyboardEvent((KeyBinding)keySet.getKey());
				}
			}
		}

		clock = newclock;
	}

	public static void OpenGUI(EntityPlayer player, GuiScreen gui) {
		if(!hasInit) {
			init();
			logger.fine("Initialized");
		}

		Minecraft game = getMinecraftInstance();
		if(game.thePlayer == player) {
			if(gui != null) {
				game.displayGuiScreen(gui);
			}

		}
	}

	public static void PopulateChunk(IChunkProvider generator, int chunkX, int chunkZ, World world) {
		if(!hasInit) {
			init();
			logger.fine("Initialized");
		}

		Random rnd = new Random(world.getRandomSeed());
		long xSeed = rnd.nextLong() / 2L * 2L + 1L;
		long zSeed = rnd.nextLong() / 2L * 2L + 1L;
		rnd.setSeed((long)chunkX * xSeed + (long)chunkZ * zSeed ^ world.getRandomSeed());
		Iterator var10 = modList.iterator();

		while(var10.hasNext()) {
			BaseMod mod = (BaseMod)var10.next();
			if(generator.makeString().equals("RandomLevelSource")) {
				mod.GenerateSurface(world, rnd, chunkX << 4, chunkZ << 4);
			} else if(generator.makeString().equals("HellRandomLevelSource")) {
				mod.GenerateNether(world, rnd, chunkX << 4, chunkZ << 4);
			}
		}

	}

	private static void readFromClassPath()
	{
		System.out.println("start load mods");
	
		addMod(new mod_Reforged());
		addMod(new mod_Aether());
		addMod(new mod_AetherMp());
		addMod(new mod_Trivia());
		addMod(new mod_AetherAPI());
		//addMod(new mod_AetherExpansion());
		addMod(new mod_AetherModern());
		
//		DimensionEnd dim = new DimensionEnd();
//		/System.out.println("dim end");
//		dim.name = "The End";
	}

	public static KeyBinding[] RegisterAllKeys(KeyBinding[] w) {
		LinkedList combinedList = new LinkedList();
		combinedList.addAll(Arrays.asList(w));
		Iterator var3 = keyList.values().iterator();

		while(var3.hasNext()) {
			Map keyMap = (Map)var3.next();
			combinedList.addAll(keyMap.keySet());
		}

		return (KeyBinding[])combinedList.toArray(new KeyBinding[0]);
	}

	public static void RegisterAllTextureOverrides(RenderEngine texCache) {
		
		animList.clear();
		Minecraft game = getMinecraftInstance();
		Iterator var3 = modList.iterator();

		while(var3.hasNext()) {
			BaseMod overlay = (BaseMod)var3.next();
			overlay.RegisterAnimation(game);
		}

		var3 = animList.iterator();

		while(var3.hasNext()) {
			TextureFX overlay1 = (TextureFX)var3.next();
			texCache.registerTextureFX(overlay1);
		}

		var3 = overrides.entrySet().iterator();

		while(var3.hasNext()) {
			Entry overlay2 = (Entry)var3.next();
			Iterator var5 = ((Map)overlay2.getValue()).entrySet().iterator();

			while(var5.hasNext()) {
				Entry overlayEntry = (Entry)var5.next();
				String overlayPath = (String)overlayEntry.getKey();
				int index = ((Integer)overlayEntry.getValue()).intValue();
				int dst = ((Integer)overlay2.getKey()).intValue();

				try {
					BufferedImage e = loadImage(texCache, overlayPath);
					ModTextureStatic anim = new ModTextureStatic(index, dst, e);
					texCache.registerTextureFX(anim);
				} catch (Exception var11) {
					logger.throwing("ModLoader", "RegisterAllTextureOverrides", var11);
					ThrowException(var11);
					throw new RuntimeException(var11);
				}
			}
		}

	}

	public static void RegisterBlock(Block block) {
		RegisterBlock(block, (Class)null);
	}

	public static void RegisterBlock(Block block, Class<? extends ItemBlock> itemclass) {
		try {
			if(block == null) {
				throw new IllegalArgumentException("block parameter cannot be null.");
			}

			Session.registeredBlocksList.add(block);
			int id = block.blockID;
			ItemBlock item = null;
			if(itemclass != null) {
				item = (ItemBlock)itemclass.getMethod("init", int.class).invoke(null, Integer.valueOf(id - 256));
			} else {
				item = new ItemBlock(id - 256);
			}

			if(Block.blocksList[id] != null && Item.itemsList[id] == null) {
				Item.itemsList[id] = item;
			}
		} catch (IllegalArgumentException var5) {
			logger.throwing("ModLoader", "RegisterBlock", var5);
			ThrowException(var5);
		} catch (IllegalAccessException var6) {
			logger.throwing("ModLoader", "RegisterBlock", var6);
			ThrowException(var6);
		} catch (SecurityException var7) {
			logger.throwing("ModLoader", "RegisterBlock", var7);
			ThrowException(var7);
		} catch (InvocationTargetException var9) {
			logger.throwing("ModLoader", "RegisterBlock", var9);
			ThrowException(var9);
		} catch (NoSuchMethodException var10) {
			logger.throwing("ModLoader", "RegisterBlock", var10);
			ThrowException(var10);
		}

	}

	public static void RegisterEntityID(Class<? extends Entity> entityClass, String entityName, int id) {
		EntityList.addMapping(entityClass, entityName, id);
	}

	public static void RegisterKey(BaseMod mod, KeyBinding keyHandler, boolean allowRepeat) {
		Map<KeyBinding, boolean[]> keyMap = (Map)keyList.get(mod);
		if(keyMap == null) {
			keyMap = new HashMap();
		}

		((Map)keyMap).put(keyHandler, new boolean[]{allowRepeat, false});
		keyList.put(mod, keyMap);
	}

	public static void RegisterTileEntity(Class<? extends TileEntity> tileEntityClass, String id) {
		RegisterTileEntity(tileEntityClass, id, (TileEntitySpecialRenderer)null);
	}

	public static void RegisterTileEntity(Class<? extends TileEntity> tileEntityClass, String id, TileEntitySpecialRenderer renderer) {
		TileEntity.addMapping(tileEntityClass, id);
		if(renderer != null) {
			TileEntityRenderer e = TileEntityRenderer.instance;
			e.specialRendererMap.put(tileEntityClass, renderer);
			renderer.setTileEntityRenderer(e);
		}
	}

	public static void RemoveSpawn(Class<? extends EntityLiving> entityClass, EnumCreatureType spawnList) {
		RemoveSpawn((Class)entityClass, spawnList, (BiomeGenBase[])null);
	}

	public static void RemoveSpawn(Class<? extends EntityLiving> entityClass, EnumCreatureType spawnList, BiomeGenBase... biomes) {
		if(entityClass == null) {
			throw new IllegalArgumentException("entityClass cannot be null");
		} else if(spawnList == null) {
			throw new IllegalArgumentException("spawnList cannot be null");
		} else {
			if(biomes == null) {
				biomes = standardBiomes;
			}

			for(int i = 0; i < biomes.length; ++i) {
				List list = biomes[i].getSpawnableList(spawnList);
				if(list != null) {
					Iterator iter = list.iterator();

					while(iter.hasNext()) {
						SpawnListEntry entry = (SpawnListEntry)iter.next();
						if(entry.entityClass == entityClass) {
							iter.remove();
						}
					}
				}
			}

		}
	}

	public static void RemoveSpawn(String entityName, EnumCreatureType spawnList) {
		RemoveSpawn((String)entityName, spawnList, (BiomeGenBase[])null);
	}

	public static void RemoveSpawn(String entityName, EnumCreatureType spawnList, BiomeGenBase... biomes) {
		Class entityClass = (Class) EntityList.stringToClassMapping.get(entityName);
		if(entityClass != null && EntityLiving.class.isAssignableFrom(entityClass)) {
			RemoveSpawn(entityClass, spawnList, biomes);
		}

	}

	public static boolean RenderBlockIsItemFull3D(int modelID) {
		return !blockSpecialInv.containsKey(Integer.valueOf(modelID)) ? modelID == 16 : ((Boolean)blockSpecialInv.get(Integer.valueOf(modelID))).booleanValue();
	}

	public static void RenderInvBlock(RenderBlocks renderer, Block block, int metadata, int modelID) {
		BaseMod mod = (BaseMod)blockModels.get(Integer.valueOf(modelID));
		if(mod != null) {
			mod.RenderInvBlock(renderer, block, metadata, modelID);
		}
	}

	public static boolean RenderWorldBlock(RenderBlocks renderer, IBlockAccess world, int x, int y, int z, Block block, int modelID) {
		BaseMod mod = (BaseMod)blockModels.get(Integer.valueOf(modelID));
		return mod == null ? false : mod.RenderWorldBlock(renderer, world, x, y, z, block, modelID);
	}

	public static void saveConfig() throws IOException {
		/*cfgdir.mkdir();
		if(cfgfile.exists() || cfgfile.createNewFile()) {
			if(cfgfile.canWrite()) {
				FileOutputStream out = new FileOutputStream(cfgfile);
				props.store(out, "ModLoader Config");
				out.close();
			}

		}*/
	}

	public static void SetInGameHook(BaseMod mod, boolean enable, boolean useClock) {
		if(enable) {
			inGameHooks.put(mod, Boolean.valueOf(useClock));
		} else {
			inGameHooks.remove(mod);
		}

	}

	public static void SetInGUIHook(BaseMod mod, boolean enable, boolean useClock) {
		if(enable) {
			inGUIHooks.put(mod, Boolean.valueOf(useClock));
		} else {
			inGUIHooks.remove(mod);
		}

	}

	private static void setupProperties(BaseMod mod) throws IllegalArgumentException, IllegalAccessException, IOException, SecurityException, NoSuchFieldException {
/*		Properties modprops = new Properties();
		File modcfgfile = new File(cfgdir, mod.getName() + ".cfg");
		if(modcfgfile.exists() && modcfgfile.canRead()) {
			modprops.load(new FileInputStream(modcfgfile));
		}

		StringBuilder helptext = new StringBuilder();
		Field[] var7 = mod.getFields();
		int var6 = var7.length;

		for(int var5 = 0; var5 < var6; ++var5) {
			Field field = var7[var5];
			if((field.getModifiers() & 8) != 0 && field.isAnnotationPresent(MLProp.class)) {
				Class type = field.getType();
				MLProp annotation = (MLProp)field.getAnnotation(MLProp.class);
				String key = annotation.name().length() == 0 ? field.getName() : annotation.name();
				Object currentvalue = field.get((Object)null);
				StringBuilder range = new StringBuilder();
				if(annotation.min() != -Double.POSITIVE_INFINITY) {
					range.append(String.format(",>=%.1f", new Object[]{Double.valueOf(annotation.min())}));
				}

				if(annotation.max() != Double.POSITIVE_INFINITY) {
					range.append(String.format(",<=%.1f", new Object[]{Double.valueOf(annotation.max())}));
				}

				StringBuilder info = new StringBuilder();
				if(annotation.info().length() > 0) {
					info.append(" -- ");
					info.append(annotation.info());
				}

				helptext.append(String.format("%s (%s:%s%s)%s\n", new Object[]{key, type.getName(), currentvalue, range, info}));
				if(modprops.containsKey(key)) {
					String strvalue = modprops.getProperty(key);
					Object value = null;
					if(type.isAssignableFrom(String.class)) {
						value = strvalue;
					} else if(type.isAssignableFrom(Integer.TYPE)) {
						value = Integer.valueOf(Integer.parseInt(strvalue));
					} else if(type.isAssignableFrom(Short.TYPE)) {
						value = Short.valueOf(Short.parseShort(strvalue));
					} else if(type.isAssignableFrom(Byte.TYPE)) {
						value = Byte.valueOf(Byte.parseByte(strvalue));
					} else if(type.isAssignableFrom(Boolean.TYPE)) {
						value = Boolean.valueOf(Boolean.parseBoolean(strvalue));
					} else if(type.isAssignableFrom(Float.TYPE)) {
						value = Float.valueOf(Float.parseFloat(strvalue));
					} else if(type.isAssignableFrom(Double.TYPE)) {
						value = Double.valueOf(Double.parseDouble(strvalue));
					}

					if(value != null) {
						if(value instanceof Number) {
							double num = ((Number)value).doubleValue();
							if(annotation.min() != -Double.POSITIVE_INFINITY && num < annotation.min() || annotation.max() != Double.POSITIVE_INFINITY && num > annotation.max()) {
								continue;
							}
						}

						logger.finer(key + " set to " + value);
						if(!value.equals(currentvalue)) {
							field.set((Object)null, value);
						}
					}
				} else {
					logger.finer(key + " not in config, using default: " + currentvalue);
					modprops.setProperty(key, currentvalue.toString());
				}
			}
		}

		if(!modprops.isEmpty() && (modcfgfile.exists() || modcfgfile.createNewFile()) && modcfgfile.canWrite()) {
			modprops.store(new FileOutputStream(modcfgfile), helptext.toString());
		}*/
	}

	public static void TakenFromCrafting(EntityPlayer player, ItemStack item) {
		Iterator var3 = modList.iterator();

		while(var3.hasNext()) {
			BaseMod mod = (BaseMod)var3.next();
			mod.TakenFromCrafting(player, item);
		}

	}

	public static void TakenFromFurnace(EntityPlayer player, ItemStack item) {
		Iterator var3 = modList.iterator();

		while(var3.hasNext()) {
			BaseMod mod = (BaseMod)var3.next();
			mod.TakenFromFurnace(player, item);
		}

	}

	public static void ThrowException(String message, Throwable e) {
		Minecraft game = getMinecraftInstance();
		if(game != null) {
			game.displayUnexpectedThrowable(new UnexpectedThrowable(message, e));
		} else {
			throw new RuntimeException(e);
		}
	}

	private static void ThrowException(Throwable e) {
		ThrowException("Exception occured in ModLoader", e);
	}
}
