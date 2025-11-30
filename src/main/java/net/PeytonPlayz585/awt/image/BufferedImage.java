package net.PeytonPlayz585.awt.image;

public class BufferedImage {

	public final int[] pixels;
	private final int width;
	private final int height;
	private final boolean isAlphaPremultiplied;
	
	public BufferedImage(int[] pixels, int width, int height, boolean alpha) {
		if(pixels.length != width*height) {
			throw new IllegalArgumentException("array size does not equal image size");
		}
		
		this.width = width;
		this.height = height;
		this.pixels = pixels;
		this.isAlphaPremultiplied = alpha;
	}
	
	public BufferedImage(int width, int height, int[] pixels, boolean alpha) {
		if(pixels.length != width*height) {
			throw new IllegalArgumentException("array size does not equal image size");
		}
		
		this.width = width;
		this.height = height;
		this.pixels = pixels;
		this.isAlphaPremultiplied = alpha;
	}
	
	public BufferedImage(int width, int height, boolean alpha) {
		this.width = width;
		this.height = height;
		this.pixels = new int[width * height];
		this.isAlphaPremultiplied = alpha;
	}
	
	public BufferedImage(int w, int h, int k) {
		this.width = w;
		this.height = h;
		this.isAlphaPremultiplied = true;
		this.pixels = new int[w * h];
	}

	public BufferedImage getSubImage(int x, int y, int pw, int ph) {
		int[] img = new int[pw * ph];
		for(int i = 0; i < ph; ++i) {
			System.arraycopy(pixels, (i + y) * this.width + x, img, i * pw, pw);
		}
		return new BufferedImage(pw, ph, img, isAlphaPremultiplied);
	}
	
	public void getRGB(int startX, int startY, int w, int h, int[] rgbArray, int offset, int scansize) {
        for (int y = 0; y < h; ++y) {
            System.arraycopy(pixels, offset + (y + startY) * scansize + startX, rgbArray, y * w, w);
        }
    }

	public void setRGB(int startX, int startY, int w, int h, int[] rgbArray, int offset, int scansize) {
		for (int y = 0; y < h; ++y) {
            System.arraycopy(rgbArray, offset + (y + startY) * scansize + startX, pixels, y * w, w);
        }
	}
	
	public boolean isAlphaPremultiplied() {
		return isAlphaPremultiplied;
	}
	
	public int[] getData() {
		return pixels;
	}
	
	public int getWidth() {
		return width;
	}
	
	public int getHeight() {
		return height;
	}

    public void drawImage( BufferedImage img, int x, int y) //TODO use system.arraycopy
    {
    	int destWidth = this.width;
    	int destHeight = this.height;
    	
		int imgWidth = img.width;
		int imgHeight = img.height;
		
		for (int iy = 0; iy < imgHeight; iy++) {
			int destY = y + iy;
			if (destY < 0 || destY >= destHeight) continue;
			
			for (int ix = 0; ix < imgWidth; ix++) {
				int destX = x + ix;
				if (destX < 0 || destX >= destWidth) continue;
				
				int srcColor = img.pixels[iy * imgWidth + ix];
				int alpha = (srcColor >> 24) & 0xFF;
				if (alpha == 0) continue;
				
				pixels[destY * destWidth + destX] = srcColor;
			}
		}
	}
	
    public void drawImage(BufferedImage img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2) //TODO use system.arraycopy
    {	
    	int destWidth = this.width;
    	int destHeight = this.height;
   
		sx1 = Math.max(0, Math.min(sx1, img.width));
		sx2 = Math.max(0, Math.min(sx2, img.width));
		sy1 = Math.max(0, Math.min(sy1, img.height));
		sy2 = Math.max(0, Math.min(sy2, img.height));
		
		dx1 = Math.max(0, dx1);
		dx2 = Math.min(destWidth, dx2);
		dy1 = Math.max(0, dy1);
		dy2 = Math.min(destHeight, dy2);
		
		int destRectWidth = dx2 - dx1;
		int destRectHeight = dy2 - dy1;
		int srcRectWidth = sx2 - sx1;
		int srcRectHeight = sy2 - sy1;
		
		if (destRectWidth <= 0 || destRectHeight <= 0 || srcRectWidth <= 0 || srcRectHeight <= 0)
		return;
		
		double scaleX = srcRectWidth / (double) destRectWidth;
		double scaleY = srcRectHeight / (double) destRectHeight;
		
		for (int y = 0; y < destRectHeight; y++) {
			int destY = dy1 + y;
			int srcY = sy1 + (int)(y * scaleY);
			srcY = Math.min(srcY, img.height - 1);
			
			for (int x = 0; x < destRectWidth; x++) {
				int destX = dx1 + x;
				int srcX = sx1 + (int)(x * scaleX);
				srcX = Math.min(srcX, img.width - 1);
		
				int srcColor = img.pixels[srcY * img.width + srcX];
				int alpha = (srcColor >> 24) & 0xFF;
				if (alpha == 0) continue; // skip transparent
				
				this.pixels[destY * destWidth + destX] = srcColor;
			}
		}
    }
}