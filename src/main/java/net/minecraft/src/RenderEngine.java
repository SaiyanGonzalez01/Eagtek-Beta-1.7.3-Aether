package net.minecraft.src;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;

import net.PeytonPlayz585.awt.image.BufferedImage;
import net.PeytonPlayz585.opengl.GL11;
import net.PeytonPlayz585.profile.Profile;
import net.PeytonPlayz585.textures.TextureLocation;
import net.lax1dude.eaglercraft.SpriteSheetTexture;
import net.lax1dude.eaglercraft.internal.buffer.ByteBuffer;
import net.lax1dude.eaglercraft.internal.buffer.IntBuffer;
import net.minecraft.client.Minecraft;

public class RenderEngine {
	public static boolean useMipmaps = false;
	private HashMap textureMap = new HashMap();
	private HashMap field_28151_c = new HashMap();
	private HashMap textureNameToImageMap = new HashMap();
	private IntBuffer singleIntBuffer = GLAllocation.createDirectIntBuffer(1);
	private ByteBuffer imageData = GLAllocation.createDirectByteBuffer(1048576);
	private List textureList = new ArrayList();
	private Map urlToImageDataMap = new HashMap();
	private GameSettings options;
	private boolean clampTexture = false;
	private boolean blurTexture = false;
	TexturePackList texturePack;
	private BufferedImage missingTextureImage;

	public RenderEngine(TexturePackList texturePack, GameSettings options) {
		this.texturePack = texturePack;
		this.options = options;
		int[] missingTexture = new int[256];
		for(int i = 0; i < 256; ++i)
		{
			missingTexture[i] = 0xff000000;
		}
		this.missingTextureImage = new BufferedImage(16, 16, missingTexture, true);
	}

	public int[] func_28149_a(String s) {
		TexturePackBase texturepackbase = this.texturePack.selectedTexturePack;
		int[] ai = (int[])((int[])this.field_28151_c.get(s));
		if(ai != null) {
			return ai;
		} else {
			int[] ai2;
			try {
				Object ai21 = null;
				if(s.startsWith("##")) {
					ai2 = this.func_28148_b(this.unwrapImageByColumns(this.readTextureImage(texturepackbase.getResourceAsStream(s.substring(2)))));
				} else if(s.startsWith("%clamp%")) {
					this.clampTexture = true;
					ai2 = this.func_28148_b(this.readTextureImage(texturepackbase.getResourceAsStream(s.substring(7))));
					this.clampTexture = false;
				} else if(s.startsWith("%blur%")) {
					this.blurTexture = true;
					ai2 = this.func_28148_b(this.readTextureImage(texturepackbase.getResourceAsStream(s.substring(6))));
					this.blurTexture = false;
				} else {
					InputStream inputstream = texturepackbase.getResourceAsStream(s);
					if(inputstream == null) {
						ai2 = this.func_28148_b(this.missingTextureImage);
					} else {
						ai2 = this.func_28148_b(this.readTextureImage(inputstream));
					}
				}

				this.field_28151_c.put(s, ai2);
				return ai2;
			} catch (IOException var6) {
				var6.printStackTrace();
				ai2 = this.func_28148_b(this.missingTextureImage);
				this.field_28151_c.put(s, ai2);
				return ai2;
			}
		}
	}

	private int[] func_28148_b(BufferedImage bufferedimage) {
		int i = bufferedimage.getWidth();
		int j = bufferedimage.getHeight();
		int[] ai = new int[i * j];
		bufferedimage.getRGB(0, 0, i, j, ai, 0, i);
		return ai;
	}

	private int[] func_28147_a(BufferedImage bufferedimage, int[] ai) {
		int i = bufferedimage.getWidth();
		int j = bufferedimage.getHeight();
		bufferedimage.getRGB(0, 0, i, j, ai, 0, i);
		return ai;
	}

