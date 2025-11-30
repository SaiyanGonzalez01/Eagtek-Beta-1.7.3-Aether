package net.minecraft.src;



public class BlockRail extends Block {
	private final boolean isPowered;

	public static final boolean isRailBlockAt(World world, int i, int j, int k) {
		int l = world.getBlockId(i, j, k);
		return Block.blocksList[l] instanceof BlockRail;
	}

	public static final boolean isRailBlock(int i) {
		return Block.blocksList[i] instanceof BlockRail;
	}

	protected BlockRail(int i, int j, boolean flag) {
		super(i, j, Material.circuits);
		this.isPowered = flag;
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 2.0F / 16.0F, 1.0F);
	}

	public boolean getIsPowered() {
		return this.isPowered;
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int i, int j, int k) {
		return null;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public MovingObjectPosition collisionRayTrace(World world, int i, int j, int k, Vec3D vec3d, Vec3D vec3d1) {
		this.setBlockBoundsBasedOnState(world, i, j, k);
		return super.collisionRayTrace(world, i, j, k, vec3d, vec3d1);
	}

	public void setBlockBoundsBasedOnState(IBlockAccess iblockaccess, int i, int j, int k) {
		int l = iblockaccess.getBlockMetadata(i, j, k);
		if(l >= 2 && l <= 5) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 10.0F / 16.0F, 1.0F);
		} else {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 2.0F / 16.0F, 1.0F);
		}

	}

	public int getBlockTextureFromSideAndMetadata(int i, int j) {
		if(this.isPowered) {
			if(this.blockID == Block.railPowered.blockID && (j & 8) == 0) {
				return this.blockIndexInTexture - 16;
			}
		} else if(j >= 6) {
			return this.blockIndexInTexture - 16;
		}

		return this.blockIndexInTexture;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public int getRenderType() {
		return 9;
	}

	public int quantityDropped(Random random) {
		return 1;
	}

	public boolean canPlaceBlockAt(World world, int i, int j, int k) {
		return world.isBlockSolidOnSide(i, j - 1, k, 1);
	}

	public void onBlockAdded(World world, int i, int j, int k) {
		if(!world.multiplayerWorld) {
			this.func_4031_h(world, i, j, k, true);
		}

	}

	public void onNeighborBlockChange(World world, int i, int j, int k, int l) {
		if(!world.multiplayerWorld) {
			int i1 = world.getBlockMetadata(i, j, k);
			int j1 = i1;
			if(this.isPowered) {
				j1 = i1 & 7;
			}

			boolean flag = false;
			if(!world.isBlockSolidOnSide(i, j - 1, k, 1)) {
				flag = true;
			}

			if(j1 == 2 && !world.isBlockSolidOnSide(i + 1, j, k, 1)) {
				flag = true;
			}

			if(j1 == 3 && !world.isBlockSolidOnSide(i - 1, j, k, 1)) {
				flag = true;
			}

			if(j1 == 4 && !world.isBlockSolidOnSide(i, j, k - 1, 1)) {
				flag = true;
			}

			if(j1 == 5 && !world.isBlockSolidOnSide(i, j, k + 1, 1)) {
				flag = true;
			}

			if(flag) {
				this.dropBlockAsItem(world, i, j, k, world.getBlockMetadata(i, j, k));
				world.setBlockWithNotify(i, j, k, 0);
			} else if(this.blockID == Block.railPowered.blockID) {
				boolean flag1 = world.isBlockIndirectlyGettingPowered(i, j, k) || world.isBlockIndirectlyGettingPowered(i, j + 1, k);
				flag1 = flag1 || this.func_27044_a(world, i, j, k, i1, true, 0) || this.func_27044_a(world, i, j, k, i1, false, 0);
				boolean flag2 = false;
				if(flag1 && (i1 & 8) == 0) {
					world.setBlockMetadataWithNotify(i, j, k, j1 | 8);
					flag2 = true;
				} else if(!flag1 && (i1 & 8) != 0) {
					world.setBlockMetadataWithNotify(i, j, k, j1);
					flag2 = true;
				}

				if(flag2) {
					world.notifyBlocksOfNeighborChange(i, j - 1, k, this.blockID);
					if(j1 == 2 || j1 == 3 || j1 == 4 || j1 == 5) {
						world.notifyBlocksOfNeighborChange(i, j + 1, k, this.blockID);
					}
				}
			} else if(l > 0 && Block.blocksList[l].canProvidePower() && !this.isPowered && RailLogic.getNAdjacentTracks(new RailLogic(this, world, i, j, k)) == 3) {
				this.func_4031_h(world, i, j, k, false);
			}

		}
	}

	private void func_4031_h(World world, int i, int j, int k, boolean flag) {
		if(!world.multiplayerWorld) {
			(new RailLogic(this, world, i, j, k)).func_792_a(world.isBlockIndirectlyGettingPowered(i, j, k), flag);
		}
	}

	private boolean func_27044_a(World world, int i, int j, int k, int l, boolean flag, int i1) {
		if(i1 >= 8) {
			return false;
		} else {
			int j1 = l & 7;
			boolean flag1 = true;
			switch(j1) {
			case 0:
				if(flag) {
					++k;
				} else {
					--k;
				}
				break;
			case 1:
				if(flag) {
					--i;
				} else {
					++i;
				}
				break;
			case 2:
				if(flag) {
					--i;
				} else {
					++i;
					++j;
					flag1 = false;
				}

				j1 = 1;
				break;
			case 3:
				if(flag) {
					--i;
					++j;
					flag1 = false;
				} else {
					++i;
				}

				j1 = 1;
				break;
			case 4:
				if(flag) {
					++k;
				} else {
					--k;
					++j;
					flag1 = false;
				}

				j1 = 0;
				break;
			case 5:
				if(flag) {
					++k;
					++j;
					flag1 = false;
				} else {
					--k;
				}

				j1 = 0;
			}

			return this.func_27043_a(world, i, j, k, flag, i1, j1) ? true : flag1 && this.func_27043_a(world, i, j - 1, k, flag, i1, j1);
		}
	}

	private boolean func_27043_a(World world, int i, int j, int k, boolean flag, int l, int i1) {
		int j1 = world.getBlockId(i, j, k);
		if(j1 == Block.railPowered.blockID) {
			int k1 = world.getBlockMetadata(i, j, k);
			int l1 = k1 & 7;
			if(i1 == 1 && (l1 == 0 || l1 == 4 || l1 == 5)) {
				return false;
			}

			if(i1 == 0 && (l1 == 1 || l1 == 2 || l1 == 3)) {
				return false;
			}

			if((k1 & 8) != 0) {
				if(!world.isBlockIndirectlyGettingPowered(i, j, k) && !world.isBlockIndirectlyGettingPowered(i, j + 1, k)) {
					return this.func_27044_a(world, i, j, k, k1, flag, l + 1);
				}

				return true;
			}
		}

		return false;
	}

	public int getMobilityFlag() {
		return 0;
	}

	static boolean isPoweredBlockRail(BlockRail blockrail) {
		return blockrail.isPowered;
	}
}
