package net.minecraft.src.forge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.src.Block;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ModLoader;
import net.minecraft.src.MovingObjectPosition;
import net.minecraft.src.RenderBlocks;
import net.minecraft.src.RenderGlobal;
import net.minecraft.src.Tessellator;
import net.PeytonPlayz585.opengl.*;

public class ForgeHooksClient {
	static LinkedList<net.minecraft.src.forge.IHighlightHandler> highlightHandlers = new LinkedList();
	static HashMap tessellators = new HashMap();
	static HashMap textures = new HashMap();
	static boolean inWorld = false;
	static HashSet renderTextureTest = new HashSet();
	static ArrayList<List> renderTextureList = new ArrayList();
	static int renderPass = -1;

	public static boolean onBlockHighlight(RenderGlobal renderglobal, EntityPlayer player, MovingObjectPosition mop, int i, ItemStack itemstack, float f) {
		Iterator var6 = highlightHandlers.iterator();

		IHighlightHandler handler;
		do {
			if(!var6.hasNext()) {
				return false;
			}

			handler = (IHighlightHandler)var6.next();
		} while(!handler.onBlockHighlight(renderglobal, player, mop, i, itemstack, f));

		return true;
	}

	public static boolean canRenderInPass(Block block, int pass) {
		if(block instanceof IMultipassRender) {
			IMultipassRender impr = (IMultipassRender)block;
			return impr.canRenderInPass(pass);
		} else {
			return pass == block.getRenderBlockPass();
		}
	}

	protected static void bindTessellator(int tex, int sub) {
		List key = Arrays.asList(new Integer[]{Integer.valueOf(tex), Integer.valueOf(sub)});
		Tessellator t;
		if(!tessellators.containsKey(key)) {
			t = new Tessellator();
			tessellators.put(key, t);
		} else {
			t = (Tessellator)tessellators.get(key);
		}

		if(inWorld && !renderTextureTest.contains(key)) {
			renderTextureTest.add(key);
			renderTextureList.add(key);
			t.startDrawingQuads();
			t.setTranslationD(Tessellator.firstInstance.xOffset, Tessellator.firstInstance.yOffset, Tessellator.firstInstance.zOffset);
		}

		Tessellator.instance = t;
	}

	protected static void bindTexture(String name, int sub) {
		int n;
		if(!textures.containsKey(name)) {
			n = ModLoader.getMinecraftInstance().renderEngine.getTexture(name);
			textures.put(name, Integer.valueOf(n));
		} else {
			n = ((Integer)textures.get(name)).intValue();
		}

		if(!inWorld) {
			Tessellator.instance = Tessellator.firstInstance;
			GL11.glBindTexture(GL11.GL_TEXTURE_2D, n);
		} else {
			bindTessellator(n, sub);
		}
	}

	protected static void unbindTexture() {
		Tessellator.instance = Tessellator.firstInstance;
		if(!inWorld) {
			GL11.glBindTexture(GL11.GL_TEXTURE_2D, ModLoader.getMinecraftInstance().renderEngine.getTexture("/terrain.png"));
		}
	}

	public static void beforeRenderPass(int pass) {
		renderPass = pass;
		Tessellator.instance = Tessellator.firstInstance;
		Tessellator.renderingWorldRenderer = true;
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, ModLoader.getMinecraftInstance().renderEngine.getTexture("/terrain.png"));
		renderTextureTest.clear();
		renderTextureList.clear();
		inWorld = true;
	}

	public static void afterRenderPass(int pass) {
		renderPass = -1;
		inWorld = false;
		Iterator var1 = renderTextureList.iterator();

		while(var1.hasNext()) {
			List l = (List)var1.next();
			Integer[] tn = (Integer[])((Integer[])l.toArray());
			GL11.glBindTexture(GL11.GL_TEXTURE_2D, tn[0].intValue());
			Tessellator t = (Tessellator)tessellators.get(l);
			t.draw();
		}

		GL11.glBindTexture(GL11.GL_TEXTURE_2D, ModLoader.getMinecraftInstance().renderEngine.getTexture("/terrain.png"));
		Tessellator.instance = Tessellator.firstInstance;
		Tessellator.renderingWorldRenderer = false;
	}

	public static void beforeBlockRender(Block block, RenderBlocks renderblocks) {
		if(block instanceof ITextureProvider && renderblocks.overrideBlockTexture == -1) {
			ITextureProvider itp = (ITextureProvider)block;
			bindTexture(itp.getTextureFile(), 0);
		}

	}

	public static void afterBlockRender(Block block, RenderBlocks renderblocks) {
		if(block instanceof ITextureProvider && renderblocks.overrideBlockTexture == -1) {
			unbindTexture();
		}

	}

	public static void overrideTexture(Object o) {
		if(o instanceof ITextureProvider) {
			GL11.glBindTexture(GL11.GL_TEXTURE_2D, ModLoader.getMinecraftInstance().renderEngine.getTexture(((ITextureProvider)((ITextureProvider)o)).getTextureFile()));
		}

	}
}
