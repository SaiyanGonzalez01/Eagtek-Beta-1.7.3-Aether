package net.minecraft.src;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import java.util.Set;
import java.util.TreeSet;

public class World implements IBlockAccess {
	public boolean scheduledUpdatesAreImmediate;
	private List lightingToUpdate;
	public List loadedEntityList;
	private List unloadedEntityList;
	private TreeSet scheduledTickTreeSet;
	private Set scheduledTickSet;
	public List loadedTileEntityList;
	private List field_30900_E;
	public List playerEntities;
	public List weatherEffects;
	private long field_1019_F;
	public int skylightSubtracted;
	protected int field_9437_g;
	protected final int field_9436_h;
	protected float prevRainingStrength;
	protected float rainingStrength;
	protected float prevThunderingStrength;
	protected float thunderingStrength;
	protected int field_27168_F;
	public int field_27172_i;
	public boolean editingBlocks;
	private long lockTimestamp;
	public int autosavePeriod;
	public int difficultySetting;
	public Random rand;
	public boolean isNewWorld;
	public final WorldProvider worldProvider;
	protected List worldAccesses;
	protected IChunkProvider chunkProvider;
	public final ISaveHandler saveHandler;
	protected WorldInfo worldInfo;
	public boolean findingSpawnPoint;
	private boolean allPlayersSleeping;
	public MapStorage field_28108_z;
	private ArrayList collidingBoundingBoxes;
	private boolean field_31055_L;
	private int lightingUpdatesCounter;
	private boolean spawnHostileMobs;
	private boolean spawnPeacefulMobs;
	static int lightingUpdatesScheduled = 0;
	private Set positionsToUpdate;
	private int soundCounter;
	private List field_1012_M;
	public boolean multiplayerWorld;

	public WorldChunkManager getWorldChunkManager() {
		return this.worldProvider.worldChunkMgr;
	}

	public World(ISaveHandler isavehandler, String s, WorldProvider worldprovider, long l) {
		this.field_9436_h = 1013904223;
		this.scheduledUpdatesAreImmediate = false;
		this.lightingToUpdate = new ArrayList();
		this.loadedEntityList = new ArrayList();
		this.unloadedEntityList = new ArrayList();
		this.scheduledTickTreeSet = new TreeSet();
		this.scheduledTickSet = new HashSet();
		this.loadedTileEntityList = new ArrayList();
		this.field_30900_E = new ArrayList();
		this.playerEntities = new ArrayList();
		this.weatherEffects = new ArrayList();
		this.field_1019_F = 16777215L;
		this.skylightSubtracted = 0;
		this.field_9437_g = (new Random()).nextInt();
		this.field_27168_F = 0;
		this.field_27172_i = 0;
		this.editingBlocks = false;
		this.lockTimestamp = System.currentTimeMillis();
		this.autosavePeriod = 40;
		this.rand = new Random();
		this.isNewWorld = false;
		this.worldAccesses = new ArrayList();
		this.collidingBoundingBoxes = new ArrayList();
		this.lightingUpdatesCounter = 0;
		this.spawnHostileMobs = true;
		this.spawnPeacefulMobs = true;
		this.positionsToUpdate = new HashSet();
		this.soundCounter = this.rand.nextInt(12000);
		this.field_1012_M = new ArrayList();
		this.multiplayerWorld = false;
		this.saveHandler = isavehandler;
		this.worldInfo = new WorldInfo(l, s);
		this.worldProvider = worldprovider;
		this.field_28108_z = new MapStorage(isavehandler);
		worldprovider.registerWorld(this);
		this.chunkProvider = this.getChunkProvider();
		this.calculateInitialSkylight();
		this.func_27163_E();
	}

	public World(World world, WorldProvider worldprovider) {
		this.field_9436_h = 1013904223;
		this.scheduledUpdatesAreImmediate = false;
		this.lightingToUpdate = new ArrayList();
		this.loadedEntityList = new ArrayList();
		this.unloadedEntityList = new ArrayList();
		this.scheduledTickTreeSet = new TreeSet();
		this.scheduledTickSet = new HashSet();
		this.loadedTileEntityList = new ArrayList();
		this.field_30900_E = new ArrayList();
		this.playerEntities = new ArrayList();
		this.weatherEffects = new ArrayList();
		this.field_1019_F = 16777215L;
		this.skylightSubtracted = 0;
		this.field_9437_g = (new Random()).nextInt();
		this.field_27168_F = 0;
		this.field_27172_i = 0;
		this.editingBlocks = false;
		this.lockTimestamp = System.currentTimeMillis();
		this.autosavePeriod = 40;
		this.rand = new Random();
		this.isNewWorld = false;
		this.worldAccesses = new ArrayList();
		this.collidingBoundingBoxes = new ArrayList();
		this.lightingUpdatesCounter = 0;
		this.spawnHostileMobs = true;
		this.spawnPeacefulMobs = true;
		this.positionsToUpdate = new HashSet();
		this.soundCounter = this.rand.nextInt(12000);
		this.field_1012_M = new ArrayList();
		this.multiplayerWorld = false;
		this.lockTimestamp = world.lockTimestamp;
		this.saveHandler = world.saveHandler;
		this.worldInfo = new WorldInfo(world.worldInfo);
		this.field_28108_z = new MapStorage(this.saveHandler);
		this.worldProvider = worldprovider;
		worldprovider.registerWorld(this);
		this.chunkProvider = this.getChunkProvider();
		this.calculateInitialSkylight();
		this.func_27163_E();
	}

	public World(ISaveHandler isavehandler, String s, long l) {
		this(isavehandler, s, l, (WorldProvider)null);
	}

	public World(ISaveHandler isavehandler, String s, long l, WorldProvider worldprovider) {
		this.field_9436_h = 1013904223;
		this.scheduledUpdatesAreImmediate = false;
		this.lightingToUpdate = new ArrayList();
		this.loadedEntityList = new ArrayList();
		this.unloadedEntityList = new ArrayList();
		this.scheduledTickTreeSet = new TreeSet();
		this.scheduledTickSet = new HashSet();
		this.loadedTileEntityList = new ArrayList();
		this.field_30900_E = new ArrayList();
		this.playerEntities = new ArrayList();
		this.weatherEffects = new ArrayList();
		this.field_1019_F = 16777215L;
		this.skylightSubtracted = 0;
		this.field_9437_g = (new Random()).nextInt();
		this.field_27168_F = 0;
		this.field_27172_i = 0;
		this.editingBlocks = false;
		this.lockTimestamp = System.currentTimeMillis();
		this.autosavePeriod = 40;
		this.rand = new Random();
		this.isNewWorld = false;
		this.worldAccesses = new ArrayList();
		this.collidingBoundingBoxes = new ArrayList();
		this.lightingUpdatesCounter = 0;
		this.spawnHostileMobs = true;
		this.spawnPeacefulMobs = true;
		this.positionsToUpdate = new HashSet();
		this.soundCounter = this.rand.nextInt(12000);
		this.field_1012_M = new ArrayList();
		this.multiplayerWorld = false;
		this.saveHandler = isavehandler;
		this.field_28108_z = new MapStorage(isavehandler);
		this.worldInfo = isavehandler.loadWorldInfo();
		this.isNewWorld = this.worldInfo == null;
		if(worldprovider != null) {
			this.worldProvider = worldprovider;
		} else {
			int flag = 0;
			if(this.worldInfo != null) {
				flag = this.worldInfo.getDimension();
			}

			DimensionBase dimensionbase = DimensionBase.getDimByNumber(flag);
			this.worldProvider = dimensionbase.getWorldProvider();
		}

		boolean flag1 = false;
		if(this.worldInfo == null) {
			this.worldInfo = new WorldInfo(l, s);
			flag1 = true;
		} else {
			this.worldInfo.setWorldName(s);
		}

		this.worldProvider.registerWorld(this);
		this.chunkProvider = this.getChunkProvider();
		if(flag1) {
			this.getInitialSpawnLocation();
		}

		this.calculateInitialSkylight();
		this.func_27163_E();
	}

	protected IChunkProvider getChunkProvider() {
		IChunkLoader ichunkloader = this.saveHandler.getChunkLoader(this.worldProvider);
		return new ChunkProvider(this, ichunkloader, this.worldProvider.getChunkProvider());
	}

	protected void getInitialSpawnLocation() {
		this.findingSpawnPoint = true;
		int i = 0;
		byte byte0 = 64;

		int j;
		for(j = 0; !this.worldProvider.canCoordinateBeSpawn(i, j); j += this.rand.nextInt(64) - this.rand.nextInt(64)) {
			i += this.rand.nextInt(64) - this.rand.nextInt(64);
		}

		this.worldInfo.setSpawn(i, byte0, j);
		this.findingSpawnPoint = false;
	}

	public void setSpawnLocation() {
		if(this.worldInfo.getSpawnY() <= 0) {
			this.worldInfo.setSpawnY(64);
		}

		int i = this.worldInfo.getSpawnX();

		int j;
		for(j = this.worldInfo.getSpawnZ(); this.getFirstUncoveredBlock(i, j) == 0; j += this.rand.nextInt(8) - this.rand.nextInt(8)) {
			i += this.rand.nextInt(8) - this.rand.nextInt(8);
		}

		this.worldInfo.setSpawnX(i);
		this.worldInfo.setSpawnZ(j);
	}

	public int getFirstUncoveredBlock(int i, int j) {
		int k;
		for(k = 63; !this.isAirBlock(i, k + 1, j); ++k) {
		}

		return this.getBlockId(i, k, j);
	}

	public void emptyMethod1() {
	}

	public void spawnPlayerWithLoadedChunks(EntityPlayer entityplayer) {
		try {
			NBTTagCompound exception = this.worldInfo.getPlayerNBTTagCompound();
			if(exception != null) {
				entityplayer.readFromNBT(exception);
				this.worldInfo.setPlayerNBTTagCompound((NBTTagCompound)null);
			}

			if(this.chunkProvider instanceof ChunkProviderLoadOrGenerate) {
				ChunkProviderLoadOrGenerate chunkproviderloadorgenerate = (ChunkProviderLoadOrGenerate)this.chunkProvider;
				int i = MathHelper.floor_float((float)((int)entityplayer.posX)) >> 4;
				int j = MathHelper.floor_float((float)((int)entityplayer.posZ)) >> 4;
				chunkproviderloadorgenerate.setCurrentChunkOver(i, j);
			}

			this.entityJoinedWorld(entityplayer);
		} catch (Exception var6) {
			var6.printStackTrace();
		}

	}

	public void saveWorld(boolean flag, IProgressUpdate iprogressupdate) {
		if(this.chunkProvider.canSave()) {
			if(iprogressupdate != null) {
				iprogressupdate.func_594_b("Saving level");
			}

			this.saveLevel();
			if(iprogressupdate != null) {
				iprogressupdate.displayLoadingString("Saving chunks");
			}

			this.chunkProvider.saveChunks(flag, iprogressupdate);
		}
	}

	private void saveLevel() {
		this.checkSessionLock();
		this.saveHandler.saveWorldInfoAndPlayer(this.worldInfo, this.playerEntities);
		this.field_28108_z.saveAllData();
	}

	public boolean func_650_a(int i) {
		if(!this.chunkProvider.canSave()) {
			return true;
		} else {
			if(i == 0) {
				this.saveLevel();
			}

			return this.chunkProvider.saveChunks(false, (IProgressUpdate)null);
		}
	}

