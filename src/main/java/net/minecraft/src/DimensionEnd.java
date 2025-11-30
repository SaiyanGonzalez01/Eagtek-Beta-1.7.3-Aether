package net.minecraft.src;

import net.mine_diver.aetherapi.impl.proxy.WorldProviderAetherProxy;

public class DimensionEnd extends DimensionBase {
	public DimensionEnd() {
		super(1, WorldProviderSky.class, Teleporter.class);
	}
}
