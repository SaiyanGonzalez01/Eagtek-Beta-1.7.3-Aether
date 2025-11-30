package net.minecraft.src.forge;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeMap;
import net.minecraft.src.Block;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.World;
import net.minecraft.src.reforged.ReforgedHooks;

public class MinecraftForge {
	private static LinkedList<net.minecraft.src.forge.IBucketHandler> bucketHandlers = new LinkedList();
	public static boolean disableVersionCheckCrash = false;
	private static LinkedList<net.minecraft.src.forge.IOreHandler> oreHandlers = new LinkedList();
	private static TreeMap<String, List<ItemStack>> oreDict = new TreeMap();

	/** @deprecated */
	public static void registerCustomBucketHander(IBucketHandler handler) {
		bucketHandlers.add(handler);
	}

	public static void registerCustomBucketHandler(IBucketHandler handler) {
		bucketHandlers.add(handler);
	}

	public static void registerSleepHandler(ISleepHandler handler) {
		ForgeHooks.sleepHandlers.add(handler);
	}

	public static void registerDestroyToolHandler(IDestroyToolHandler handler) {
		ForgeHooks.destroyToolHandlers.add(handler);
	}

	public static void registerCraftingHandler(ICraftingHandler handler) {
		ForgeHooks.craftingHandlers.add(handler);
	}

	public static ItemStack fillCustomBucket(World w, int i, int j, int k) {
		Iterator var4 = bucketHandlers.iterator();

		ItemStack stack;
		do {
			if(!var4.hasNext()) {
				return null;
			}

			IBucketHandler handler = (IBucketHandler)var4.next();
			stack = handler.fillCustomBucket(w, i, j, k);
		} while(stack == null);

		return stack;
	}

	public static void setToolClass(Item tool, String tclass, int hlevel) {
		ForgeHooks.initTools();
		ForgeHooks.toolClasses.put(Integer.valueOf(tool.shiftedIndex), Arrays.asList(new Serializable[]{tclass, Integer.valueOf(hlevel)}));
	}

	public static void setBlockHarvestLevel(Block bl, int md, String tclass, int hlevel) {
		ForgeHooks.initTools();
		List key = Arrays.asList(new Serializable[]{Integer.valueOf(bl.blockID), Integer.valueOf(md), tclass});
		ForgeHooks.toolHarvestLevels.put(key, Integer.valueOf(hlevel));
		ForgeHooks.toolEffectiveness.add(key);
	}

	public static void removeBlockEffectiveness(Block bl, int md, String tclass) {
		ForgeHooks.initTools();
		List key = Arrays.asList(new Serializable[]{Integer.valueOf(bl.blockID), Integer.valueOf(md), tclass});
		ForgeHooks.toolEffectiveness.remove(key);
	}

	public static void setBlockHarvestLevel(Block bl, String tclass, int hlevel) {
		ForgeHooks.initTools();

		for(int md = 0; md < 16; ++md) {
			List key = Arrays.asList(new Serializable[]{Integer.valueOf(bl.blockID), Integer.valueOf(md), tclass});
			ForgeHooks.toolHarvestLevels.put(key, Integer.valueOf(hlevel));
			ForgeHooks.toolEffectiveness.add(key);
		}

	}

	public static void removeBlockEffectiveness(Block bl, String tclass) {
		ForgeHooks.initTools();

		for(int md = 0; md < 16; ++md) {
			List key = Arrays.asList(new Serializable[]{Integer.valueOf(bl.blockID), Integer.valueOf(md), tclass});
			ForgeHooks.toolEffectiveness.remove(key);
		}

	}

	public static void addPickaxeBlockEffectiveAgainst(Block block) {
		setBlockHarvestLevel(block, "pickaxe", 0);
	}

	public static void killMinecraft(String modname, String msg) {
		throw new RuntimeException(modname + ": " + msg);
	}

	public static void versionDetect(String modname, int major, int minor, int revision) {
		if(disableVersionCheckCrash) {
			ReforgedHooks.touch();
			System.out.println(modname + ": Forge version detect was called, but strict crashing is disabled. Expected version " + major + "." + minor + "." + revision);
		} else {
			if(major != 1) {
				killMinecraft(modname, "MinecraftForge Major Version Mismatch, expecting " + major + ".x.x");
			} else if(minor != 0) {
				if(minor > 0) {
					killMinecraft(modname, "MinecraftForge Too Old, need at least " + major + "." + minor + "." + revision);
				} else {
					System.out.println(modname + ": MinecraftForge minor version mismatch, expecting " + major + "." + minor + ".x, may lead to unexpected behavior");
				}
			} else if(revision > 6) {
				killMinecraft(modname, "MinecraftForge Too Old, need at least " + major + "." + minor + "." + revision);
			}

		}
	}

