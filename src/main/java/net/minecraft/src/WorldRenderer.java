package net.minecraft.src;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import net.PeytonPlayz585.opengl.GL11;
import net.minecraft.src.forge.ForgeHooksClient;

public class WorldRenderer {
	public World worldObj;
	private int glRenderList = -1;
	public static int chunksUpdated = 0;
	public int posX;
	public int posY;
	public int posZ;
	public int sizeWidth;
	public int sizeHeight;
	public int sizeDepth;
	public int posXMinus;
	public int posYMinus;
	public int posZMinus;
	public int posXClip;
	public int posYClip;
	public int posZClip;
	public boolean isInFrustum = false;
	public boolean[] skipRenderPass = new boolean[2];
	public int posXPlus;
	public int posYPlus;
	public int posZPlus;
	public float rendererRadius;
	public boolean needsUpdate;
	public AxisAlignedBB rendererBoundingBox;
	public int chunkIndex;
	public boolean isVisible = true;
	public boolean isWaitingOnOcclusionQuery;
	public int glOcclusionQuery;
	public boolean isChunkLit;
	private boolean isInitialized = false;
	public List tileEntityRenderers = new ArrayList();
	private List tileEntities;

	public WorldRenderer(World world, List list, int i, int j, int k, int l, int i1) {
		this.worldObj = world;
		this.tileEntities = list;
		this.sizeWidth = this.sizeHeight = this.sizeDepth = l;
		this.rendererRadius = MathHelper.sqrt_float((float)(this.sizeWidth * this.sizeWidth + this.sizeHeight * this.sizeHeight + this.sizeDepth * this.sizeDepth)) / 2.0F;
		this.glRenderList = i1;
		this.posX = -999;
		this.setPosition(i, j, k);
		this.needsUpdate = false;
	}

	public void setPosition(int i, int j, int k) {
		if(i != this.posX || j != this.posY || k != this.posZ) {
			this.setDontDraw();
			this.posX = i;
			this.posY = j;
			this.posZ = k;
			this.posXPlus = i + this.sizeWidth / 2;
			this.posYPlus = j + this.sizeHeight / 2;
			this.posZPlus = k + this.sizeDepth / 2;
			this.posXClip = i & 1023;
			this.posYClip = j;
			this.posZClip = k & 1023;
			this.posXMinus = i - this.posXClip;
			this.posYMinus = j - this.posYClip;
			this.posZMinus = k - this.posZClip;
			float f = 6.0F;
			this.rendererBoundingBox = AxisAlignedBB.getBoundingBox((double)((float)i - f), (double)((float)j - f), (double)((float)k - f), (double)((float)(i + this.sizeWidth) + f), (double)((float)(j + this.sizeHeight) + f), (double)((float)(k + this.sizeDepth) + f));
			GL11.glNewList(this.glRenderList + 2, GL11.GL_COMPILE);
			RenderItem.renderAABB(AxisAlignedBB.getBoundingBoxFromPool((double)((float)this.posXClip - f), (double)((float)this.posYClip - f), (double)((float)this.posZClip - f), (double)((float)(this.posXClip + this.sizeWidth) + f), (double)((float)(this.posYClip + this.sizeHeight) + f), (double)((float)(this.posZClip + this.sizeDepth) + f)));
			GL11.glEndList();
			this.markDirty();
		}
	}

	private void setupGLTranslation() {
		GL11.glTranslatef((float)this.posXClip, (float)this.posYClip, (float)this.posZClip);
	}