	public int getBlockId(int i, int j, int k) {
		return i >= -32000000 && k >= -32000000 && i < 32000000 && k <= 32000000 ? (j < 0 ? 0 : (j >= 128 ? 0 : this.getChunkFromChunkCoords(i >> 4, k >> 4).getBlockID(i & 15, j, k & 15))) : 0;
	}

	public boolean isAirBlock(int i, int j, int k) {
		int l = this.getBlockId(i, j, k);
		return l == 0 ? true : Block.blocksList[l].isAirBlock(this, i, j, k);
	}

	public boolean blockExists(int i, int j, int k) {
		return j >= 0 && j < 128 ? this.chunkExists(i >> 4, k >> 4) : false;
	}

	public boolean doChunksNearChunkExist(int i, int j, int k, int l) {
		return this.checkChunksExist(i - l, j - l, k - l, i + l, j + l, k + l);
	}

	public boolean checkChunksExist(int i, int j, int k, int l, int i1, int j1) {
		if(i1 >= 0 && j < 128) {
			i >>= 4;
			j >>= 4;
			k >>= 4;
			l >>= 4;
			i1 >>= 4;
			j1 >>= 4;

			for(int k1 = i; k1 <= l; ++k1) {
				for(int l1 = k; l1 <= j1; ++l1) {
					if(!this.chunkExists(k1, l1)) {
						return false;
					}
				}
			}

			return true;
		} else {
			return false;
		}
	}

	private boolean chunkExists(int i, int j) {
		return this.chunkProvider.chunkExists(i, j);
	}

	public Chunk getChunkFromBlockCoords(int i, int j) {
		return this.getChunkFromChunkCoords(i >> 4, j >> 4);
	}

	public Chunk getChunkFromChunkCoords(int i, int j) {
		return this.chunkProvider.provideChunk(i, j);
	}

	public boolean setBlockAndMetadata(int i, int j, int k, int l, int i1) {
		if(i >= -32000000 && k >= -32000000 && i < 32000000 && k <= 32000000) {
			if(j < 0) {
				return false;
			} else if(j >= 128) {
				return false;
			} else {
				Chunk chunk = this.getChunkFromChunkCoords(i >> 4, k >> 4);
				l = SAPI.interceptBlockSet(this, new Loc(i, j, k), l);
				return chunk.setBlockIDWithMetadata(i & 15, j, k & 15, l, i1);
			}
		} else {
			return false;
		}
	}

	public boolean setBlock(int i, int j, int k, int l) {
		if(i >= -32000000 && k >= -32000000 && i < 32000000 && k <= 32000000) {
			if(j < 0) {
				return false;
			} else if(j >= 128) {
				return false;
			} else {
				Chunk chunk = this.getChunkFromChunkCoords(i >> 4, k >> 4);
				l = SAPI.interceptBlockSet(this, new Loc(i, j, k), l);
				return chunk.setBlockID(i & 15, j, k & 15, l);
			}
		} else {
			return false;
		}
	}

	public Material getBlockMaterial(int i, int j, int k) {
		int l = this.getBlockId(i, j, k);
		return l == 0 ? Material.air : Block.blocksList[l].blockMaterial;
	}

	public int getBlockMetadata(int i, int j, int k) {
		if(i >= -32000000 && k >= -32000000 && i < 32000000 && k <= 32000000) {
			if(j < 0) {
				return 0;
			} else if(j >= 128) {
				return 0;
			} else {
				Chunk chunk = this.getChunkFromChunkCoords(i >> 4, k >> 4);
				i &= 15;
				k &= 15;
				return chunk.getBlockMetadata(i, j, k);
			}
		} else {
			return 0;
		}
	}

	public void setBlockMetadataWithNotify(int i, int j, int k, int l) {
		if(this.setBlockMetadata(i, j, k, l)) {
			int i1 = this.getBlockId(i, j, k);
			if(Block.field_28032_t[i1 & 255]) {
				this.notifyBlockChange(i, j, k, i1);
			} else {
				this.notifyBlocksOfNeighborChange(i, j, k, i1);
			}
		}

	}

	public boolean setBlockMetadata(int i, int j, int k, int l) {
		if(i >= -32000000 && k >= -32000000 && i < 32000000 && k <= 32000000) {
			if(j < 0) {
				return false;
			} else if(j >= 128) {
				return false;
			} else {
				Chunk chunk = this.getChunkFromChunkCoords(i >> 4, k >> 4);
				i &= 15;
				k &= 15;
				chunk.setBlockMetadata(i, j, k, l);
				return true;
			}
		} else {
			return false;
		}
	}

	public boolean setBlockWithNotify(int i, int j, int k, int l) {
		if(this.setBlock(i, j, k, l)) {
			this.notifyBlockChange(i, j, k, l);
			return true;
		} else {
			return false;
		}
	}

	public boolean setBlockAndMetadataWithNotify(int i, int j, int k, int l, int i1) {
		if(this.setBlockAndMetadata(i, j, k, l, i1)) {
			this.notifyBlockChange(i, j, k, l);
			return true;
		} else {
			return false;
		}
	}

	public void markBlockNeedsUpdate(int i, int j, int k) {
		for(int l = 0; l < this.worldAccesses.size(); ++l) {
			((IWorldAccess)this.worldAccesses.get(l)).markBlockAndNeighborsNeedsUpdate(i, j, k);
		}

	}

	protected void notifyBlockChange(int i, int j, int k, int l) {
		this.markBlockNeedsUpdate(i, j, k);
		this.notifyBlocksOfNeighborChange(i, j, k, l);
	}

	public void markBlocksDirtyVertical(int i, int j, int k, int l) {
		if(k > l) {
			int i1 = l;
			l = k;
			k = i1;
		}

		this.markBlocksDirty(i, k, j, i, l, j);
	}

	public void markBlockAsNeedsUpdate(int i, int j, int k) {
		for(int l = 0; l < this.worldAccesses.size(); ++l) {
			((IWorldAccess)this.worldAccesses.get(l)).markBlockRangeNeedsUpdate(i, j, k, i, j, k);
		}

	}

	public void markBlocksDirty(int i, int j, int k, int l, int i1, int j1) {
		for(int k1 = 0; k1 < this.worldAccesses.size(); ++k1) {
			((IWorldAccess)this.worldAccesses.get(k1)).markBlockRangeNeedsUpdate(i, j, k, l, i1, j1);
		}

	}

	public void notifyBlocksOfNeighborChange(int i, int j, int k, int l) {
		this.notifyBlockOfNeighborChange(i - 1, j, k, l);
		this.notifyBlockOfNeighborChange(i + 1, j, k, l);
		this.notifyBlockOfNeighborChange(i, j - 1, k, l);
		this.notifyBlockOfNeighborChange(i, j + 1, k, l);
		this.notifyBlockOfNeighborChange(i, j, k - 1, l);
		this.notifyBlockOfNeighborChange(i, j, k + 1, l);
	}

	private void notifyBlockOfNeighborChange(int i, int j, int k, int l) {
		if(!this.editingBlocks && !this.multiplayerWorld) {
			Block block = Block.blocksList[this.getBlockId(i, j, k)];
			if(block != null) {
				block.onNeighborBlockChange(this, i, j, k, l);
			}

		}
	}

	public boolean canBlockSeeTheSky(int i, int j, int k) {
		return this.getChunkFromChunkCoords(i >> 4, k >> 4).canBlockSeeTheSky(i & 15, j, k & 15);
	}

	public int getFullBlockLightValue(int i, int j, int k) {
		if(j < 0) {
			return 0;
		} else {
			if(j >= 128) {
				j = 127;
			}

			return this.getChunkFromChunkCoords(i >> 4, k >> 4).getBlockLightValue(i & 15, j, k & 15, 0);
		}
	}

	public int getBlockLightValue(int i, int j, int k) {
		return this.getBlockLightValue_do(i, j, k, true);
	}

	public int getBlockLightValue_do(int i, int j, int k, boolean flag) {
		if(i >= -32000000 && k >= -32000000 && i < 32000000 && k <= 32000000) {
			if(flag) {
				int chunk = this.getBlockId(i, j, k);
				if(chunk == Block.stairSingle.blockID || chunk == Block.tilledField.blockID || chunk == Block.stairCompactCobblestone.blockID || chunk == Block.stairCompactPlanks.blockID) {
					int i1 = this.getBlockLightValue_do(i, j + 1, k, false);
					int j1 = this.getBlockLightValue_do(i + 1, j, k, false);
					int k1 = this.getBlockLightValue_do(i - 1, j, k, false);
					int l1 = this.getBlockLightValue_do(i, j, k + 1, false);
					int i2 = this.getBlockLightValue_do(i, j, k - 1, false);
					if(j1 > i1) {
						i1 = j1;
					}

					if(k1 > i1) {
						i1 = k1;
					}

					if(l1 > i1) {
						i1 = l1;
					}

					if(i2 > i1) {
						i1 = i2;
					}

					return i1;
				}
			}

			if(j < 0) {
				return 0;
			} else {
				if(j >= 128) {
					j = 127;
				}

				Chunk chunk1 = this.getChunkFromChunkCoords(i >> 4, k >> 4);
				i &= 15;
				k &= 15;
				return chunk1.getBlockLightValue(i, j, k, this.skylightSubtracted);
			}
		} else {
			return 15;
		}
	}

	public boolean canExistingBlockSeeTheSky(int i, int j, int k) {
		if(i >= -32000000 && k >= -32000000 && i < 32000000 && k <= 32000000) {
			if(j < 0) {
				return false;
			} else if(j >= 128) {
				return true;
			} else if(!this.chunkExists(i >> 4, k >> 4)) {
				return false;
			} else {
				Chunk chunk = this.getChunkFromChunkCoords(i >> 4, k >> 4);
				i &= 15;
				k &= 15;
				return chunk.canBlockSeeTheSky(i, j, k);
			}
		} else {
			return false;
		}
	}

	public int getHeightValue(int i, int j) {
		if(i >= -32000000 && j >= -32000000 && i < 32000000 && j <= 32000000) {
			if(!this.chunkExists(i >> 4, j >> 4)) {
				return 0;
			} else {
				Chunk chunk = this.getChunkFromChunkCoords(i >> 4, j >> 4);
				return chunk.getHeightValue(i & 15, j & 15);
			}
		} else {
			return 0;
		}
	}

	public void neighborLightPropagationChanged(EnumSkyBlock enumskyblock, int i, int j, int k, int l) {
		if(!this.worldProvider.hasNoSky || enumskyblock != EnumSkyBlock.Sky) {
			if(this.blockExists(i, j, k)) {
				if(enumskyblock == EnumSkyBlock.Sky) {
					if(this.canExistingBlockSeeTheSky(i, j, k)) {
						l = 15;
					}
				} else if(enumskyblock == EnumSkyBlock.Block) {
					int i1 = this.getBlockId(i, j, k);
					if(Block.lightValue[i1] > l) {
						l = Block.lightValue[i1];
					}
				}

				if(this.getSavedLightValue(enumskyblock, i, j, k) != l) {
					this.scheduleLightingUpdate(enumskyblock, i, j, k, i, j, k);
				}

			}
		}
	}

