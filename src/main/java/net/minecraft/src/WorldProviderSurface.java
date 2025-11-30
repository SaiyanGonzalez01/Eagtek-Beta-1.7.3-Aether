package net.minecraft.src;

import com.kcx.eagler.Reflectable;

public class WorldProviderSurface extends WorldProvider {
	protected void registerWorldChunkManager() {
		this.worldChunkMgr = new WorldChunkManager(this.worldObj);
		this.name = "overworld";
	}
}
