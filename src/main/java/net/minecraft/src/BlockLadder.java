package net.minecraft.src;



public class BlockLadder extends Block {
	protected BlockLadder(int i, int j) {
		super(i, j, Material.circuits);
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int i, int j, int k) {
		int l = world.getBlockMetadata(i, j, k);
		float f = 2.0F / 16.0F;
		if(l == 2) {
			this.setBlockBounds(0.0F, 0.0F, 1.0F - f, 1.0F, 1.0F, 1.0F);
		}

		if(l == 3) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, f);
		}

		if(l == 4) {
			this.setBlockBounds(1.0F - f, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
		}

		if(l == 5) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, f, 1.0F, 1.0F);
		}

		return super.getCollisionBoundingBoxFromPool(world, i, j, k);
	}

	public AxisAlignedBB getSelectedBoundingBoxFromPool(World world, int i, int j, int k) {
		int l = world.getBlockMetadata(i, j, k);
		float f = 2.0F / 16.0F;
		if(l == 2) {
			this.setBlockBounds(0.0F, 0.0F, 1.0F - f, 1.0F, 1.0F, 1.0F);
		}

		if(l == 3) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, f);
		}

		if(l == 4) {
			this.setBlockBounds(1.0F - f, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
		}

		if(l == 5) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, f, 1.0F, 1.0F);
		}

		return super.getSelectedBoundingBoxFromPool(world, i, j, k);
	}

	public boolean isLadder() {
		return true;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public int getRenderType() {
		return 8;
	}

	public boolean canPlaceBlockAt(World world, int i, int j, int k) {
		return world.isBlockSolidOnSide(i - 1, j, k, 5) ? true : (world.isBlockSolidOnSide(i + 1, j, k, 4) ? true : (world.isBlockSolidOnSide(i, j, k - 1, 3) ? true : world.isBlockSolidOnSide(i, j, k + 1, 2)));
	}

	public void onBlockPlaced(World world, int i, int j, int k, int l) {
		int i1 = world.getBlockMetadata(i, j, k);
		if((i1 == 0 || l == 2) && world.isBlockSolidOnSide(i, j, k + 1, 2)) {
			i1 = 2;
		}

		if((i1 == 0 || l == 3) && world.isBlockSolidOnSide(i, j, k - 1, 3)) {
			i1 = 3;
		}

		if((i1 == 0 || l == 4) && world.isBlockSolidOnSide(i + 1, j, k, 4)) {
			i1 = 4;
		}

		if((i1 == 0 || l == 5) && world.isBlockSolidOnSide(i - 1, j, k, 5)) {
			i1 = 5;
		}

		world.setBlockMetadataWithNotify(i, j, k, i1);
	}

	public void onNeighborBlockChange(World world, int i, int j, int k, int l) {
		int i1 = world.getBlockMetadata(i, j, k);
		boolean flag = false;
		if(i1 == 2 && world.isBlockSolidOnSide(i, j, k + 1, 2)) {
			flag = true;
		}

		if(i1 == 3 && world.isBlockSolidOnSide(i, j, k - 1, 3)) {
			flag = true;
		}

		if(i1 == 4 && world.isBlockSolidOnSide(i + 1, j, k, 4)) {
			flag = true;
		}

		if(i1 == 5 && world.isBlockSolidOnSide(i - 1, j, k, 5)) {
			flag = true;
		}

		if(!flag) {
			this.dropBlockAsItem(world, i, j, k, i1);
			world.setBlockWithNotify(i, j, k, 0);
		}

		super.onNeighborBlockChange(world, i, j, k, l);
	}

	public int quantityDropped(Random random) {
		return 1;
	}
}