	public int getTexture(String s) {
		TexturePackBase texturepackbase = this.texturePack.selectedTexturePack;
		Integer integer = (Integer)this.textureMap.get(s);
		if(integer != null) {
			return integer.intValue();
		} else {
			int j;
			try {
				if(Tessellator.renderingWorldRenderer) {
					System.out.println("Warning: Texture "+s+" not preloaded, will cause render glitches!");
				}

				this.singleIntBuffer.clear();
				GLAllocation.generateTextureNames(this.singleIntBuffer);
				j = this.singleIntBuffer.get(0);
				if(s.startsWith("##")) {
					this.setupTexture(this.unwrapImageByColumns(this.readTextureImage(texturepackbase.getResourceAsStream(s.substring(2)))), j);
				} else if(s.startsWith("%clamp%")) {
					this.clampTexture = true;
					this.setupTexture(this.readTextureImage(texturepackbase.getResourceAsStream(s.substring(7))), j);
					this.clampTexture = false;
				} else if(s.startsWith("%blur%")) {
					this.blurTexture = true;
					this.setupTexture(this.readTextureImage(texturepackbase.getResourceAsStream(s.substring(6))), j);
					this.blurTexture = false;
				} else {
					InputStream inputstream = texturepackbase.getResourceAsStream(s);
					if(inputstream == null) {
						this.setupTexture(this.missingTextureImage, j);
					} else {
						this.setupTexture(this.readTextureImage(inputstream), j);
					}
				}

				this.textureMap.put(s, Integer.valueOf(j));
				return j;
			} catch (IOException var6) {
				var6.printStackTrace();
				GLAllocation.generateTextureNames(this.singleIntBuffer);
				j = this.singleIntBuffer.get(0);
				this.setupTexture(this.missingTextureImage, j);
				this.textureMap.put(s, Integer.valueOf(j));
				return j;
			}
		}
	}

	private BufferedImage unwrapImageByColumns(BufferedImage bufferedimage) {
		int i = bufferedimage.getWidth() / 16;
		BufferedImage bufferedimage1 = new BufferedImage(16, bufferedimage.getHeight() * i, 2);
		
		for(int j = 0; j < i; ++j) {
			bufferedimage1.drawImage(bufferedimage, -j * 16, j * bufferedimage.getHeight());
		}

		return bufferedimage1;
	}

	public int allocateAndSetupTexture(BufferedImage bufferedimage) {
		this.singleIntBuffer.clear();
		GLAllocation.generateTextureNames(this.singleIntBuffer);
		int i = this.singleIntBuffer.get(0);
		this.setupTexture(bufferedimage, i);
		this.textureNameToImageMap.put(Integer.valueOf(i), bufferedimage);
		return i;
	}

