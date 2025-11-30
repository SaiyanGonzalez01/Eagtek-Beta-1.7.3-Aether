package net.minecraft.src;



public class BlockRedstoneRepeater extends Block {
	public static final double[] field_22024_a = new double[]{-0.0625D, 1.0D / 16.0D, 0.1875D, 0.3125D};
	private static final int[] field_22023_b = new int[]{1, 2, 3, 4};
	private final boolean isRepeaterPowered;

	protected BlockRedstoneRepeater(int i, boolean flag) {
		super(i, 6, Material.circuits);
		this.isRepeaterPowered = flag;
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 2.0F / 16.0F, 1.0F);
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public boolean canPlaceBlockAt(World world, int i, int j, int k) {
		return !world.isBlockSolidOnSide(i, j - 1, k, 1) ? false : super.canPlaceBlockAt(world, i, j, k);
	}

	public boolean canBlockStay(World world, int i, int j, int k) {
		return !world.isBlockSolidOnSide(i, j - 1, k, 1) ? false : super.canBlockStay(world, i, j, k);
	}

	public void updateTick(World world, int i, int j, int k, Random random) {
		int l = world.getBlockMetadata(i, j, k);
		boolean flag = this.func_22022_g(world, i, j, k, l);
		if(this.isRepeaterPowered && !flag) {
			world.setBlockAndMetadataWithNotify(i, j, k, Block.redstoneRepeaterIdle.blockID, l);
		} else if(!this.isRepeaterPowered) {
			world.setBlockAndMetadataWithNotify(i, j, k, Block.redstoneRepeaterActive.blockID, l);
			if(!flag) {
				int i1 = (l & 12) >> 2;
				world.scheduleBlockUpdate(i, j, k, Block.redstoneRepeaterActive.blockID, field_22023_b[i1] * 2);
			}
		}

	}

	public int getBlockTextureFromSideAndMetadata(int i, int j) {
		return i == 0 ? (!this.isRepeaterPowered ? 115 : 99) : (i == 1 ? (!this.isRepeaterPowered ? 131 : 147) : 5);
	}

	public boolean shouldSideBeRendered(IBlockAccess iblockaccess, int i, int j, int k, int l) {
		return l != 0 && l != 1;
	}

	public int getRenderType() {
		return 15;
	}

	public int getBlockTextureFromSide(int i) {
		return this.getBlockTextureFromSideAndMetadata(i, 0);
	}

	public boolean isIndirectlyPoweringTo(World world, int i, int j, int k, int l) {
		return this.isPoweringTo(world, i, j, k, l);
	}

	public boolean isPoweringTo(IBlockAccess iblockaccess, int i, int j, int k, int l) {
		if(!this.isRepeaterPowered) {
			return false;
		} else {
			int i1 = iblockaccess.getBlockMetadata(i, j, k) & 3;
			return i1 == 0 && l == 3 ? true : (i1 == 1 && l == 4 ? true : (i1 == 2 && l == 2 ? true : i1 == 3 && l == 5));
		}
	}

	public void onNeighborBlockChange(World world, int i, int j, int k, int l) {
		if(!this.canBlockStay(world, i, j, k)) {
			this.dropBlockAsItem(world, i, j, k, world.getBlockMetadata(i, j, k));
			world.setBlockWithNotify(i, j, k, 0);
		} else {
			int i1 = world.getBlockMetadata(i, j, k);
			boolean flag = this.func_22022_g(world, i, j, k, i1);
			int j1 = (i1 & 12) >> 2;
			if(this.isRepeaterPowered && !flag) {
				world.scheduleBlockUpdate(i, j, k, this.blockID, field_22023_b[j1] * 2);
			} else if(!this.isRepeaterPowered && flag) {
				world.scheduleBlockUpdate(i, j, k, this.blockID, field_22023_b[j1] * 2);
			}

		}
	}

