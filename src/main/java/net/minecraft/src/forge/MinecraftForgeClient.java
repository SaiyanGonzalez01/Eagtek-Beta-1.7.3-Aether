package net.minecraft.src.forge;

import net.minecraft.src.Block;
import net.minecraft.src.Item;
import net.minecraft.src.ModLoader;
import net.minecraft.src.RenderBlocks;

public class MinecraftForgeClient {
	private static ICustomItemRenderer[] customItemRenderers = new ICustomItemRenderer[Item.itemsList.length];

	public static void registerHighlightHandler(IHighlightHandler handler) {
		ForgeHooksClient.highlightHandlers.add(handler);
	}

	public static void bindTexture(String name, int sub) {
		ForgeHooksClient.bindTexture(name, sub);
	}

	public static void bindTexture(String name) {
		ForgeHooksClient.bindTexture(name, 0);
	}

	public static void unbindTexture() {
		ForgeHooksClient.unbindTexture();
	}

	public static void preloadTexture(String texture) {
		ModLoader.getMinecraftInstance().renderEngine.getTexture(texture);
	}

	public static void renderBlock(RenderBlocks rb, Block bl, int i, int j, int k) {
		ForgeHooksClient.beforeBlockRender(bl, rb);
		rb.renderBlockByRenderType(bl, i, j, k);
		ForgeHooksClient.afterBlockRender(bl, rb);
	}

	public static int getRenderPass() {
		return ForgeHooksClient.renderPass;
	}

	public static void registerCustomItemRenderer(int itemID, ICustomItemRenderer renderer) {
		customItemRenderers[itemID] = renderer;
	}

	public static ICustomItemRenderer getCustomItemRenderer(int itemID) {
		return customItemRenderers[itemID];
	}
}
