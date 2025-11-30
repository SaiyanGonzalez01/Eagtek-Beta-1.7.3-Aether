package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;

import net.PeytonPlayz585.opengl.*;

import net.minecraft.src.forge.BlockTextureParticles;
import net.minecraft.src.forge.ITextureProvider;

public class EffectRenderer {
	protected World worldObj;
	private List[] fxLayers = new List[4];
	private List effectList = new ArrayList();
	private RenderEngine renderer;
	private Random rand = new Random();

	public EffectRenderer(World world, RenderEngine renderengine) {
		if(world != null) {
			this.worldObj = world;
		}

		this.renderer = renderengine;

		for(int i = 0; i < 4; ++i) {
			this.fxLayers[i] = new ArrayList();
		}

	}

	public void addEffect(EntityFX entityfx) {
		int i = entityfx.getFXLayer();
		if(this.fxLayers[i].size() >= 4000) {
			this.fxLayers[i].remove(0);
		}

		this.fxLayers[i].add(entityfx);
	}

	public void updateEffects() {
		int x;
		for(x = 0; x < 4; ++x) {
			for(int entry = 0; entry < this.fxLayers[x].size(); ++entry) {
				EntityFX y = (EntityFX)this.fxLayers[x].get(entry);
				y.onUpdate();
				if(y.isDead) {
					this.fxLayers[x].remove(entry--);
				}
			}
		}

		for(x = 0; x < this.effectList.size(); ++x) {
			BlockTextureParticles var5 = (BlockTextureParticles)this.effectList.get(x);

			for(int var6 = 0; var6 < var5.effects.size(); ++var6) {
				EntityFX entityfx = (EntityFX)var5.effects.get(var6);
				if(entityfx.isDead) {
					var5.effects.remove(var6--);
				}
			}

			if(this.effectList.size() == 0) {
				this.effectList.remove(x--);
			}
		}

	}

	public void renderParticles(Entity entity, float f) {
		float f1 = MathHelper.cos(entity.rotationYaw * 3.141593F / 180.0F);
		float f2 = MathHelper.sin(entity.rotationYaw * 3.141593F / 180.0F);
		float f3 = -f2 * MathHelper.sin(entity.rotationPitch * 3.141593F / 180.0F);
		float f4 = f1 * MathHelper.sin(entity.rotationPitch * 3.141593F / 180.0F);
		float f5 = MathHelper.cos(entity.rotationPitch * 3.141593F / 180.0F);
		EntityFX.interpPosX = entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * (double)f;
		EntityFX.interpPosY = entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * (double)f;
		EntityFX.interpPosZ = entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * (double)f;

		int x;
		int y;
		EntityFX entityfx;
		for(int tessellator = 0; tessellator < 3; ++tessellator) {
			if(this.fxLayers[tessellator].size() != 0) {
				x = 0;
				if(tessellator == 0) {
					x = this.renderer.getTexture("/particles.png");
				}

				if(tessellator == 1) {
					x = this.renderer.getTexture("/terrain.png");
				}

				if(tessellator == 2) {
					x = this.renderer.getTexture("/gui/items.png");
				}

				GL11.glBindTexture(GL11.GL_TEXTURE_2D, x);
				Tessellator entry = Tessellator.instance;
				entry.startDrawingQuads();

				for(y = 0; y < this.fxLayers[tessellator].size(); ++y) {
					entityfx = (EntityFX)this.fxLayers[tessellator].get(y);
					if(!(entityfx instanceof EntityDiggingFX)) {
						entityfx.renderParticle(entry, f, f1, f5, f2, f3, f4);
					}
				}

				entry.draw();
			}
		}

		Tessellator var13 = Tessellator.instance;

		for(x = 0; x < this.effectList.size(); ++x) {
			BlockTextureParticles var14 = (BlockTextureParticles)this.effectList.get(x);
			GL11.glBindTexture(GL11.GL_TEXTURE_2D, this.renderer.getTexture(var14.texture));
			var13.startDrawingQuads();

			for(y = 0; y < var14.effects.size(); ++y) {
				entityfx = (EntityFX)var14.effects.get(y);
				entityfx.renderParticle(var13, f, f1, f5, f2, f3, f4);
			}

			var13.draw();
		}

	}