	private boolean func_22022_g(World world, int i, int j, int k, int l) {
		int i1 = l & 3;
		switch(i1) {
		case 0:
			return world.isBlockIndirectlyProvidingPowerTo(i, j, k + 1, 3) || world.getBlockId(i, j, k + 1) == Block.redstoneWire.blockID && world.getBlockMetadata(i, j, k + 1) > 0;
		case 1:
			return world.isBlockIndirectlyProvidingPowerTo(i - 1, j, k, 4) || world.getBlockId(i - 1, j, k) == Block.redstoneWire.blockID && world.getBlockMetadata(i - 1, j, k) > 0;
		case 2:
			return world.isBlockIndirectlyProvidingPowerTo(i, j, k - 1, 2) || world.getBlockId(i, j, k - 1) == Block.redstoneWire.blockID && world.getBlockMetadata(i, j, k - 1) > 0;
		case 3:
			return world.isBlockIndirectlyProvidingPowerTo(i + 1, j, k, 5) || world.getBlockId(i + 1, j, k) == Block.redstoneWire.blockID && world.getBlockMetadata(i + 1, j, k) > 0;
		default:
			return false;
		}
	}

	public boolean blockActivated(World world, int i, int j, int k, EntityPlayer entityplayer) {
		int l = world.getBlockMetadata(i, j, k);
		int i1 = (l & 12) >> 2;
		i1 = i1 + 1 << 2 & 12;
		world.setBlockMetadataWithNotify(i, j, k, i1 | l & 3);
		return true;
	}

	public boolean canProvidePower() {
		return false;
	}

	public void onBlockPlacedBy(World world, int i, int j, int k, EntityLiving entityliving) {
		int l = ((MathHelper.floor_double((double)(entityliving.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3) + 2) % 4;
		world.setBlockMetadataWithNotify(i, j, k, l);
		boolean flag = this.func_22022_g(world, i, j, k, l);
		if(flag) {
			world.scheduleBlockUpdate(i, j, k, this.blockID, 1);
		}

	}

	public void onBlockAdded(World world, int i, int j, int k) {
		world.notifyBlocksOfNeighborChange(i + 1, j, k, this.blockID);
		world.notifyBlocksOfNeighborChange(i - 1, j, k, this.blockID);
		world.notifyBlocksOfNeighborChange(i, j, k + 1, this.blockID);
		world.notifyBlocksOfNeighborChange(i, j, k - 1, this.blockID);
		world.notifyBlocksOfNeighborChange(i, j - 1, k, this.blockID);
		world.notifyBlocksOfNeighborChange(i, j + 1, k, this.blockID);
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public int idDropped(int i, Random random) {
		return Item.redstoneRepeater.shiftedIndex;
	}

	public void randomDisplayTick(World world, int i, int j, int k, Random random) {
		if(this.isRepeaterPowered) {
			int l = world.getBlockMetadata(i, j, k);
			double d = (double)((float)i + 0.5F) + (double)(random.nextFloat() - 0.5F) * 0.2D;
			double d1 = (double)((float)j + 0.4F) + (double)(random.nextFloat() - 0.5F) * 0.2D;
			double d2 = (double)((float)k + 0.5F) + (double)(random.nextFloat() - 0.5F) * 0.2D;
			double d3 = 0.0D;
			double d4 = 0.0D;
			if(random.nextInt(2) == 0) {
				switch(l & 3) {
				case 0:
					d4 = -0.3125D;
					break;
				case 1:
					d3 = 0.3125D;
					break;
				case 2:
					d4 = 0.3125D;
					break;
				case 3:
					d3 = -0.3125D;
				}
			} else {
				int i1 = (l & 12) >> 2;
				switch(l & 3) {
				case 0:
					d4 = field_22024_a[i1];
					break;
				case 1:
					d3 = -field_22024_a[i1];
					break;
				case 2:
					d4 = -field_22024_a[i1];
					break;
				case 3:
					d3 = field_22024_a[i1];
				}
			}

			world.spawnParticle("reddust", d + d3, d1, d2 + d4, 0.0D, 0.0D, 0.0D);
		}
	}
}
