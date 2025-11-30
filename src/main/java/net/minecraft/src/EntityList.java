package net.minecraft.src;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class EntityList {
	public static HashMap<String, Class<? extends Entity>> stringToClassMapping = new HashMap<>();
	public static HashMap<Class<? extends Entity>, String> classToStringMapping = new HashMap<>();
	public static HashMap<Integer, Class<? extends Entity>> IDtoClassMapping = new HashMap<>();
	public static HashMap<Class<? extends Entity>, Integer> classToIDMapping = new HashMap<>();

	public static ArrayList<EntryMob> arr = new ArrayList<>();
	
	public static void addMapping(Class<? extends Entity> var0, String var1, int var2) {
		arr.add(new EntryMob(var0, var2));
		stringToClassMapping.put(var1, var0);
		classToStringMapping.put(var0, var1);
		IDtoClassMapping.put(Integer.valueOf(var2), var0);
		classToIDMapping.put(var0, Integer.valueOf(var2));
	}

	public static Entity createEntityInWorld(String var0, World var1) {
		Entity var2 = null;

		try {
			Class<? extends Entity> var3 = stringToClassMapping.get(var0);
			if(var3 != null) {
				var2 = (Entity)var3.getMethod("init", World.class).invoke(null, var1);
			}else
				System.out.println("createEntity(String var0, World var1) class null");

		} catch (Exception var4) {
			var4.printStackTrace();
			System.out.println("createEntity(int String, World var1) exception "+var4.getClass().getName());
		}

		return var2;
	}

	public static Entity createEntityFromNBT(NBTTagCompound var0, World var1) {
		Entity var2 = null;

		try {
			Class<? extends Entity> var3 = stringToClassMapping.get(var0.getString("id"));
			if(var3 != null) {
				var2 = (Entity)var3.getMethod("init", World.class).invoke(null, var1);
			}else
				System.out.println("createEntity(NBTTagCompound var0, World var1) class null");
		} catch (Exception var4) {
			System.out.println("createEntity(NBTTagCompound var0, World var1) exception "+var4.getClass().getName());
			var4.printStackTrace();
		}

		if(var2 != null) {
			var2.readFromNBT(var0);
		} else {
			System.out.println("Skipping Entity with id " + var0.getString("id"));
		}

		return var2;
	}

	public static Entity createEntity(int var0, World var1) {
		Entity var2 = null;

		try {
			
			Class<? extends Entity> var3 = IDtoClassMapping.get(Integer.valueOf(var0));
			if(var3 != null) {
				var2 = (Entity)var3.getMethod("init", World.class).invoke(null, var1);
			}else
			{
				System.out.println("createEntity(int var0, World var1) class null");
			}
		} catch (Exception var4) {
			System.out.println("createEntity(int var0, World var1) exception "+var4.getClass().getName());
			
			var4.printStackTrace();
		}

		if(var2 == null) {
			System.out.println("Skipping Entity with id " + var0);
		}

		return var2;
	}

	public static int getEntityID(Entity var0) {
		return ((Integer)classToIDMapping.get(var0.getClass())).intValue();
	}

	public static String getEntityString(Entity var0) {
		return (String)classToStringMapping.get(var0.getClass());
	}

	static {
		addMapping(EntityArrow.class, "Arrow", 10);
		addMapping(EntitySnowball.class, "Snowball", 11);
		addMapping(EntityItem.class, "Item", 1);
		addMapping(EntityPainting.class, "Painting", 9);
		addMapping(EntityLiving.class, "Mob", 48);
		addMapping(EntityMob.class, "Monster", 49);
		addMapping(EntityCreeper.class, "Creeper", 50);
		addMapping(EntitySkeleton.class, "Skeleton", 51);
		addMapping(EntitySpider.class, "Spider", 52);
		addMapping(EntityGiantZombie.class, "Giant", 53);
		addMapping(EntityZombie.class, "Zombie", 54);
		addMapping(EntitySlime.class, "Slime", 55);
		addMapping(EntityGhast.class, "Ghast", 56);
		addMapping(EntityPigZombie.class, "PigZombie", 57);
		addMapping(EntityPig.class, "Pig", 90);
		addMapping(EntitySheep.class, "Sheep", 91);
		addMapping(EntityCow.class, "Cow", 92);
		addMapping(EntityChicken.class, "Chicken", 93);
		addMapping(EntitySquid.class, "Squid", 94);
		addMapping(EntityWolf.class, "Wolf", 95);
		addMapping(EntityTNTPrimed.class, "PrimedTnt", 20);
		addMapping(EntityFallingSand.class, "FallingSand", 21);
		addMapping(EntityMinecart.class, "Minecart", 40);
		addMapping(EntityBoat.class, "Boat", 41);
	}
}