	public int getSavedLightValue(EnumSkyBlock enumskyblock, int i, int j, int k) {
		if(j < 0) {
			j = 0;
		}

		if(j >= 128) {
			j = 127;
		}

		if(j >= 0 && j < 128 && i >= -32000000 && k >= -32000000 && i < 32000000 && k <= 32000000) {
			int l = i >> 4;
			int i1 = k >> 4;
			if(!this.chunkExists(l, i1)) {
				return 0;
			} else {
				Chunk chunk = this.getChunkFromChunkCoords(l, i1);
				return chunk.getSavedLightValue(enumskyblock, i & 15, j, k & 15);
			}
		} else {
			return enumskyblock.field_1722_c;
		}
	}

	public void setLightValue(EnumSkyBlock enumskyblock, int i, int j, int k, int l) {
		if(i >= -32000000 && k >= -32000000 && i < 32000000 && k <= 32000000) {
			if(j >= 0) {
				if(j < 128) {
					if(this.chunkExists(i >> 4, k >> 4)) {
						Chunk chunk = this.getChunkFromChunkCoords(i >> 4, k >> 4);
						chunk.setLightValue(enumskyblock, i & 15, j, k & 15, l);

						for(int i1 = 0; i1 < this.worldAccesses.size(); ++i1) {
							((IWorldAccess)this.worldAccesses.get(i1)).markBlockAndNeighborsNeedsUpdate(i, j, k);
						}

					}
				}
			}
		}
	}

	public float getBrightness(int i, int j, int k, int l) {
		int i1 = this.getBlockLightValue(i, j, k);
		if(i1 < l) {
			i1 = l;
		}

		return this.worldProvider.lightBrightnessTable[i1];
	}

	public float getLightBrightness(int i, int j, int k) {
		return this.worldProvider.lightBrightnessTable[this.getBlockLightValue(i, j, k)];
	}

	public boolean isDaytime() {
		return this.skylightSubtracted < 4;
	}

	public MovingObjectPosition rayTraceBlocks(Vec3D vec3d, Vec3D vec3d1) {
		return this.func_28105_a(vec3d, vec3d1, false, false);
	}

	public MovingObjectPosition rayTraceBlocks_do(Vec3D vec3d, Vec3D vec3d1, boolean flag) {
		return this.func_28105_a(vec3d, vec3d1, flag, false);
	}