	public static void versionDetectStrict(String modname, int major, int minor, int revision) {
		if(disableVersionCheckCrash) {
			ReforgedHooks.touch();
			System.out.println(modname + ": Forge version detect was called, but strict crashing is disabled. Expected version " + major + "." + minor + "." + revision);
		} else {
			if(major != 1) {
				killMinecraft(modname, "MinecraftForge Major Version Mismatch, expecting " + major + ".x.x");
			} else if(minor != 0) {
				if(minor > 0) {
					killMinecraft(modname, "MinecraftForge Too Old, need at least " + major + "." + minor + "." + revision);
				} else {
					killMinecraft(modname, "MinecraftForge minor version mismatch, expecting " + major + "." + minor + ".x");
				}
			} else if(revision > 6) {
				killMinecraft(modname, "MinecraftForge Too Old, need at least " + major + "." + minor + "." + revision);
			}

		}
	}

	public static void registerOreHandler(IOreHandler handler) {
		oreHandlers.add(handler);
		Iterator var1 = oreDict.keySet().iterator();

		while(var1.hasNext()) {
			String key = (String)var1.next();
			List val = (List)oreDict.get(key);
			Iterator var4 = val.iterator();

			while(var4.hasNext()) {
				ItemStack ist = (ItemStack)var4.next();
				handler.registerOre(key, ist);
			}
		}

	}

	public static void registerOre(String oreClass, ItemStack ore) {
		List<ItemStack> orelist = oreDict.get(oreClass);
		if(orelist == null) {
			orelist = new ArrayList();
			oreDict.put(oreClass, orelist);
		}

		((List)orelist).add(ore);
		Iterator var3 = oreHandlers.iterator();

		while(var3.hasNext()) {
			IOreHandler ioh = (IOreHandler)var3.next();
			ioh.registerOre(oreClass, ore);
		}

	}

	public static List<ItemStack> getOreClass(String oreClass) {
		return (List)oreDict.get(oreClass);
	}

	public static MinecraftForge.OreQuery generateRecipes(Object... pattern) {
		return new MinecraftForge.OreQuery(pattern, null);
	}

	public static class OreQuery implements Iterable<Object[]> {
		Object[] proto;

		private OreQuery(Object[] pattern) {
			this.proto = pattern;
		}

		public Iterator<Object[]> iterator() {
			return new MinecraftForge.OreQuery.OreQueryIterator(null);
		}

		OreQuery(Object[] x0, Object x1) {
			this(x0);
		}

		public class OreQueryIterator implements Iterator<Object[]> {
			LinkedList itering;
			LinkedList output;

			private OreQueryIterator() {
				this.itering = new LinkedList();
				this.output = new LinkedList();

				for(int i = 0; i < OreQuery.this.proto.length; ++i) {
					if(OreQuery.this.proto[i] instanceof Collection) {
						Iterator it = ((Collection)OreQuery.this.proto[i]).iterator();
						if(!it.hasNext()) {
							this.output = null;
							break;
						}

						this.itering.addLast(it);
						this.output.addLast(it.next());
					} else {
						this.itering.addLast(OreQuery.this.proto[i]);
						this.output.addLast(OreQuery.this.proto[i]);
					}
				}

			}

			public boolean hasNext() {
				return this.output != null;
			}

			public Object[] next() {
				Object[] tr;
				for(tr = this.output.toArray(); this.itering.size() != 0; this.itering.removeLast()) {
					Object to = this.itering.getLast();
					this.output.removeLast();
					if(to instanceof Iterator) {
						Iterator i = (Iterator)to;
						if(i.hasNext()) {
							this.output.addLast(i.next());

							for(int var5 = this.itering.size(); var5 < OreQuery.this.proto.length; ++var5) {
								if(OreQuery.this.proto[var5] instanceof Collection) {
									Iterator it = ((Collection)OreQuery.this.proto[var5]).iterator();
									if(!it.hasNext()) {
										this.output = null;
										break;
									}

									this.itering.addLast(it);
									this.output.addLast(it.next());
								} else {
									this.itering.addLast(OreQuery.this.proto[var5]);
									this.output.addLast(OreQuery.this.proto[var5]);
								}
							}

							return tr;
						}
					}
				}

				this.output = null;
				return tr;
			}

			public void remove() {
			}

			OreQueryIterator(Object x1) {
				this();
			}
		}
	}
}
