package net.minecraft.src;

import java.awt.Graphics2D;
import net.PeytonPlayz585.awt.image.BufferedImage;
import net.PeytonPlayz585.opengl.*;

public class ModTextureStatic extends TextureFX {
	private boolean oldanaglyph;
	private int[] pixels;

	public ModTextureStatic(int slot, int dst, BufferedImage source) {
		this(slot, 1, dst, source);
	}

	public ModTextureStatic(int slot, int size, int dst, BufferedImage source) {
		super(slot);
		this.pixels = null;
		this.tileSize = size;
		this.tileImage = dst;
		this.bindImage(ModLoader.getMinecraftInstance().renderEngine);
		int targetWidth = 16;
		int targetHeight = 16;
		int width = source.getWidth();
		int height = source.getHeight();
		this.pixels = new int[targetWidth * targetHeight];
		this.imageData = new byte[targetWidth * targetHeight * 4];
		if(width == height && width == targetWidth) {
			source.getRGB(0, 0, width, height, this.pixels, 0, width);
		} else {
			BufferedImage img = new BufferedImage(targetWidth, targetHeight, 6);
			img.drawImage(source, 0, 0, targetWidth, targetHeight, 0, 0, width, height);
			img.getRGB(0, 0, targetWidth, targetHeight, this.pixels, 0, targetWidth);
		}

		this.update();
	}

	public void update() {
		for(int i = 0; i < this.pixels.length; ++i) {
			int a = this.pixels[i] >> 24 & 255;
			int r = this.pixels[i] >> 16 & 255;
			int g = this.pixels[i] >> 8 & 255;
			int b = this.pixels[i] >> 0 & 255;
			if(this.anaglyphEnabled) {
				int grey = (r + g + b) / 3;
				b = grey;
				g = grey;
				r = grey;
			}

			this.imageData[i * 4 + 0] = (byte)r;
			this.imageData[i * 4 + 1] = (byte)g;
			this.imageData[i * 4 + 2] = (byte)b;
			this.imageData[i * 4 + 3] = (byte)a;
		}

		this.oldanaglyph = this.anaglyphEnabled;
	}

	public void onTick() {
		if(this.oldanaglyph != this.anaglyphEnabled) {
			this.update();
		}
	}
}
