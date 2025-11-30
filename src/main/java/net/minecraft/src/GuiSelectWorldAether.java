package net.minecraft.src;

public class GuiSelectWorldAether extends GuiSelectWorld {
	private int musicID;

	public GuiSelectWorldAether(GuiScreen guiscreen, int i) {
		super(guiscreen);
		this.musicID = i;
	}

	protected void actionPerformed(GuiButton var1) {
		super.actionPerformed(var1);
		if(var1.id == 3) {
			this.mc.displayGuiScreen(new GuiCreateWorldAether(this, this.musicID));
		}

	}

	public void selectWorld(int i) {
		this.mc.theWorld = null;
		this.mc.thePlayer = null;
		GuiMainMenu.mmactive = false;

		GuiMainMenu.musicId = -1;
		GuiMainMenu.loadingWorld = true;
		super.selectWorld(i);
	}
}