	public void updateRenderer() {
		Tessellator tessellator = Tessellator.instance;
		if(this.needsUpdate) {
			++chunksUpdated;
			int var1 = this.posX;
			int var2 = this.posY;
			int var3 = this.posZ;
			int var4 = this.posX + this.sizeWidth;
			int var5 = this.posY + this.sizeHeight;
			int var6 = this.posZ + this.sizeDepth;

			for(int var7 = 0; var7 < 2; ++var7) {
				this.skipRenderPass[var7] = true;
			}

			Chunk.isLit = false;
			HashSet var21 = new HashSet();
			var21.addAll(this.tileEntityRenderers);
			this.tileEntityRenderers.clear();
			byte var8 = 1;
			ChunkCache var9 = new ChunkCache(this.worldObj, var1 - var8, var2 - var8, var3 - var8, var4 + var8, var5 + var8, var6 + var8);
			GL11.hintAnisotropicFix(true);
			RenderBlocks var10 = new RenderBlocks(var9);

			for(int var11 = 0; var11 < 2; ++var11) {
				boolean var12 = false;
				boolean var13 = false;
				boolean var14 = false;

				for(int var15 = var2; var15 < var5; ++var15) {
					for(int var16 = var3; var16 < var6; ++var16) {
						for(int var17 = var1; var17 < var4; ++var17) {
							int var18 = var9.getBlockId(var17, var15, var16);
							if(var18 > 0) {
								if(!var14) {
									var14 = true;
									GL11.glNewList(this.glRenderList + var11, GL11.GL_COMPILE);
									tessellator.startDrawingQuads();
									tessellator.setTranslationD((double) (this.posXClip-this.posX), (double) (this.posYClip-this.posY), (double) (this.posZClip-this.posZ));
								}

								if(var11 == 0 && Block.isBlockContainer[var18]) {
									TileEntity var23 = var9.getBlockTileEntity(var17, var15, var16);
									if(TileEntityRenderer.instance.hasSpecialRenderer(var23)) {
										this.tileEntityRenderers.add(var23);
									}
								}

								Block var24 = Block.blocksList[var18];
								int var20 = var24.getRenderBlockPass();
								if(var20 != var11) {
									var12 = true;
								} else if(var20 == var11) {
									var13 |= var10.renderBlockByRenderType(var24, var17, var15, var16);
								}
							}
						}
					}
				}

				if(var14) {
					tessellator.draw();
					GL11.glEndList();
					tessellator.setTranslationD(0.0D, 0.0D, 0.0D);
				} else {
					var13 = false;
				}

				if(var13) {
					this.skipRenderPass[var11] = false;
				}

				if(!var12) {
					break;
				}	
			}
			
			GL11.hintAnisotropicFix(false);

			HashSet var22 = new HashSet();
			var22.addAll(this.tileEntityRenderers);
			var22.removeAll(var21);
			this.tileEntities.addAll(var22);
			var21.removeAll(this.tileEntityRenderers);
			this.tileEntities.removeAll(var21);
			this.isChunkLit = Chunk.isLit;
			this.isInitialized = true;
			
			if(skipRenderPass[0]) {
				GL11.flushDisplayList(glRenderList);
			}
			if(skipRenderPass[1]) {
				GL11.flushDisplayList(glRenderList + 1);
			}
		}
	
	}

	public float distanceToEntitySquared(Entity entity) {
		float f = (float)(entity.posX - (double)this.posXPlus);
		float f1 = (float)(entity.posY - (double)this.posYPlus);
		float f2 = (float)(entity.posZ - (double)this.posZPlus);
		return f * f + f1 * f1 + f2 * f2;
	}

	public void setDontDraw() {
		for(int i = 0; i < 2; ++i) {
			this.skipRenderPass[i] = true;
		}

		this.isInFrustum = false;
		this.isInitialized = false;
	}

	public void func_1204_c() {
		this.setDontDraw();
		this.worldObj = null;
	}

	public int getGLCallListForPass(int i) {
		return !this.isInFrustum ? -1 : (!this.skipRenderPass[i] ? this.glRenderList + i : -1);
	}

	public void updateInFrustrum(ICamera icamera) {
		this.isInFrustum = icamera.isBoundingBoxInFrustum(this.rendererBoundingBox);
	}

	public void callOcclusionQueryList() {
		GL11.glCallList(this.glRenderList + 2);
	}

	public boolean skipAllRenderPasses() {
		return !this.isInitialized ? false : this.skipRenderPass[0] && this.skipRenderPass[1];
	}

	public void markDirty() {
		this.needsUpdate = true;
	}
}