	public MovingObjectPosition func_28105_a(Vec3D vec3d, Vec3D vec3d1, boolean flag, boolean flag1) {
		if(!Double.isNaN(vec3d.xCoord) && !Double.isNaN(vec3d.yCoord) && !Double.isNaN(vec3d.zCoord)) {
			if(!Double.isNaN(vec3d1.xCoord) && !Double.isNaN(vec3d1.yCoord) && !Double.isNaN(vec3d1.zCoord)) {
				int i = MathHelper.floor_double(vec3d1.xCoord);
				int j = MathHelper.floor_double(vec3d1.yCoord);
				int k = MathHelper.floor_double(vec3d1.zCoord);
				int l = MathHelper.floor_double(vec3d.xCoord);
				int i1 = MathHelper.floor_double(vec3d.yCoord);
				int j1 = MathHelper.floor_double(vec3d.zCoord);
				int k1 = this.getBlockId(l, i1, j1);
				int l1 = this.getBlockMetadata(l, i1, j1);
				Block block = Block.blocksList[k1];
				if((!flag1 || block == null || block.getCollisionBoundingBoxFromPool(this, l, i1, j1) != null) && k1 > 0 && block.canCollideCheck(l1, flag)) {
					MovingObjectPosition i2 = block.collisionRayTrace(this, l, i1, j1, vec3d, vec3d1);
					if(i2 != null) {
						return i2;
					}
				}

				int var42 = 200;

				while(var42-- >= 0) {
					if(Double.isNaN(vec3d.xCoord) || Double.isNaN(vec3d.yCoord) || Double.isNaN(vec3d.zCoord)) {
						return null;
					}

					if(l == i && i1 == j && j1 == k) {
						return null;
					}

					boolean flag2 = true;
					boolean flag3 = true;
					boolean flag4 = true;
					double d = 999.0D;
					double d1 = 999.0D;
					double d2 = 999.0D;
					if(i > l) {
						d = (double)l + 1.0D;
					} else if(i < l) {
						d = (double)l + 0.0D;
					} else {
						flag2 = false;
					}

					if(j > i1) {
						d1 = (double)i1 + 1.0D;
					} else if(j < i1) {
						d1 = (double)i1 + 0.0D;
					} else {
						flag3 = false;
					}

					if(k > j1) {
						d2 = (double)j1 + 1.0D;
					} else if(k < j1) {
						d2 = (double)j1 + 0.0D;
					} else {
						flag4 = false;
					}

					double d3 = 999.0D;
					double d4 = 999.0D;
					double d5 = 999.0D;
					double d6 = vec3d1.xCoord - vec3d.xCoord;
					double d7 = vec3d1.yCoord - vec3d.yCoord;
					double d8 = vec3d1.zCoord - vec3d.zCoord;
					if(flag2) {
						d3 = (d - vec3d.xCoord) / d6;
					}

					if(flag3) {
						d4 = (d1 - vec3d.yCoord) / d7;
					}

					if(flag4) {
						d5 = (d2 - vec3d.zCoord) / d8;
					}

					boolean byte0 = false;
					byte var43;
					if(d3 < d4 && d3 < d5) {
						if(i > l) {
							var43 = 4;
						} else {
							var43 = 5;
						}

						vec3d.xCoord = d;
						vec3d.yCoord += d7 * d3;
						vec3d.zCoord += d8 * d3;
					} else if(d4 < d5) {
						if(j > i1) {
							var43 = 0;
						} else {
							var43 = 1;
						}

						vec3d.xCoord += d6 * d4;
						vec3d.yCoord = d1;
						vec3d.zCoord += d8 * d4;
					} else {
						if(k > j1) {
							var43 = 2;
						} else {
							var43 = 3;
						}

						vec3d.xCoord += d6 * d5;
						vec3d.yCoord += d7 * d5;
						vec3d.zCoord = d2;
					}

					Vec3D vec3d2 = Vec3D.createVector(vec3d.xCoord, vec3d.yCoord, vec3d.zCoord);
					l = (int)(vec3d2.xCoord = (double)MathHelper.floor_double(vec3d.xCoord));
					if(var43 == 5) {
						--l;
						++vec3d2.xCoord;
					}

					i1 = (int)(vec3d2.yCoord = (double)MathHelper.floor_double(vec3d.yCoord));
					if(var43 == 1) {
						--i1;
						++vec3d2.yCoord;
					}

					j1 = (int)(vec3d2.zCoord = (double)MathHelper.floor_double(vec3d.zCoord));
					if(var43 == 3) {
						--j1;
						++vec3d2.zCoord;
					}

					int j2 = this.getBlockId(l, i1, j1);
					int k2 = this.getBlockMetadata(l, i1, j1);
					Block block1 = Block.blocksList[j2];
					if((!flag1 || block1 == null || block1.getCollisionBoundingBoxFromPool(this, l, i1, j1) != null) && j2 > 0 && block1.canCollideCheck(k2, flag)) {
						MovingObjectPosition movingobjectposition1 = block1.collisionRayTrace(this, l, i1, j1, vec3d, vec3d1);
						if(movingobjectposition1 != null) {
							return movingobjectposition1;
						}
					}
				}

				return null;
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

	public void playSoundAtEntity(Entity entity, String s, float f, float f1) {
		for(int i = 0; i < this.worldAccesses.size(); ++i) {
			((IWorldAccess)this.worldAccesses.get(i)).playSound(s, entity.posX, entity.posY - (double)entity.yOffset, entity.posZ, f, f1);
		}

	}

	public void playSoundEffect(double d, double d1, double d2, String s, float f, float f1) {
		for(int i = 0; i < this.worldAccesses.size(); ++i) {
			((IWorldAccess)this.worldAccesses.get(i)).playSound(s, d, d1, d2, f, f1);
		}

	}

	public void playRecord(String s, int i, int j, int k) {
		for(int l = 0; l < this.worldAccesses.size(); ++l) {
			((IWorldAccess)this.worldAccesses.get(l)).playRecord(s, i, j, k);
		}

	}

	public void spawnParticle(String s, double d, double d1, double d2, double d3, double d4, double d5) {
		for(int i = 0; i < this.worldAccesses.size(); ++i) {
			((IWorldAccess)this.worldAccesses.get(i)).spawnParticle(s, d, d1, d2, d3, d4, d5);
		}

	}

	public boolean addWeatherEffect(Entity entity) {
		this.weatherEffects.add(entity);
		return true;
	}

	public boolean entityJoinedWorld(Entity entity) {
		int i = MathHelper.floor_double(entity.posX / 16.0D);
		int j = MathHelper.floor_double(entity.posZ / 16.0D);
		boolean flag = false;
		if(entity instanceof EntityPlayer) {
			flag = true;
		}

		if(!flag && !this.chunkExists(i, j)) {
			return false;
		} else {
			if(entity instanceof EntityPlayer) {
				EntityPlayer entityplayer = (EntityPlayer)entity;
				this.playerEntities.add(entityplayer);
				this.updateAllPlayersSleepingFlag();
			}

			this.getChunkFromChunkCoords(i, j).addEntity(entity);
			this.loadedEntityList.add(entity);
			this.obtainEntitySkin(entity);
			return true;
		}
	}

	protected void obtainEntitySkin(Entity entity) {
		for(int i = 0; i < this.worldAccesses.size(); ++i) {
			((IWorldAccess)this.worldAccesses.get(i)).obtainEntitySkin(entity);
		}

	}

	protected void releaseEntitySkin(Entity entity) {
		for(int i = 0; i < this.worldAccesses.size(); ++i) {
			((IWorldAccess)this.worldAccesses.get(i)).releaseEntitySkin(entity);
		}

	}

	public void setEntityDead(Entity entity) {
		if(entity.riddenByEntity != null) {
			entity.riddenByEntity.mountEntity((Entity)null);
		}

		if(entity.ridingEntity != null) {
			entity.mountEntity((Entity)null);
		}

		entity.setEntityDead();
		if(entity instanceof EntityPlayer) {
			this.playerEntities.remove((EntityPlayer)entity);
			this.updateAllPlayersSleepingFlag();
		}

	}

	public void addWorldAccess(IWorldAccess iworldaccess) {
		this.worldAccesses.add(iworldaccess);
	}

	public void removeWorldAccess(IWorldAccess iworldaccess) {
		this.worldAccesses.remove(iworldaccess);
	}

	public List getCollidingBoundingBoxes(Entity entity, AxisAlignedBB axisalignedbb) {
		this.collidingBoundingBoxes.clear();
		int i = MathHelper.floor_double(axisalignedbb.minX);
		int j = MathHelper.floor_double(axisalignedbb.maxX + 1.0D);
		int k = MathHelper.floor_double(axisalignedbb.minY);
		int l = MathHelper.floor_double(axisalignedbb.maxY + 1.0D);
		int i1 = MathHelper.floor_double(axisalignedbb.minZ);
		int j1 = MathHelper.floor_double(axisalignedbb.maxZ + 1.0D);

		for(int d = i; d < j; ++d) {
			for(int l1 = i1; l1 < j1; ++l1) {
				if(this.blockExists(d, 64, l1)) {
					for(int list = k - 1; list < l; ++list) {
						Block j2 = Block.blocksList[this.getBlockId(d, list, l1)];
						if(j2 != null) {
							j2.getCollidingBoundingBoxes(this, d, list, l1, axisalignedbb, this.collidingBoundingBoxes);
						}
					}
				}
			}
		}

		double var14 = 0.25D;
		List var15 = this.getEntitiesWithinAABBExcludingEntity(entity, axisalignedbb.expand(var14, var14, var14));

		for(int var16 = 0; var16 < var15.size(); ++var16) {
			AxisAlignedBB axisalignedbb1 = ((Entity)var15.get(var16)).getBoundingBox();
			if(axisalignedbb1 != null && axisalignedbb1.intersectsWith(axisalignedbb)) {
				this.collidingBoundingBoxes.add(axisalignedbb1);
			}

			axisalignedbb1 = entity.getCollisionBox((Entity)var15.get(var16));
			if(axisalignedbb1 != null && axisalignedbb1.intersectsWith(axisalignedbb)) {
				this.collidingBoundingBoxes.add(axisalignedbb1);
			}
		}

		return this.collidingBoundingBoxes;
	}

	public int calculateSkylightSubtracted(float f) {
		float f1 = this.getCelestialAngle(f);
		float f2 = 1.0F - (MathHelper.cos(f1 * 3.141593F * 2.0F) * 2.0F + 0.5F);
		if(f2 < 0.0F) {
			f2 = 0.0F;
		}

		if(f2 > 1.0F) {
			f2 = 1.0F;
		}

		f2 = 1.0F - f2;
		f2 = (float)((double)f2 * (1.0D - (double)(this.func_27162_g(f) * 5.0F) / 16.0D));
		f2 = (float)((double)f2 * (1.0D - (double)(this.func_27166_f(f) * 5.0F) / 16.0D));
		f2 = 1.0F - f2;
		return (int)(f2 * 11.0F);
	}

	public Vec3D func_4079_a(Entity entity, float f) {
		float f1 = this.getCelestialAngle(f);
		float f2 = MathHelper.cos(f1 * 3.141593F * 2.0F) * 2.0F + 0.5F;
		if(f2 < 0.0F) {
			f2 = 0.0F;
		}

		if(f2 > 1.0F) {
			f2 = 1.0F;
		}

		int i = MathHelper.floor_double(entity.posX);
		int j = MathHelper.floor_double(entity.posZ);
		float f3 = (float)this.getWorldChunkManager().getTemperature(i, j);
		int k = this.getWorldChunkManager().getBiomeGenAt(i, j).getSkyColorByTemp(f3);
		float f4 = (float)(k >> 16 & 255) / 255.0F;
		float f5 = (float)(k >> 8 & 255) / 255.0F;
		float f6 = (float)(k & 255) / 255.0F;
		f4 *= f2;
		f5 *= f2;
		f6 *= f2;
		float f7 = this.func_27162_g(f);
		float f9;
		float f12;
		if(f7 > 0.0F) {
			f9 = (f4 * 0.3F + f5 * 0.59F + f6 * 0.11F) * 0.6F;
			f12 = 1.0F - f7 * (12.0F / 16.0F);
			f4 = f4 * f12 + f9 * (1.0F - f12);
			f5 = f5 * f12 + f9 * (1.0F - f12);
			f6 = f6 * f12 + f9 * (1.0F - f12);
		}

		f9 = this.func_27166_f(f);
		if(f9 > 0.0F) {
			f12 = (f4 * 0.3F + f5 * 0.59F + f6 * 0.11F) * 0.2F;
			float f13 = 1.0F - f9 * (12.0F / 16.0F);
			f4 = f4 * f13 + f12 * (1.0F - f13);
			f5 = f5 * f13 + f12 * (1.0F - f13);
			f6 = f6 * f13 + f12 * (1.0F - f13);
		}

		if(this.field_27172_i > 0) {
			f12 = (float)this.field_27172_i - f;
			if(f12 > 1.0F) {
				f12 = 1.0F;
			}

			f12 *= 0.45F;
			f4 = f4 * (1.0F - f12) + 0.8F * f12;
			f5 = f5 * (1.0F - f12) + 0.8F * f12;
			f6 = f6 * (1.0F - f12) + 1.0F * f12;
		}

		return Vec3D.createVector((double)f4, (double)f5, (double)f6);
	}

	public float getCelestialAngle(float f) {
		return this.worldProvider.calculateCelestialAngle(this.worldInfo.getWorldTime(), f);
	}

	public Vec3D func_628_d(float f) {
		float f1 = this.getCelestialAngle(f);
		float f2 = MathHelper.cos(f1 * 3.141593F * 2.0F) * 2.0F + 0.5F;
		if(f2 < 0.0F) {
			f2 = 0.0F;
		}

		if(f2 > 1.0F) {
			f2 = 1.0F;
		}

		float f3 = (float)(this.field_1019_F >> 16 & 255L) / 255.0F;
		float f4 = (float)(this.field_1019_F >> 8 & 255L) / 255.0F;
		float f5 = (float)(this.field_1019_F & 255L) / 255.0F;
		float f6 = this.func_27162_g(f);
		float f8;
		float f10;
		if(f6 > 0.0F) {
			f8 = (f3 * 0.3F + f4 * 0.59F + f5 * 0.11F) * 0.6F;
			f10 = 1.0F - f6 * 0.95F;
			f3 = f3 * f10 + f8 * (1.0F - f10);
			f4 = f4 * f10 + f8 * (1.0F - f10);
			f5 = f5 * f10 + f8 * (1.0F - f10);
		}

		f3 *= f2 * 0.9F + 0.1F;
		f4 *= f2 * 0.9F + 0.1F;
		f5 *= f2 * 0.85F + 0.15F;
		f8 = this.func_27166_f(f);
		if(f8 > 0.0F) {
			f10 = (f3 * 0.3F + f4 * 0.59F + f5 * 0.11F) * 0.2F;
			float f11 = 1.0F - f8 * 0.95F;
			f3 = f3 * f11 + f10 * (1.0F - f11);
			f4 = f4 * f11 + f10 * (1.0F - f11);
			f5 = f5 * f11 + f10 * (1.0F - f11);
		}

		return Vec3D.createVector((double)f3, (double)f4, (double)f5);
	}

	public Vec3D getFogColor(float f) {
		float f1 = this.getCelestialAngle(f);
		return this.worldProvider.func_4096_a(f1, f);
	}

	public int findTopSolidBlock(int i, int j) {
		Chunk chunk = this.getChunkFromBlockCoords(i, j);
		int k = 127;
		i &= 15;

		for(j &= 15; k > 0; --k) {
			int l = chunk.getBlockID(i, k, j);
			Material material = l == 0 ? Material.air : Block.blocksList[l].blockMaterial;
			if(material.getIsSolid() || material.getIsLiquid()) {
				return k + 1;
			}
		}

		return -1;
	}

	public float getStarBrightness(float f) {
		float f1 = this.getCelestialAngle(f);
		float f2 = 1.0F - (MathHelper.cos(f1 * 3.141593F * 2.0F) * 2.0F + 12.0F / 16.0F);
		if(f2 < 0.0F) {
			f2 = 0.0F;
		}

		if(f2 > 1.0F) {
			f2 = 1.0F;
		}

		return f2 * f2 * 0.5F;
	}

	public void scheduleBlockUpdate(int i, int j, int k, int l, int i1) {
		NextTickListEntry nextticklistentry = new NextTickListEntry(i, j, k, l);
		byte byte0 = 8;
		if(this.scheduledUpdatesAreImmediate) {
			if(this.checkChunksExist(nextticklistentry.xCoord - byte0, nextticklistentry.yCoord - byte0, nextticklistentry.zCoord - byte0, nextticklistentry.xCoord + byte0, nextticklistentry.yCoord + byte0, nextticklistentry.zCoord + byte0)) {
				int j1 = this.getBlockId(nextticklistentry.xCoord, nextticklistentry.yCoord, nextticklistentry.zCoord);
				if(j1 == nextticklistentry.blockID && j1 > 0) {
					Block.blocksList[j1].updateTick(this, nextticklistentry.xCoord, nextticklistentry.yCoord, nextticklistentry.zCoord, this.rand);
				}
			}

		} else {
			if(this.checkChunksExist(i - byte0, j - byte0, k - byte0, i + byte0, j + byte0, k + byte0)) {
				if(l > 0) {
					nextticklistentry.setScheduledTime((long)i1 + this.worldInfo.getWorldTime());
				}

				if(!this.scheduledTickSet.contains(nextticklistentry)) {
					this.scheduledTickSet.add(nextticklistentry);
					this.scheduledTickTreeSet.add(nextticklistentry);
				}
			}

		}
	}

	public void updateEntities() {
		int iterator;
		Entity iterator1;
		for(iterator = 0; iterator < this.weatherEffects.size(); ++iterator) {
			iterator1 = (Entity)this.weatherEffects.get(iterator);
			iterator1.onUpdate();
			if(iterator1.isDead) {
				this.weatherEffects.remove(iterator--);
			}
		}

		this.loadedEntityList.removeAll(this.unloadedEntityList);

		int tileentity1;
		int chunk1;
		for(iterator = 0; iterator < this.unloadedEntityList.size(); ++iterator) {
			iterator1 = (Entity)this.unloadedEntityList.get(iterator);
			tileentity1 = iterator1.chunkCoordX;
			chunk1 = iterator1.chunkCoordZ;
			if(iterator1.addedToChunk && this.chunkExists(tileentity1, chunk1)) {
				this.getChunkFromChunkCoords(tileentity1, chunk1).removeEntity(iterator1);
			}
		}

		for(iterator = 0; iterator < this.unloadedEntityList.size(); ++iterator) {
			this.releaseEntitySkin((Entity)this.unloadedEntityList.get(iterator));
		}

		this.unloadedEntityList.clear();

		for(iterator = 0; iterator < this.loadedEntityList.size(); ++iterator) {
			iterator1 = (Entity)this.loadedEntityList.get(iterator);
			if(iterator1.ridingEntity != null) {
				if(!iterator1.ridingEntity.isDead && iterator1.ridingEntity.riddenByEntity == iterator1) {
					continue;
				}

				iterator1.ridingEntity.riddenByEntity = null;
				iterator1.ridingEntity = null;
			}

			if(!iterator1.isDead) {
				this.updateEntity(iterator1);
			}

			if(iterator1.isDead) {
				tileentity1 = iterator1.chunkCoordX;
				chunk1 = iterator1.chunkCoordZ;
				if(iterator1.addedToChunk && this.chunkExists(tileentity1, chunk1)) {
					this.getChunkFromChunkCoords(tileentity1, chunk1).removeEntity(iterator1);
				}

				this.loadedEntityList.remove(iterator--);
				this.releaseEntitySkin(iterator1);
			}
		}

		this.field_31055_L = true;
		Iterator var10 = this.loadedTileEntityList.iterator();

		while(var10.hasNext()) {
			TileEntity var5 = (TileEntity)var10.next();
			if(!var5.func_31006_g()) {
				var5.updateEntity();
			}

			if(var5.func_31006_g()) {
				var10.remove();
				Chunk var7 = this.getChunkFromChunkCoords(var5.xCoord >> 4, var5.zCoord >> 4);
				if(var7 != null) {
					var7.removeChunkBlockTileEntity(var5.xCoord & 15, var5.yCoord, var5.zCoord & 15);
				}
			}
		}

		this.field_31055_L = false;
		if(!this.field_30900_E.isEmpty()) {
			Iterator var6 = this.field_30900_E.iterator();

			while(var6.hasNext()) {
				TileEntity var8 = (TileEntity)var6.next();
				if(!var8.func_31006_g()) {
					if(!this.loadedTileEntityList.contains(var8)) {
						this.loadedTileEntityList.add(var8);
					}

					Chunk var9 = this.getChunkFromChunkCoords(var8.xCoord >> 4, var8.zCoord >> 4);
					if(var9 != null) {
						var9.setChunkBlockTileEntity(var8.xCoord & 15, var8.yCoord, var8.zCoord & 15, var8);
					}

					this.markBlockNeedsUpdate(var8.xCoord, var8.yCoord, var8.zCoord);
				}
			}

			this.field_30900_E.clear();
		}

	}

	public void func_31054_a(Collection collection) {
		if(this.field_31055_L) {
			this.field_30900_E.addAll(collection);
		} else {
			this.loadedTileEntityList.addAll(collection);
		}

	}

	public void updateEntity(Entity entity) {
		this.updateEntityWithOptionalForce(entity, true);
	}

	public void updateEntityWithOptionalForce(Entity entity, boolean flag) {
		int i = MathHelper.floor_double(entity.posX);
		int j = MathHelper.floor_double(entity.posZ);
		byte byte0 = 32;
		if(!flag || this.checkChunksExist(i - byte0, 0, j - byte0, i + byte0, 128, j + byte0)) {
			entity.lastTickPosX = entity.posX;
			entity.lastTickPosY = entity.posY;
			entity.lastTickPosZ = entity.posZ;
			entity.prevRotationYaw = entity.rotationYaw;
			entity.prevRotationPitch = entity.rotationPitch;
			if(flag && entity.addedToChunk) {
				if(entity.ridingEntity != null) {
					entity.updateRidden();
				} else {
					entity.onUpdate();
				}
			}

			if(Double.isNaN(entity.posX) || Double.isInfinite(entity.posX)) {
				entity.posX = entity.lastTickPosX;
			}

			if(Double.isNaN(entity.posY) || Double.isInfinite(entity.posY)) {
				entity.posY = entity.lastTickPosY;
			}

			if(Double.isNaN(entity.posZ) || Double.isInfinite(entity.posZ)) {
				entity.posZ = entity.lastTickPosZ;
			}

			if(Double.isNaN((double)entity.rotationPitch) || Double.isInfinite((double)entity.rotationPitch)) {
				entity.rotationPitch = entity.prevRotationPitch;
			}

			if(Double.isNaN((double)entity.rotationYaw) || Double.isInfinite((double)entity.rotationYaw)) {
				entity.rotationYaw = entity.prevRotationYaw;
			}

			int k = MathHelper.floor_double(entity.posX / 16.0D);
			int l = MathHelper.floor_double(entity.posY / 16.0D);
			int i1 = MathHelper.floor_double(entity.posZ / 16.0D);
			if(!entity.addedToChunk || entity.chunkCoordX != k || entity.chunkCoordY != l || entity.chunkCoordZ != i1) {
				if(entity.addedToChunk && this.chunkExists(entity.chunkCoordX, entity.chunkCoordZ)) {
					this.getChunkFromChunkCoords(entity.chunkCoordX, entity.chunkCoordZ).removeEntityAtIndex(entity, entity.chunkCoordY);
				}

				if(this.chunkExists(k, i1)) {
					entity.addedToChunk = true;
					this.getChunkFromChunkCoords(k, i1).addEntity(entity);
				} else {
					entity.addedToChunk = false;
				}
			}

			if(flag && entity.addedToChunk && entity.riddenByEntity != null) {
				if(!entity.riddenByEntity.isDead && entity.riddenByEntity.ridingEntity == entity) {
					this.updateEntity(entity.riddenByEntity);
				} else {
					entity.riddenByEntity.ridingEntity = null;
					entity.riddenByEntity = null;
				}
			}

		}
	}

	public boolean checkIfAABBIsClear(AxisAlignedBB axisalignedbb) {
		List list = this.getEntitiesWithinAABBExcludingEntity((Entity)null, axisalignedbb);

		for(int i = 0; i < list.size(); ++i) {
			Entity entity = (Entity)list.get(i);
			if(!entity.isDead && entity.preventEntitySpawning) {
				return false;
			}
		}

		return true;
	}

	public boolean getIsAnyLiquid(AxisAlignedBB axisalignedbb) {
		int i = MathHelper.floor_double(axisalignedbb.minX);
		int j = MathHelper.floor_double(axisalignedbb.maxX + 1.0D);
		int k = MathHelper.floor_double(axisalignedbb.minY);
		int l = MathHelper.floor_double(axisalignedbb.maxY + 1.0D);
		int i1 = MathHelper.floor_double(axisalignedbb.minZ);
		int j1 = MathHelper.floor_double(axisalignedbb.maxZ + 1.0D);
		if(axisalignedbb.minX < 0.0D) {
			--i;
		}

		if(axisalignedbb.minY < 0.0D) {
			--k;
		}

		if(axisalignedbb.minZ < 0.0D) {
			--i1;
		}

		for(int k1 = i; k1 < j; ++k1) {
			for(int l1 = k; l1 < l; ++l1) {
				for(int i2 = i1; i2 < j1; ++i2) {
					Block block = Block.blocksList[this.getBlockId(k1, l1, i2)];
					if(block != null && block.blockMaterial.getIsLiquid()) {
						return true;
					}
				}
			}
		}

		return false;
	}

	public boolean isBoundingBoxBurning(AxisAlignedBB axisalignedbb) {
		int i = MathHelper.floor_double(axisalignedbb.minX);
		int j = MathHelper.floor_double(axisalignedbb.maxX + 1.0D);
		int k = MathHelper.floor_double(axisalignedbb.minY);
		int l = MathHelper.floor_double(axisalignedbb.maxY + 1.0D);
		int i1 = MathHelper.floor_double(axisalignedbb.minZ);
		int j1 = MathHelper.floor_double(axisalignedbb.maxZ + 1.0D);
		if(this.checkChunksExist(i, k, i1, j, l, j1)) {
			for(int k1 = i; k1 < j; ++k1) {
				for(int l1 = k; l1 < l; ++l1) {
					for(int i2 = i1; i2 < j1; ++i2) {
						int j2 = this.getBlockId(k1, l1, i2);
						if(j2 == Block.fire.blockID || j2 == Block.lavaMoving.blockID || j2 == Block.lavaStill.blockID) {
							return true;
						}

						if(j2 > 0 && Block.blocksList[j2].isBlockBurning(this, k1, l1, i2)) {
							return true;
						}
					}
				}
			}
		}

		return false;
	}

	public boolean handleMaterialAcceleration(AxisAlignedBB axisalignedbb, Material material, Entity entity) {
		int i = MathHelper.floor_double(axisalignedbb.minX);
		int j = MathHelper.floor_double(axisalignedbb.maxX + 1.0D);
		int k = MathHelper.floor_double(axisalignedbb.minY);
		int l = MathHelper.floor_double(axisalignedbb.maxY + 1.0D);
		int i1 = MathHelper.floor_double(axisalignedbb.minZ);
		int j1 = MathHelper.floor_double(axisalignedbb.maxZ + 1.0D);
		if(!this.checkChunksExist(i, k, i1, j, l, j1)) {
			return false;
		} else {
			boolean flag = false;
			Vec3D vec3d = Vec3D.createVector(0.0D, 0.0D, 0.0D);

			for(int d = i; d < j; ++d) {
				for(int l1 = k; l1 < l; ++l1) {
					for(int i2 = i1; i2 < j1; ++i2) {
						Block block = Block.blocksList[this.getBlockId(d, l1, i2)];
						if(block != null && block.blockMaterial == material) {
							double d1 = (double)((float)(l1 + 1) - BlockFluid.getPercentAir(this.getBlockMetadata(d, l1, i2)));
							if((double)l >= d1) {
								flag = true;
								block.velocityToAddToEntity(this, d, l1, i2, entity, vec3d);
							}
						}
					}
				}
			}

			if(vec3d.lengthVector() > 0.0D) {
				vec3d = vec3d.normalize();
				double var18 = 0.014D;
				entity.motionX += vec3d.xCoord * var18;
				entity.motionY += vec3d.yCoord * var18;
				entity.motionZ += vec3d.zCoord * var18;
			}

			return flag;
		}
	}

	public boolean isMaterialInBB(AxisAlignedBB axisalignedbb, Material material) {
		int i = MathHelper.floor_double(axisalignedbb.minX);
		int j = MathHelper.floor_double(axisalignedbb.maxX + 1.0D);
		int k = MathHelper.floor_double(axisalignedbb.minY);
		int l = MathHelper.floor_double(axisalignedbb.maxY + 1.0D);
		int i1 = MathHelper.floor_double(axisalignedbb.minZ);
		int j1 = MathHelper.floor_double(axisalignedbb.maxZ + 1.0D);

		for(int k1 = i; k1 < j; ++k1) {
			for(int l1 = k; l1 < l; ++l1) {
				for(int i2 = i1; i2 < j1; ++i2) {
					Block block = Block.blocksList[this.getBlockId(k1, l1, i2)];
					if(block != null && block.blockMaterial == material) {
						return true;
					}
				}
			}
		}

		return false;
	}

	public boolean isAABBInMaterial(AxisAlignedBB axisalignedbb, Material material) {
		int i = MathHelper.floor_double(axisalignedbb.minX);
		int j = MathHelper.floor_double(axisalignedbb.maxX + 1.0D);
		int k = MathHelper.floor_double(axisalignedbb.minY);
		int l = MathHelper.floor_double(axisalignedbb.maxY + 1.0D);
		int i1 = MathHelper.floor_double(axisalignedbb.minZ);
		int j1 = MathHelper.floor_double(axisalignedbb.maxZ + 1.0D);

		for(int k1 = i; k1 < j; ++k1) {
			for(int l1 = k; l1 < l; ++l1) {
				for(int i2 = i1; i2 < j1; ++i2) {
					Block block = Block.blocksList[this.getBlockId(k1, l1, i2)];
					if(block != null && block.blockMaterial == material) {
						int j2 = this.getBlockMetadata(k1, l1, i2);
						double d = (double)(l1 + 1);
						if(j2 < 8) {
							d = (double)(l1 + 1) - (double)j2 / 8.0D;
						}

						if(d >= axisalignedbb.minY) {
							return true;
						}
					}
				}
			}
		}

		return false;
	}

	public Explosion createExplosion(Entity entity, double d, double d1, double d2, float f) {
		return this.newExplosion(entity, d, d1, d2, f, false);
	}

	public Explosion newExplosion(Entity entity, double d, double d1, double d2, float f, boolean flag) {
		Explosion explosion = new Explosion(this, entity, d, d1, d2, f);
		explosion.isFlaming = flag;
		explosion.doExplosionA();
		explosion.doExplosionB(true);
		return explosion;
	}

	public float func_675_a(Vec3D vec3d, AxisAlignedBB axisalignedbb) {
		double d = 1.0D / ((axisalignedbb.maxX - axisalignedbb.minX) * 2.0D + 1.0D);
		double d1 = 1.0D / ((axisalignedbb.maxY - axisalignedbb.minY) * 2.0D + 1.0D);
		double d2 = 1.0D / ((axisalignedbb.maxZ - axisalignedbb.minZ) * 2.0D + 1.0D);
		int i = 0;
		int j = 0;

		for(float f = 0.0F; f <= 1.0F; f = (float)((double)f + d)) {
			for(float f1 = 0.0F; f1 <= 1.0F; f1 = (float)((double)f1 + d1)) {
				for(float f2 = 0.0F; f2 <= 1.0F; f2 = (float)((double)f2 + d2)) {
					double d3 = axisalignedbb.minX + (axisalignedbb.maxX - axisalignedbb.minX) * (double)f;
					double d4 = axisalignedbb.minY + (axisalignedbb.maxY - axisalignedbb.minY) * (double)f1;
					double d5 = axisalignedbb.minZ + (axisalignedbb.maxZ - axisalignedbb.minZ) * (double)f2;
					if(this.rayTraceBlocks(Vec3D.createVector(d3, d4, d5), vec3d) == null) {
						++i;
					}

					++j;
				}
			}
		}

		return (float)i / (float)j;
	}

	public void onBlockHit(EntityPlayer entityplayer, int i, int j, int k, int l) {
		if(l == 0) {
			--j;
		}

		if(l == 1) {
			++j;
		}

		if(l == 2) {
			--k;
		}

		if(l == 3) {
			++k;
		}

		if(l == 4) {
			--i;
		}

		if(l == 5) {
			++i;
		}

		if(this.getBlockId(i, j, k) == Block.fire.blockID) {
			this.func_28107_a(entityplayer, 1004, i, j, k, 0);
			this.setBlockWithNotify(i, j, k, 0);
		}

	}

	public Entity func_4085_a(Class class1) {
		return null;
	}

	public String func_687_d() {
		return "All: " + this.loadedEntityList.size();
	}

	public String func_21119_g() {
		return this.chunkProvider.makeString();
	}

	public TileEntity getBlockTileEntity(int i, int j, int k) {
		Chunk chunk = this.getChunkFromChunkCoords(i >> 4, k >> 4);
		return chunk != null ? chunk.getChunkBlockTileEntity(i & 15, j, k & 15) : null;
	}

	public void setBlockTileEntity(int i, int j, int k, TileEntity tileentity) {
		if(!tileentity.func_31006_g()) {
			if(this.field_31055_L) {
				tileentity.xCoord = i;
				tileentity.yCoord = j;
				tileentity.zCoord = k;
				this.field_30900_E.add(tileentity);
			} else {
				this.loadedTileEntityList.add(tileentity);
				Chunk chunk = this.getChunkFromChunkCoords(i >> 4, k >> 4);
				if(chunk != null) {
					chunk.setChunkBlockTileEntity(i & 15, j, k & 15, tileentity);
				}
			}
		}

	}

	public void removeBlockTileEntity(int i, int j, int k) {
		TileEntity tileentity = this.getBlockTileEntity(i, j, k);
		if(tileentity != null && this.field_31055_L) {
			tileentity.func_31005_i();
		} else {
			if(tileentity != null) {
				this.loadedTileEntityList.remove(tileentity);
			}

			Chunk chunk = this.getChunkFromChunkCoords(i >> 4, k >> 4);
			if(chunk != null) {
				chunk.removeChunkBlockTileEntity(i & 15, j, k & 15);
			}
		}

	}

	public boolean isBlockOpaqueCube(int i, int j, int k) {
		Block block = Block.blocksList[this.getBlockId(i, j, k)];
		return block == null ? false : block.isOpaqueCube();
	}

	public boolean isBlockNormalCube(int i, int j, int k) {
		Block block = Block.blocksList[this.getBlockId(i, j, k)];
		return block == null ? false : block.isBlockNormalCube(this, i, j, k);
	}

	public boolean isBlockSolidOnSide(int i, int j, int k, int l) {
		Block block = Block.blocksList[this.getBlockId(i, j, k)];
		return block == null ? false : block.isBlockSolidOnSide(this, i, j, k, l);
	}

	public void saveWorldIndirectly(IProgressUpdate iprogressupdate) {
		this.saveWorld(true, iprogressupdate);
	}

	public boolean updatingLighting() {
		if(this.lightingUpdatesCounter >= 50) {
			return false;
		} else {
			++this.lightingUpdatesCounter;

			try {
				int i = 500;

				boolean flag1;
				boolean var4;
				while(this.lightingToUpdate.size() > 0) {
					--i;
					if(i <= 0) {
						flag1 = true;
						var4 = flag1;
						return var4;
					}

					((MetadataChunkBlock)this.lightingToUpdate.remove(this.lightingToUpdate.size() - 1)).func_4127_a(this);
				}

				flag1 = false;
				var4 = flag1;
				return var4;
			} finally {
				--this.lightingUpdatesCounter;
			}
		}
	}

	public void scheduleLightingUpdate(EnumSkyBlock enumskyblock, int i, int j, int k, int l, int i1, int j1) {
		this.scheduleLightingUpdate_do(enumskyblock, i, j, k, l, i1, j1, true);
	}

	public void scheduleLightingUpdate_do(EnumSkyBlock enumskyblock, int i, int j, int k, int l, int i1, int j1, boolean flag) {
		if(!this.worldProvider.hasNoSky || enumskyblock != EnumSkyBlock.Sky) {
			++lightingUpdatesScheduled;

			try {
				if(lightingUpdatesScheduled == 50) {
					return;
				}

				int k1 = (l + i) / 2;
				int l1 = (j1 + k) / 2;
				if(this.blockExists(k1, 64, l1)) {
					if(this.getChunkFromBlockCoords(k1, l1).func_21167_h()) {
						return;
					}

					int i2 = this.lightingToUpdate.size();
					int k2;
					if(flag) {
						k2 = 5;
						if(k2 > i2) {
							k2 = i2;
						}

						for(int l2 = 0; l2 < k2; ++l2) {
							MetadataChunkBlock metadatachunkblock = (MetadataChunkBlock)this.lightingToUpdate.get(this.lightingToUpdate.size() - l2 - 1);
							if(metadatachunkblock.field_1299_a == enumskyblock && metadatachunkblock.func_866_a(i, j, k, l, i1, j1)) {
								return;
							}
						}
					}

					this.lightingToUpdate.add(new MetadataChunkBlock(enumskyblock, i, j, k, l, i1, j1));
					k2 = 1000000;
					if(this.lightingToUpdate.size() > 1000000) {
						System.out.println("More than " + k2 + " updates, aborting lighting updates");
						this.lightingToUpdate.clear();
					}

					return;
				}
			} finally {
				--lightingUpdatesScheduled;
			}

		}
	}

	public void calculateInitialSkylight() {
		int i = this.calculateSkylightSubtracted(1.0F);
		if(i != this.skylightSubtracted) {
			this.skylightSubtracted = i;
		}

	}

	public void setAllowedMobSpawns(boolean flag, boolean flag1) {
		this.spawnHostileMobs = flag;
		this.spawnPeacefulMobs = flag1;
	}

	public void tick() {
		this.updateWeather();
		long l1;
		if(this.isAllPlayersFullyAsleep()) {
			boolean i = false;
			if(this.spawnHostileMobs && this.difficultySetting >= 1) {
				i = SpawnerAnimals.performSleepSpawning(this, this.playerEntities);
			}

			if(!i) {
				l1 = this.worldInfo.getWorldTime() + 24000L;
				this.worldInfo.setWorldTime(l1 - l1 % 24000L);
				this.wakeUpAllPlayers();
			}
		}

		SpawnerAnimals.performSpawning(this, this.spawnHostileMobs, this.spawnPeacefulMobs);
		this.chunkProvider.unload100OldestChunks();
		int var4 = this.calculateSkylightSubtracted(1.0F);
		if(var4 != this.skylightSubtracted) {
			this.skylightSubtracted = var4;

			for(int var5 = 0; var5 < this.worldAccesses.size(); ++var5) {
				((IWorldAccess)this.worldAccesses.get(var5)).updateAllRenderers();
			}
		}

		l1 = this.worldInfo.getWorldTime() + 1L;
		if(l1 % (long)this.autosavePeriod == 0L) {
			this.saveWorld(false, (IProgressUpdate)null);
		}

		this.worldInfo.setWorldTime(l1);
		this.TickUpdates(false);
		this.updateBlocksAndPlayCaveSounds();
	}

	private void func_27163_E() {
		if(this.worldInfo.getRaining()) {
			this.rainingStrength = 1.0F;
			if(this.worldInfo.getThundering()) {
				this.thunderingStrength = 1.0F;
			}
		}

	}

	protected void updateWeather() {
		if(!this.worldProvider.hasNoSky) {
			if(this.field_27168_F > 0) {
				--this.field_27168_F;
			}

			int i = this.worldInfo.getThunderTime();
			if(i <= 0) {
				if(this.worldInfo.getThundering()) {
					this.worldInfo.setThunderTime(this.rand.nextInt(12000) + 3600);
				} else {
					this.worldInfo.setThunderTime(this.rand.nextInt(168000) + 12000);
				}
			} else {
				--i;
				this.worldInfo.setThunderTime(i);
				if(i <= 0) {
					this.worldInfo.setThundering(!this.worldInfo.getThundering());
				}
			}

			int j = this.worldInfo.getRainTime();
			if(j <= 0) {
				if(this.worldInfo.getRaining()) {
					this.worldInfo.setRainTime(this.rand.nextInt(12000) + 12000);
				} else {
					this.worldInfo.setRainTime(this.rand.nextInt(168000) + 12000);
				}
			} else {
				--j;
				this.worldInfo.setRainTime(j);
				if(j <= 0) {
					this.worldInfo.setRaining(!this.worldInfo.getRaining());
				}
			}

			this.prevRainingStrength = this.rainingStrength;
			if(this.worldInfo.getRaining()) {
				this.rainingStrength = (float)((double)this.rainingStrength + 0.01D);
			} else {
				this.rainingStrength = (float)((double)this.rainingStrength - 0.01D);
			}

			if(this.rainingStrength < 0.0F) {
				this.rainingStrength = 0.0F;
			}

			if(this.rainingStrength > 1.0F) {
				this.rainingStrength = 1.0F;
			}

			this.prevThunderingStrength = this.thunderingStrength;
			if(this.worldInfo.getThundering()) {
				this.thunderingStrength = (float)((double)this.thunderingStrength + 0.01D);
			} else {
				this.thunderingStrength = (float)((double)this.thunderingStrength - 0.01D);
			}

			if(this.thunderingStrength < 0.0F) {
				this.thunderingStrength = 0.0F;
			}

			if(this.thunderingStrength > 1.0F) {
				this.thunderingStrength = 1.0F;
			}

		}
	}

	private void stopPrecipitation() {
		this.worldInfo.setRainTime(0);
		this.worldInfo.setRaining(false);
		this.worldInfo.setThunderTime(0);
		this.worldInfo.setThundering(false);
	}

	protected void updateBlocksAndPlayCaveSounds() {
		this.positionsToUpdate.clear();

		int k;
		int i1;
		int j2;
		int k3;
		for(int iterator = 0; iterator < this.playerEntities.size(); ++iterator) {
			EntityPlayer chunkcoordintpair = (EntityPlayer)this.playerEntities.get(iterator);
			k = MathHelper.floor_double(chunkcoordintpair.posX / 16.0D);
			i1 = MathHelper.floor_double(chunkcoordintpair.posZ / 16.0D);
			byte chunk = 9;

			for(j2 = -chunk; j2 <= chunk; ++j2) {
				for(k3 = -chunk; k3 <= chunk; ++k3) {
					this.positionsToUpdate.add(new ChunkCoordIntPair(j2 + k, k3 + i1));
				}
			}
		}

		if(this.soundCounter > 0) {
			--this.soundCounter;
		}

		Iterator var12 = this.positionsToUpdate.iterator();

		while(var12.hasNext()) {
			ChunkCoordIntPair var13 = (ChunkCoordIntPair)var12.next();
			k = var13.chunkXPos * 16;
			i1 = var13.chunkZPos * 16;
			Chunk var14 = this.getChunkFromChunkCoords(var13.chunkXPos, var13.chunkZPos);
			int k4;
			int k5;
			int j6;
			if(this.soundCounter == 0) {
				this.field_9437_g = this.field_9437_g * 3 + 1013904223;
				j2 = this.field_9437_g >> 2;
				k3 = j2 & 15;
				k4 = j2 >> 8 & 15;
				k5 = j2 >> 16 & 127;
				j6 = var14.getBlockID(k3, k5, k4);
				k3 += k;
				k4 += i1;
				if(j6 == 0 && this.getFullBlockLightValue(k3, k5, k4) <= this.rand.nextInt(8) && this.getSavedLightValue(EnumSkyBlock.Sky, k3, k5, k4) <= 0) {
					EntityPlayer l6 = this.getClosestPlayer((double)k3 + 0.5D, (double)k5 + 0.5D, (double)k4 + 0.5D, 8.0D);
					if(l6 != null && l6.getDistanceSq((double)k3 + 0.5D, (double)k5 + 0.5D, (double)k4 + 0.5D) > 4.0D) {
						this.playSoundEffect((double)k3 + 0.5D, (double)k5 + 0.5D, (double)k4 + 0.5D, "ambient.cave.cave", 0.7F, 0.8F + this.rand.nextFloat() * 0.2F);
						this.soundCounter = this.rand.nextInt(12000) + 6000;
					}
				}
			}

			if(this.rand.nextInt(100000) == 0 && this.func_27161_C() && this.func_27160_B()) {
				this.field_9437_g = this.field_9437_g * 3 + 1013904223;
				j2 = this.field_9437_g >> 2;
				k3 = k + (j2 & 15);
				k4 = i1 + (j2 >> 8 & 15);
				k5 = this.findTopSolidBlock(k3, k4);
				if(this.canBlockBeRainedOn(k3, k5, k4)) {
					this.addWeatherEffect(new EntityLightningBolt(this, (double)k3, (double)k5, (double)k4));
					this.field_27168_F = 2;
				}
			}

			int var15;
			if(this.rand.nextInt(16) == 0) {
				this.field_9437_g = this.field_9437_g * 3 + 1013904223;
				j2 = this.field_9437_g >> 2;
				k3 = j2 & 15;
				k4 = j2 >> 8 & 15;
				k5 = this.findTopSolidBlock(k3 + k, k4 + i1);
				if(this.getWorldChunkManager().getBiomeGenAt(k3 + k, k4 + i1).getEnableSnow() && k5 >= 0 && k5 < 128 && var14.getSavedLightValue(EnumSkyBlock.Block, k3, k5, k4) < 10) {
					j6 = var14.getBlockID(k3, k5 - 1, k4);
					var15 = var14.getBlockID(k3, k5, k4);
					if(this.func_27161_C() && var15 == 0 && Block.snow.canPlaceBlockAt(this, k3 + k, k5, k4 + i1) && j6 != 0 && j6 != Block.ice.blockID && Block.blocksList[j6].blockMaterial.getIsSolid()) {
						this.setBlockWithNotify(k3 + k, k5, k4 + i1, Block.snow.blockID);
					}

					if(j6 == Block.waterStill.blockID && var14.getBlockMetadata(k3, k5 - 1, k4) == 0) {
						this.setBlockWithNotify(k3 + k, k5 - 1, k4 + i1, Block.ice.blockID);
					}
				}
			}

			for(j2 = 0; j2 < 80; ++j2) {
				this.field_9437_g = this.field_9437_g * 3 + 1013904223;
				k3 = this.field_9437_g >> 2;
				k4 = k3 & 15;
				k5 = k3 >> 8 & 15;
				j6 = k3 >> 16 & 127;
				var15 = var14.blocks[k4 << 11 | k5 << 7 | j6] & 255;
				if(Block.tickOnLoad[var15]) {
					Block.blocksList[var15].updateTick(this, k4 + k, j6, k5 + i1, this.rand);
				}
			}
		}

	}

	public boolean TickUpdates(boolean flag) {
		int i = this.scheduledTickTreeSet.size();
		if(i != this.scheduledTickSet.size()) {
			throw new IllegalStateException("TickNextTick list out of synch");
		} else {
			if(i > 1000) {
				i = 1000;
			}

			for(int j = 0; j < i; ++j) {
				NextTickListEntry nextticklistentry = (NextTickListEntry)this.scheduledTickTreeSet.first();
				if(!flag && nextticklistentry.scheduledTime > this.worldInfo.getWorldTime()) {
					break;
				}

				this.scheduledTickTreeSet.remove(nextticklistentry);
				this.scheduledTickSet.remove(nextticklistentry);
				byte byte0 = 8;
				if(this.checkChunksExist(nextticklistentry.xCoord - byte0, nextticklistentry.yCoord - byte0, nextticklistentry.zCoord - byte0, nextticklistentry.xCoord + byte0, nextticklistentry.yCoord + byte0, nextticklistentry.zCoord + byte0)) {
					int k = this.getBlockId(nextticklistentry.xCoord, nextticklistentry.yCoord, nextticklistentry.zCoord);
					if(k == nextticklistentry.blockID && k > 0) {
						Block.blocksList[k].updateTick(this, nextticklistentry.xCoord, nextticklistentry.yCoord, nextticklistentry.zCoord, this.rand);
					}
				}
			}

			return this.scheduledTickTreeSet.size() != 0;
		}
	}

	public void randomDisplayUpdates(int i, int j, int k) {
		byte byte0 = 16;
		Random random = new Random();

		for(int l = 0; l < 1000; ++l) {
			int i1 = i + this.rand.nextInt(byte0) - this.rand.nextInt(byte0);
			int j1 = j + this.rand.nextInt(byte0) - this.rand.nextInt(byte0);
			int k1 = k + this.rand.nextInt(byte0) - this.rand.nextInt(byte0);
			int l1 = this.getBlockId(i1, j1, k1);
			if(l1 > 0) {
				Block.blocksList[l1].randomDisplayTick(this, i1, j1, k1, random);
			}
		}

	}

	public List getEntitiesWithinAABBExcludingEntity(Entity entity, AxisAlignedBB axisalignedbb) {
		this.field_1012_M.clear();
		int i = MathHelper.floor_double((axisalignedbb.minX - 2.0D) / 16.0D);
		int j = MathHelper.floor_double((axisalignedbb.maxX + 2.0D) / 16.0D);
		int k = MathHelper.floor_double((axisalignedbb.minZ - 2.0D) / 16.0D);
		int l = MathHelper.floor_double((axisalignedbb.maxZ + 2.0D) / 16.0D);

		for(int i1 = i; i1 <= j; ++i1) {
			for(int j1 = k; j1 <= l; ++j1) {
				if(this.chunkExists(i1, j1)) {
					this.getChunkFromChunkCoords(i1, j1).getEntitiesWithinAABBForEntity(entity, axisalignedbb, this.field_1012_M);
				}
			}
		}

		return this.field_1012_M;
	}

	public List getEntitiesWithinAABB(Class class1, AxisAlignedBB axisalignedbb) {
		int i = MathHelper.floor_double((axisalignedbb.minX - 2.0D) / 16.0D);
		int j = MathHelper.floor_double((axisalignedbb.maxX + 2.0D) / 16.0D);
		int k = MathHelper.floor_double((axisalignedbb.minZ - 2.0D) / 16.0D);
		int l = MathHelper.floor_double((axisalignedbb.maxZ + 2.0D) / 16.0D);
		ArrayList arraylist = new ArrayList();

		for(int i1 = i; i1 <= j; ++i1) {
			for(int j1 = k; j1 <= l; ++j1) {
				if(this.chunkExists(i1, j1)) {
					this.getChunkFromChunkCoords(i1, j1).getEntitiesOfTypeWithinAAAB(class1, axisalignedbb, arraylist);
				}
			}
		}

		return arraylist;
	}

	public List getLoadedEntityList() {
		return this.loadedEntityList;
	}

	public void func_698_b(int i, int j, int k, TileEntity tileentity) {
		if(this.blockExists(i, j, k)) {
			this.getChunkFromBlockCoords(i, k).setChunkModified();
		}

		for(int l = 0; l < this.worldAccesses.size(); ++l) {
			((IWorldAccess)this.worldAccesses.get(l)).doNothingWithTileEntity(i, j, k, tileentity);
		}

	}

	public int countEntities(Class class1) {
		int i = 0;

		for(int j = 0; j < this.loadedEntityList.size(); ++j) {
			Entity entity = (Entity)this.loadedEntityList.get(j);
			if(class1.isAssignableFrom(entity.getClass())) {
				++i;
			}
		}

		return i;
	}

	public void func_636_a(List list) {
		this.loadedEntityList.addAll(list);

		for(int i = 0; i < list.size(); ++i) {
			this.obtainEntitySkin((Entity)list.get(i));
		}

	}

	public void func_632_b(List list) {
		this.unloadedEntityList.addAll(list);
	}

	public void func_656_j() {
		while(this.chunkProvider.unload100OldestChunks()) {
		}

	}

	public boolean canBlockBePlacedAt(int i, int j, int k, int l, boolean flag, int i1) {
		int j1 = this.getBlockId(j, k, l);
		Block block = Block.blocksList[j1];
		Block block1 = Block.blocksList[i];
		AxisAlignedBB axisalignedbb = block1.getCollisionBoundingBoxFromPool(this, j, k, l);
		if(flag) {
			axisalignedbb = null;
		}

		if(axisalignedbb != null && !this.checkIfAABBIsClear(axisalignedbb)) {
			return false;
		} else {
			if(block == Block.waterMoving || block == Block.waterStill || block == Block.lavaMoving || block == Block.lavaStill || block == Block.fire || block == Block.snow) {
				block = null;
			}

			if(block != null && block.isBlockReplaceable(this, j, k, l)) {
				block = null;
			}

			return i > 0 && block == null && block1.canPlaceBlockOnSide(this, j, k, l, i1);
		}
	}

	public PathEntity getPathToEntity(Entity entity, Entity entity1, float f) {
		int i = MathHelper.floor_double(entity.posX);
		int j = MathHelper.floor_double(entity.posY);
		int k = MathHelper.floor_double(entity.posZ);
		int l = (int)(f + 16.0F);
		int i1 = i - l;
		int j1 = j - l;
		int k1 = k - l;
		int l1 = i + l;
		int i2 = j + l;
		int j2 = k + l;
		ChunkCache chunkcache = new ChunkCache(this, i1, j1, k1, l1, i2, j2);
		return (new Pathfinder(chunkcache)).createEntityPathTo(entity, entity1, f);
	}

	public PathEntity getEntityPathToXYZ(Entity entity, int i, int j, int k, float f) {
		int l = MathHelper.floor_double(entity.posX);
		int i1 = MathHelper.floor_double(entity.posY);
		int j1 = MathHelper.floor_double(entity.posZ);
		int k1 = (int)(f + 8.0F);
		int l1 = l - k1;
		int i2 = i1 - k1;
		int j2 = j1 - k1;
		int k2 = l + k1;
		int l2 = i1 + k1;
		int i3 = j1 + k1;
		ChunkCache chunkcache = new ChunkCache(this, l1, i2, j2, k2, l2, i3);
		return (new Pathfinder(chunkcache)).createEntityPathTo(entity, i, j, k, f);
	}

	public boolean isBlockProvidingPowerTo(int i, int j, int k, int l) {
		int i1 = this.getBlockId(i, j, k);
		return i1 == 0 ? false : Block.blocksList[i1].isIndirectlyPoweringTo(this, i, j, k, l);
	}

	public boolean isBlockGettingPowered(int i, int j, int k) {
		return this.isBlockProvidingPowerTo(i, j - 1, k, 0) ? true : (this.isBlockProvidingPowerTo(i, j + 1, k, 1) ? true : (this.isBlockProvidingPowerTo(i, j, k - 1, 2) ? true : (this.isBlockProvidingPowerTo(i, j, k + 1, 3) ? true : (this.isBlockProvidingPowerTo(i - 1, j, k, 4) ? true : this.isBlockProvidingPowerTo(i + 1, j, k, 5)))));
	}

	public boolean isBlockIndirectlyProvidingPowerTo(int i, int j, int k, int l) {
		if(this.isBlockNormalCube(i, j, k)) {
			return this.isBlockGettingPowered(i, j, k);
		} else {
			int i1 = this.getBlockId(i, j, k);
			return i1 == 0 ? false : Block.blocksList[i1].isPoweringTo(this, i, j, k, l);
		}
	}

	public boolean isBlockIndirectlyGettingPowered(int i, int j, int k) {
		return this.isBlockIndirectlyProvidingPowerTo(i, j - 1, k, 0) ? true : (this.isBlockIndirectlyProvidingPowerTo(i, j + 1, k, 1) ? true : (this.isBlockIndirectlyProvidingPowerTo(i, j, k - 1, 2) ? true : (this.isBlockIndirectlyProvidingPowerTo(i, j, k + 1, 3) ? true : (this.isBlockIndirectlyProvidingPowerTo(i - 1, j, k, 4) ? true : this.isBlockIndirectlyProvidingPowerTo(i + 1, j, k, 5)))));
	}

	public EntityPlayer getClosestPlayerToEntity(Entity entity, double d) {
		return this.getClosestPlayer(entity.posX, entity.posY, entity.posZ, d);
	}

	public EntityPlayer getClosestPlayer(double d, double d1, double d2, double d3) {
		double d4 = -1.0D;
		EntityPlayer entityplayer = null;

		for(int i = 0; i < this.playerEntities.size(); ++i) {
			EntityPlayer entityplayer1 = (EntityPlayer)this.playerEntities.get(i);
			double d5 = entityplayer1.getDistanceSq(d, d1, d2);
			if((d3 < 0.0D || d5 < d3 * d3) && (d4 == -1.0D || d5 < d4)) {
				d4 = d5;
				entityplayer = entityplayer1;
			}
		}

		return entityplayer;
	}

	public EntityPlayer getPlayerEntityByName(String s) {
		for(int i = 0; i < this.playerEntities.size(); ++i) {
			if(s.equals(((EntityPlayer)this.playerEntities.get(i)).username)) {
				return (EntityPlayer)this.playerEntities.get(i);
			}
		}

		return null;
	}

	public void setChunkData(int i, int j, int k, int l, int i1, int j1, byte[] abyte0) {
		int k1 = i >> 4;
		int l1 = k >> 4;
		int i2 = i + l - 1 >> 4;
		int j2 = k + j1 - 1 >> 4;
		int k2 = 0;
		int l2 = j;
		int i3 = j + i1;
		if(j < 0) {
			l2 = 0;
		}

		if(i3 > 128) {
			i3 = 128;
		}

		for(int j3 = k1; j3 <= i2; ++j3) {
			int k3 = i - j3 * 16;
			int l3 = i + l - j3 * 16;
			if(k3 < 0) {
				k3 = 0;
			}

			if(l3 > 16) {
				l3 = 16;
			}

			for(int i4 = l1; i4 <= j2; ++i4) {
				int j4 = k - i4 * 16;
				int k4 = k + j1 - i4 * 16;
				if(j4 < 0) {
					j4 = 0;
				}

				if(k4 > 16) {
					k4 = 16;
				}

				k2 = this.getChunkFromChunkCoords(j3, i4).setChunkData(abyte0, k3, l2, j4, l3, i3, k4, k2);
				this.markBlocksDirty(j3 * 16 + k3, l2, i4 * 16 + j4, j3 * 16 + l3, i3, i4 * 16 + k4);
			}
		}

	}

	public void sendQuittingDisconnectingPacket() {
	}

	public void checkSessionLock() {
		this.saveHandler.func_22150_b();
	}

	public void setWorldTime(long l) {
		this.worldInfo.setWorldTime(l);
	}

	public long getRandomSeed() {
		return this.worldInfo.getRandomSeed();
	}

	public long getWorldTime() {
		return this.worldInfo.getWorldTime();
	}

	public ChunkCoordinates getSpawnPoint() {
		return new ChunkCoordinates(this.worldInfo.getSpawnX(), this.worldInfo.getSpawnY(), this.worldInfo.getSpawnZ());
	}

	public void setSpawnPoint(ChunkCoordinates chunkcoordinates) {
		this.worldInfo.setSpawn(chunkcoordinates.x, chunkcoordinates.y, chunkcoordinates.z);
	}

	public void joinEntityInSurroundings(Entity entity) {
		int i = MathHelper.floor_double(entity.posX / 16.0D);
		int j = MathHelper.floor_double(entity.posZ / 16.0D);
		byte byte0 = 2;

		for(int k = i - byte0; k <= i + byte0; ++k) {
			for(int l = j - byte0; l <= j + byte0; ++l) {
				this.getChunkFromChunkCoords(k, l);
			}
		}

		if(!this.loadedEntityList.contains(entity)) {
			this.loadedEntityList.add(entity);
		}

	}

	public boolean func_6466_a(EntityPlayer entityplayer, int i, int j, int k) {
		return true;
	}

	public void func_9425_a(Entity entity, byte byte0) {
	}

	public void updateEntityList() {
		this.loadedEntityList.removeAll(this.unloadedEntityList);

		int k;
		Entity entity1;
		int i1;
		int k1;
		for(k = 0; k < this.unloadedEntityList.size(); ++k) {
			entity1 = (Entity)this.unloadedEntityList.get(k);
			i1 = entity1.chunkCoordX;
			k1 = entity1.chunkCoordZ;
			if(entity1.addedToChunk && this.chunkExists(i1, k1)) {
				this.getChunkFromChunkCoords(i1, k1).removeEntity(entity1);
			}
		}

		for(k = 0; k < this.unloadedEntityList.size(); ++k) {
			this.releaseEntitySkin((Entity)this.unloadedEntityList.get(k));
		}

		this.unloadedEntityList.clear();

		for(k = 0; k < this.loadedEntityList.size(); ++k) {
			entity1 = (Entity)this.loadedEntityList.get(k);
			if(entity1.ridingEntity != null) {
				if(!entity1.ridingEntity.isDead && entity1.ridingEntity.riddenByEntity == entity1) {
					continue;
				}

				entity1.ridingEntity.riddenByEntity = null;
				entity1.ridingEntity = null;
			}

			if(entity1.isDead) {
				i1 = entity1.chunkCoordX;
				k1 = entity1.chunkCoordZ;
				if(entity1.addedToChunk && this.chunkExists(i1, k1)) {
					this.getChunkFromChunkCoords(i1, k1).removeEntity(entity1);
				}

				this.loadedEntityList.remove(k--);
				this.releaseEntitySkin(entity1);
			}
		}

	}

	public IChunkProvider getIChunkProvider() {
		return this.chunkProvider;
	}

	public void playNoteAt(int i, int j, int k, int l, int i1) {
		int j1 = this.getBlockId(i, j, k);
		if(j1 > 0) {
			Block.blocksList[j1].playBlock(this, i, j, k, l, i1);
		}

	}

	public WorldInfo getWorldInfo() {
		return this.worldInfo;
	}

	public void updateAllPlayersSleepingFlag() {
		this.allPlayersSleeping = !this.playerEntities.isEmpty();
		Iterator iterator = this.playerEntities.iterator();

		while(iterator.hasNext()) {
			EntityPlayer entityplayer = (EntityPlayer)iterator.next();
			if(!entityplayer.isPlayerSleeping()) {
				this.allPlayersSleeping = false;
				break;
			}
		}

	}

	protected void wakeUpAllPlayers() {
		this.allPlayersSleeping = false;
		Iterator iterator = this.playerEntities.iterator();

		while(iterator.hasNext()) {
			EntityPlayer entityplayer = (EntityPlayer)iterator.next();
			if(entityplayer.isPlayerSleeping()) {
				entityplayer.wakeUpPlayer(false, false, true);
			}
		}

		this.stopPrecipitation();
	}

	public boolean isAllPlayersFullyAsleep() {
		if(this.allPlayersSleeping && !this.multiplayerWorld) {
			Iterator iterator = this.playerEntities.iterator();

			EntityPlayer entityplayer;
			do {
				if(!iterator.hasNext()) {
					return true;
				}

				entityplayer = (EntityPlayer)iterator.next();
			} while(entityplayer.isPlayerFullyAsleep());

			return false;
		} else {
			return false;
		}
	}

	public float func_27166_f(float f) {
		return (this.prevThunderingStrength + (this.thunderingStrength - this.prevThunderingStrength) * f) * this.func_27162_g(f);
	}

	public float func_27162_g(float f) {
		return this.prevRainingStrength + (this.rainingStrength - this.prevRainingStrength) * f;
	}

	public void func_27158_h(float f) {
		this.prevRainingStrength = f;
		this.rainingStrength = f;
	}

	public boolean func_27160_B() {
		return (double)this.func_27166_f(1.0F) > 0.9D;
	}

	public boolean func_27161_C() {
		return (double)this.func_27162_g(1.0F) > 0.2D;
	}

	public boolean canBlockBeRainedOn(int i, int j, int k) {
		if(!this.func_27161_C()) {
			return false;
		} else if(!this.canBlockSeeTheSky(i, j, k)) {
			return false;
		} else if(this.findTopSolidBlock(i, k) > j) {
			return false;
		} else {
			BiomeGenBase biomegenbase = this.getWorldChunkManager().getBiomeGenAt(i, k);
			return biomegenbase.getEnableSnow() ? false : biomegenbase.canSpawnLightningBolt();
		}
	}

	public void setItemData(String s, MapDataBase mapdatabase) {
		this.field_28108_z.setData(s, mapdatabase);
	}

	public MapDataBase loadItemData(Class class1, String s) {
		return this.field_28108_z.loadData(class1, s);
	}

	public int getUniqueDataId(String s) {
		return this.field_28108_z.getUniqueDataId(s);
	}

	public void func_28106_e(int i, int j, int k, int l, int i1) {
		this.func_28107_a((EntityPlayer)null, i, j, k, l, i1);
	}

	public void func_28107_a(EntityPlayer entityplayer, int i, int j, int k, int l, int i1) {
		for(int j1 = 0; j1 < this.worldAccesses.size(); ++j1) {
			((IWorldAccess)this.worldAccesses.get(j1)).func_28136_a(entityplayer, i, j, k, l, i1);
		}

	}
}