	public void setupTexture(BufferedImage bufferedimage, int i) {
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, i);
		if(useMipmaps) {
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST_MIPMAP_LINEAR);
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
		} else {
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
		}

		if(this.blurTexture) {
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
		}

		if(this.clampTexture) {
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_CLAMP);
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_CLAMP);
		} else {
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_REPEAT);
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_REPEAT);
		}

		int j = bufferedimage.getWidth();
		int k = bufferedimage.getHeight();
		int[] ai = new int[j * k];
		byte[] abyte0 = new byte[j * k * 4];
		bufferedimage.getRGB(0, 0, j, k, ai, 0, j);

		int i1;
		int k1;
		int i2;
		int k2;
		int i3;
		int k3;
		int i4;
		int k4;
		for(i1 = 0; i1 < ai.length; ++i1) {
			k1 = ai[i1] >> 24 & 255;
			i2 = ai[i1] >> 16 & 255;
			k2 = ai[i1] >> 8 & 255;
			i3 = ai[i1] & 255;
			if(this.options != null && this.options.anaglyph) {
				k3 = (i2 * 30 + k2 * 59 + i3 * 11) / 100;
				i4 = (i2 * 30 + k2 * 70) / 100;
				k4 = (i2 * 30 + i3 * 70) / 100;
				i2 = k3;
				k2 = i4;
				i3 = k4;
			}

			abyte0[i1 * 4 + 0] = (byte)i2;
			abyte0[i1 * 4 + 1] = (byte)k2;
			abyte0[i1 * 4 + 2] = (byte)i3;
			abyte0[i1 * 4 + 3] = (byte)k1;
		}

		this.imageData.clear();
		this.imageData.put(abyte0);
		this.imageData.position(0).limit(abyte0.length);
		GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, j, k, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, (ByteBuffer)this.imageData);
		if(useMipmaps) {
			for(i1 = 1; i1 <= 4; ++i1) {
				k1 = j >> i1 - 1;
				i2 = j >> i1;
				k2 = k >> i1;

				for(i3 = 0; i3 < i2; ++i3) {
					for(k3 = 0; k3 < k2; ++k3) {
						i4 = this.imageData.getInt((i3 * 2 + 0 + (k3 * 2 + 0) * k1) * 4);
						k4 = this.imageData.getInt((i3 * 2 + 1 + (k3 * 2 + 0) * k1) * 4);
						int l4 = this.imageData.getInt((i3 * 2 + 1 + (k3 * 2 + 1) * k1) * 4);
						int i5 = this.imageData.getInt((i3 * 2 + 0 + (k3 * 2 + 1) * k1) * 4);
						int j5 = this.weightedAverageColor(this.weightedAverageColor(i4, k4), this.weightedAverageColor(l4, i5));
						this.imageData.putInt((i3 + k3 * i2) * 4, j5);
					}
				}

				GL11.glTexImage2D(GL11.GL_TEXTURE_2D, i1, GL11.GL_RGBA, i2, k2, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, (ByteBuffer)this.imageData);
			}
		}

	}

	public void func_28150_a(int[] ai, int i, int j, int k) {
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, k);
		if(useMipmaps) {
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST_MIPMAP_LINEAR);
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
		} else {
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
		}

		if(this.blurTexture) {
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
		}

		if(this.clampTexture) {
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_CLAMP);
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_CLAMP);
		} else {
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_REPEAT);
			GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_REPEAT);
		}

		byte[] abyte0 = new byte[i * j * 4];

		for(int l = 0; l < ai.length; ++l) {
			int i1 = ai[l] >> 24 & 255;
			int j1 = ai[l] >> 16 & 255;
			int k1 = ai[l] >> 8 & 255;
			int l1 = ai[l] & 255;
			if(this.options != null && this.options.anaglyph) {
				int i2 = (j1 * 30 + k1 * 59 + l1 * 11) / 100;
				int j2 = (j1 * 30 + k1 * 70) / 100;
				int k2 = (j1 * 30 + l1 * 70) / 100;
				j1 = i2;
				k1 = j2;
				l1 = k2;
			}

			abyte0[l * 4 + 0] = (byte)j1;
			abyte0[l * 4 + 1] = (byte)k1;
			abyte0[l * 4 + 2] = (byte)l1;
			abyte0[l * 4 + 3] = (byte)i1;
		}

		this.imageData.clear();
		this.imageData.put(abyte0);
		this.imageData.position(0).limit(abyte0.length);
		GL11.glTexSubImage2D(GL11.GL_TEXTURE_2D, 0, 0, 0, i, j, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, (ByteBuffer)this.imageData);
	}

	public void deleteTexture(int i) {
		this.textureNameToImageMap.remove(Integer.valueOf(i));
		this.singleIntBuffer.clear();
		this.singleIntBuffer.put(i);
		this.singleIntBuffer.flip();
		GL11.glDeleteTextures(this.singleIntBuffer);
	}

	
	public void registerTextureFX(TextureFX texturefx) {
		System.out.println("reg tfx "+texturefx.iconIndex+", "+texturefx.textureId);
		this.textureList.add(texturefx);
		texturefx.onTick();
	}

	public void updateDynamicTextures() {
		int j;
		TextureFX texturefx1;
		int l;
		int j1;
		int l1;
		int j2;
		int l2;
		int j3;
		int l3;
		int j4;
		int l4;
		int j5;
		for(j = 0; j < this.textureList.size(); ++j) {
			texturefx1 = (TextureFX)this.textureList.get(j);
			texturefx1.anaglyphEnabled = this.options.anaglyph;
			texturefx1.onTick();
			this.imageData.clear();
			this.imageData.put(texturefx1.imageData);
			this.imageData.position(0).limit(texturefx1.imageData.length);
			texturefx1.bindImage(this);

			for(l = 0; l < texturefx1.tileSize; ++l) {
				for(j1 = 0; j1 < texturefx1.tileSize; ++j1) {
					GL11.glTexSubImage2D(GL11.GL_TEXTURE_2D, 0, texturefx1.iconIndex % 16 * 16 + l * 16, texturefx1.iconIndex / 16 * 16 + j1 * 16, 16, 16, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, (ByteBuffer)this.imageData);
					if(useMipmaps) {
						for(l1 = 1; l1 <= 4; ++l1) {
							j2 = 16 >> l1 - 1;
							l2 = 16 >> l1;

							for(j3 = 0; j3 < l2; ++j3) {
								for(l3 = 0; l3 < l2; ++l3) {
									j4 = this.imageData.getInt((j3 * 2 + 0 + (l3 * 2 + 0) * j2) * 4);
									l4 = this.imageData.getInt((j3 * 2 + 1 + (l3 * 2 + 0) * j2) * 4);
									j5 = this.imageData.getInt((j3 * 2 + 1 + (l3 * 2 + 1) * j2) * 4);
									int k5 = this.imageData.getInt((j3 * 2 + 0 + (l3 * 2 + 1) * j2) * 4);
									int l5 = this.averageColor(this.averageColor(j4, l4), this.averageColor(j5, k5));
									this.imageData.putInt((j3 + l3 * l2) * 4, l5);
								}
							}

							GL11.glTexSubImage2D(GL11.GL_TEXTURE_2D, l1, texturefx1.iconIndex % 16 * l2, texturefx1.iconIndex / 16 * l2, l2, l2, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, this.imageData);
						}
					}
				}
			}
		}

		for(j = 0; j < this.textureList.size(); ++j) {
			texturefx1 = (TextureFX)this.textureList.get(j);
			if(texturefx1.textureId > 0) {
				this.imageData.clear();
				this.imageData.put(texturefx1.imageData);
				this.imageData.position(0).limit(texturefx1.imageData.length);
				GL11.glBindTexture(GL11.GL_TEXTURE_2D, texturefx1.textureId);
				GL11.glTexSubImage2D(GL11.GL_TEXTURE_2D, 0, 0, 0, 16, 16, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, (ByteBuffer)this.imageData);
				if(useMipmaps) {
					for(l = 1; l <= 4; ++l) {
						j1 = 16 >> l - 1;
						l1 = 16 >> l;

						for(j2 = 0; j2 < l1; ++j2) {
							for(l2 = 0; l2 < l1; ++l2) {
								j3 = this.imageData.getInt((j2 * 2 + 0 + (l2 * 2 + 0) * j1) * 4);
								l3 = this.imageData.getInt((j2 * 2 + 1 + (l2 * 2 + 0) * j1) * 4);
								j4 = this.imageData.getInt((j2 * 2 + 1 + (l2 * 2 + 1) * j1) * 4);
								l4 = this.imageData.getInt((j2 * 2 + 0 + (l2 * 2 + 1) * j1) * 4);
								j5 = this.averageColor(this.averageColor(j3, l3), this.averageColor(j4, l4));
								this.imageData.putInt((j2 + l2 * l1) * 4, j5);
							}
						}

						GL11.glTexSubImage2D(GL11.GL_TEXTURE_2D, l, 0, 0, l1, l1, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, (ByteBuffer)this.imageData);
					}
				}
			}
		}

	}

	private int averageColor(int i, int j) {
		int k = (i & -16777216) >> 24 & 255;
		int l = (j & -16777216) >> 24 & 255;
		return (k + l >> 1 << 24) + ((i & 16711422) + (j & 16711422) >> 1);
	}

	private int weightedAverageColor(int i, int j) {
		int k = (i & -16777216) >> 24 & 255;
		int l = (j & -16777216) >> 24 & 255;
		short c = 255;
		if(k + l == 0) {
			k = 1;
			l = 1;
			c = 0;
		}

		int i1 = (i >> 16 & 255) * k;
		int j1 = (i >> 8 & 255) * k;
		int k1 = (i & 255) * k;
		int l1 = (j >> 16 & 255) * l;
		int i2 = (j >> 8 & 255) * l;
		int j2 = (j & 255) * l;
		int k2 = (i1 + l1) / (k + l);
		int l2 = (j1 + i2) / (k + l);
		int i3 = (k1 + j2) / (k + l);
		return c << 24 | k2 << 16 | l2 << 8 | i3;
	}

	public void refreshTextures() {
		TexturePackBase texturepackbase = this.texturePack.selectedTexturePack;
		Iterator iterator3 = this.textureNameToImageMap.keySet().iterator();

		while(iterator3.hasNext()) {
			int i = ((Integer)iterator3.next()).intValue();
			BufferedImage bufferedimage = (BufferedImage)this.textureNameToImageMap.get(Integer.valueOf(i));
			this.setupTexture(bufferedimage, i);
		}

		ThreadDownloadImageData s1;
		for(iterator3 = this.urlToImageDataMap.values().iterator(); iterator3.hasNext(); s1.textureSetupComplete = false) {
			s1 = (ThreadDownloadImageData)iterator3.next();
		}

		iterator3 = this.textureMap.keySet().iterator();

		BufferedImage ioexception1;
		String s11;
		while(iterator3.hasNext()) {
			s11 = (String)iterator3.next();

			try {
				if(s11.startsWith("##")) {
					ioexception1 = this.unwrapImageByColumns(this.readTextureImage(texturepackbase.getResourceAsStream(s11.substring(2))));
				} else if(s11.startsWith("%clamp%")) {
					this.clampTexture = true;
					ioexception1 = this.readTextureImage(texturepackbase.getResourceAsStream(s11.substring(7)));
				} else if(s11.startsWith("%blur%")) {
					this.blurTexture = true;
					ioexception1 = this.readTextureImage(texturepackbase.getResourceAsStream(s11.substring(6)));
				} else {
					ioexception1 = this.readTextureImage(texturepackbase.getResourceAsStream(s11));
				}

				int j = ((Integer)this.textureMap.get(s11)).intValue();
				this.setupTexture(ioexception1, j);
				this.blurTexture = false;
				this.clampTexture = false;
			} catch (IOException var9) {
				var9.printStackTrace();
			}
		}

		iterator3 = this.field_28151_c.keySet().iterator();

		while(iterator3.hasNext()) {
			s11 = (String)iterator3.next();

			try {
				if(s11.startsWith("##")) {
					ioexception1 = this.unwrapImageByColumns(this.readTextureImage(texturepackbase.getResourceAsStream(s11.substring(2))));
				} else if(s11.startsWith("%clamp%")) {
					this.clampTexture = true;
					ioexception1 = this.readTextureImage(texturepackbase.getResourceAsStream(s11.substring(7)));
				} else if(s11.startsWith("%blur%")) {
					this.blurTexture = true;
					ioexception1 = this.readTextureImage(texturepackbase.getResourceAsStream(s11.substring(6)));
				} else {
					ioexception1 = this.readTextureImage(texturepackbase.getResourceAsStream(s11));
				}

				this.func_28147_a(ioexception1, (int[])((int[])this.field_28151_c.get(s11)));
				this.blurTexture = false;
				this.clampTexture = false;
			} catch (IOException var8) {
				var8.printStackTrace();
			}
		}

	}

	private BufferedImage readTextureImage(InputStream var1) throws IOException {
		return GL11.EaglerAdapterImpl2.loadPNG(((ByteArrayInputStream)var1).readAllBytes());
	}

	public void bindTexture(int i) {
		if (i < 0) {
			return;
		} else {
			GL11.glBindTexture(3553, i);
			return;
		}
	}
	
	public int getTextureForDownloadableImage(String s, String s1) {
		return getTexture("/mob/char.png");
	}

}
