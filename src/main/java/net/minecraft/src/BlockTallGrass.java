package net.minecraft.src;



public class BlockTallGrass extends BlockFlower {
	protected BlockTallGrass(int i, int j) {
		super(i, j);
		float f = 0.4F;
		this.setBlockBounds(0.5F - f, 0.0F, 0.5F - f, 0.5F + f, 0.8F, 0.5F + f);
	}

	public int getBlockTextureFromSideAndMetadata(int i, int j) {
		return j == 1 ? this.blockIndexInTexture : (j == 2 ? this.blockIndexInTexture + 16 + 1 : (j == 0 ? this.blockIndexInTexture + 16 : this.blockIndexInTexture));
	}

	public int colorMultiplier(IBlockAccess iblockaccess, int i, int j, int k) {
		int l = iblockaccess.getBlockMetadata(i, j, k);
		if(l == 0) {
			return 16777215;
		} else {
			long l1 = (long)(i * 3129871 + k * 6129781 + j);
			l1 = l1 * l1 * 42317861L + l1 * 11L;
			i = (int)((long)i + (l1 >> 14 & 31L));
			j = (int)((long)j + (l1 >> 19 & 31L));
			k = (int)((long)k + (l1 >> 24 & 31L));
			iblockaccess.getWorldChunkManager().func_4069_a(i, k, 1, 1);
			double d = iblockaccess.getWorldChunkManager().temperature[0];
			double d1 = iblockaccess.getWorldChunkManager().humidity[0];
			return ColorizerGrass.getGrassColor(d, d1);
		}
	}

	public int idDropped(int i, Random random) {
		return random.nextInt(8) == 0 ? Item.seeds.shiftedIndex : -1;
	}
}
