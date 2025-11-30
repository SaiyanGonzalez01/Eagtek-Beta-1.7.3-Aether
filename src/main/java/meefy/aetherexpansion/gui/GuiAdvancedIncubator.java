package meefy.aetherexpansion.gui;

import meefy.aetherexpansion.blocks.tileentities.TileEntityAdvancedIncubator;
import meefy.aetherexpansion.containers.ContainerAdvancedIncubator;
import net.minecraft.src.GuiContainer;
import net.minecraft.src.InventoryPlayer;
import net.PeytonPlayz585.opengl.*;

public class GuiAdvancedIncubator extends GuiContainer {
	private TileEntityAdvancedIncubator IncubatorInventory;

	public GuiAdvancedIncubator(InventoryPlayer inventoryplayer, TileEntityAdvancedIncubator tileentityIncubator) {
		super(new ContainerAdvancedIncubator(inventoryplayer, tileentityIncubator));
		this.IncubatorInventory = tileentityIncubator;
	}

	protected void drawGuiContainerForegroundLayer() {
		this.fontRenderer.drawString("Advanced Incubator", 37, 6, 4210752);
		this.fontRenderer.drawString("Inventory", 8, this.ySize - 96 + 2, 4210752);
	}

	protected void drawGuiContainerBackgroundLayer(float f) {
		int i = this.mc.renderEngine.getTexture("/aether/gui/incubator.png");
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		this.mc.renderEngine.bindTexture(i);
		int j = (this.width - this.xSize) / 2;
		int k = (this.height - this.ySize) / 2;
		this.drawTexturedModalRect(j, k, 0, 0, this.xSize, this.ySize);
		int i1;
		if(this.IncubatorInventory.isBurning()) {
			i1 = this.IncubatorInventory.getBurnTimeRemainingScaled(12);
			this.drawTexturedModalRect(j + 74, k + 47 - i1, 176, 12 - i1, 14, i1 + 2);
		}

		i1 = this.IncubatorInventory.getCookProgressScaled(54);
		this.drawTexturedModalRect(j + 103, k + 70 - i1, 179, 70 - i1, 10, i1);
	}
}
