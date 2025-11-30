package meefy.aetherexpansion.gui;

import java.util.Iterator;
import meefy.aetherexpansion.blocks.tileentities.TileEntityLoreBookshelf;
import meefy.aetherexpansion.containers.ContainerLoreBookshelf;
import net.minecraft.src.Container;
import net.minecraft.src.GuiContainer;
import net.minecraft.src.GuiLore;
import net.minecraft.src.InventoryPlayer;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Lore;
import net.PeytonPlayz585.opengl.*;

public class GuiLoreBookshelf extends GuiContainer {
	private TileEntityLoreBookshelf tileentity;
	private int type = 0;

	public GuiLoreBookshelf(Container var1) {
		super(var1);
	}

	public GuiLoreBookshelf(InventoryPlayer inventory, TileEntityLoreBookshelf tileentity) {
		super(new ContainerLoreBookshelf(inventory));
		this.tileentity = tileentity;
	}

	protected void drawGuiContainerForegroundLayer() {
		this.fontRenderer.drawString("Book Of Lore", 37, 18, 4210752);
		this.fontRenderer.drawString("Volume " + (this.type + 1), 47, 28, 4210752);
		switch(this.type) {
		case 0:
			this.fontRenderer.drawString("The Surface", 37, 38, 4210752);
			break;
		case 1:
			this.fontRenderer.drawString("The Nether", 37, 38, 4210752);
			break;
		case 2:
			this.fontRenderer.drawString("The Aether", 37, 38, 4210752);
		}

		this.fontRenderer.drawString("Item : ", 46, 72, 4210752);
		ItemStack item = ((ContainerLoreBookshelf)this.inventorySlots).loreSlot.getStackInSlot(0);
		if(item != null) {
			Iterator i$ = GuiLore.lores.iterator();

			while(i$.hasNext()) {
				Lore lore = (Lore)i$.next();
				if(lore.equals(item) && lore.type == this.type) {
					this.fontRenderer.drawString(lore.name, 134, 14, 4210752);
					this.fontRenderer.drawString(lore.line1, 134, 28, 4210752);
					this.fontRenderer.drawString(lore.line2, 134, 38, 4210752);
					this.fontRenderer.drawString(lore.line3, 134, 48, 4210752);
					this.fontRenderer.drawString(lore.line4, 134, 58, 4210752);
					this.fontRenderer.drawString(lore.line5, 134, 68, 4210752);
					this.fontRenderer.drawString(lore.line6, 134, 78, 4210752);
					break;
				}
			}
		}

	}

	public void onGuiClosed() {
		super.onGuiClosed();
		this.inventorySlots.onCraftGuiClosed(this.mc.thePlayer);
	}

	protected void mouseClicked(int i, int j, int k) {
		super.mouseClicked(i, j, k);
		int l = (this.width - this.xSize) / 2;
		int i1 = (this.height - this.ySize) / 2;
		i -= l;
		j -= i1;
		if(i >= 219 && i <= 238 && j <= 99 && j >= 86) {
			if(k == 0) {
				if(this.type != 0 && this.type != 1) {
					this.type = 0;
				} else {
					++this.type;
				}
			} else if(k == 1) {
				if(this.type != 2 && this.type != 1) {
					this.type = 2;
				} else {
					--this.type;
				}
			}
		}

	}

	protected void drawGuiContainerBackgroundLayer(float f) {
		this.xSize = 256;
		this.ySize = 195;
		int i;
		if(this.type == 0) {
			i = this.mc.renderEngine.getTexture("/meefy/aetherexpansion/gui/OverworldLore.png");
		} else if(this.type == 1) {
			i = this.mc.renderEngine.getTexture("/meefy/aetherexpansion/gui/NetherLore.png");
		} else {
			i = this.mc.renderEngine.getTexture("/meefy/aetherexpansion/gui/AetherLore.png");
		}

		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		this.mc.renderEngine.bindTexture(i);
		int j = (this.width - this.xSize) / 2;
		int k = (this.height - this.ySize) / 2;
		this.drawTexturedModalRect(j, k, 0, 0, this.xSize, this.ySize);
	}
}
