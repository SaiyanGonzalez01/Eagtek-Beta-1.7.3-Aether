package net.minecraft.src;

import net.mine_diver.aetherapi.impl.proxy.WorldProviderAetherProxy;

public class DimensionAether extends DimensionBase {
	public DimensionAether() {
		super(3, WorldProviderAetherProxy.class, TeleporterAether.class);
	}
}