	public void func_1187_b(Entity entity, float f) {
		byte byte0 = 3;
		if(this.fxLayers[byte0].size() != 0) {
			Tessellator tessellator = Tessellator.instance;

			for(int i = 0; i < this.fxLayers[byte0].size(); ++i) {
				EntityFX entityfx = (EntityFX)this.fxLayers[byte0].get(i);
				entityfx.renderParticle(tessellator, f, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
			}

		}
	}

	public void clearEffects(World world) {
		this.worldObj = world;

		int x;
		for(x = 0; x < 4; ++x) {
			this.fxLayers[x].clear();
		}

		for(x = 0; x < this.effectList.size(); ++x) {
			BlockTextureParticles entry = (BlockTextureParticles)this.effectList.get(x);
			entry.effects.clear();
		}

		this.effectList.clear();
	}

	public void addBlockDestroyEffects(int i, int j, int k, int l, int i1) {
		if(l != 0) {
			Block block = Block.blocksList[l];
			byte j1 = 4;

			for(int k1 = 0; k1 < j1; ++k1) {
				for(int l1 = 0; l1 < j1; ++l1) {
					for(int i2 = 0; i2 < j1; ++i2) {
						double d = (double)i + ((double)k1 + 0.5D) / (double)j1;
						double d1 = (double)j + ((double)l1 + 0.5D) / (double)j1;
						double d2 = (double)k + ((double)i2 + 0.5D) / (double)j1;
						int j2 = this.rand.nextInt(6);
						EntityDiggingFX dig_effect = new EntityDiggingFX(this.worldObj, d, d1, d2, d - (double)i - 0.5D, d1 - (double)j - 0.5D, d2 - (double)k - 0.5D, block, j2, i1);
						dig_effect.func_4041_a(i, j, k);
						this.addDigParticleEffect(dig_effect, block);
					}
				}
			}

		}
	}

	public void addBlockHitEffects(int i, int j, int k, int l) {
		int i1 = this.worldObj.getBlockId(i, j, k);
		if(i1 != 0) {
			Block block = Block.blocksList[i1];
			float f = 0.1F;
			double d = (double)i + this.rand.nextDouble() * (block.maxX - block.minX - (double)(f * 2.0F)) + (double)f + block.minX;
			double d1 = (double)j + this.rand.nextDouble() * (block.maxY - block.minY - (double)(f * 2.0F)) + (double)f + block.minY;
			double d2 = (double)k + this.rand.nextDouble() * (block.maxZ - block.minZ - (double)(f * 2.0F)) + (double)f + block.minZ;
			if(l == 0) {
				d1 = (double)j + block.minY - (double)f;
			}

			if(l == 1) {
				d1 = (double)j + block.maxY + (double)f;
			}

			if(l == 2) {
				d2 = (double)k + block.minZ - (double)f;
			}

			if(l == 3) {
				d2 = (double)k + block.maxZ + (double)f;
			}

			if(l == 4) {
				d = (double)i + block.minX - (double)f;
			}

			if(l == 5) {
				d = (double)i + block.maxX + (double)f;
			}

			EntityDiggingFX dig_effect = new EntityDiggingFX(this.worldObj, d, d1, d2, 0.0D, 0.0D, 0.0D, block, l, this.worldObj.getBlockMetadata(i, j, k));
			dig_effect.func_4041_a(i, j, k);
			dig_effect.func_407_b(0.2F);
			dig_effect.func_405_d(0.6F);
			this.addDigParticleEffect(dig_effect, block);
		}
	}

	public String getStatistics() {
		return "" + (this.fxLayers[0].size() + this.fxLayers[1].size() + this.fxLayers[2].size());
	}

	public void addDigParticleEffect(EntityDiggingFX dig_effect, Block block) {
		boolean added = false;
		String comp;
		if(block instanceof ITextureProvider) {
			comp = ((ITextureProvider)block).getTextureFile();
		} else {
			comp = "/terrain.png";
		}

		for(int entry = 0; entry < this.effectList.size(); ++entry) {
			BlockTextureParticles entry1 = (BlockTextureParticles)this.effectList.get(entry);
			if(entry1.texture.equals(comp)) {
				entry1.effects.add(dig_effect);
				added = true;
			}
		}

		if(!added) {
			BlockTextureParticles var7 = new BlockTextureParticles();
			var7.texture = comp;
			var7.effects.add(dig_effect);
			this.effectList.add(var7);
		}

		this.addEffect(dig_effect);
	}
}
