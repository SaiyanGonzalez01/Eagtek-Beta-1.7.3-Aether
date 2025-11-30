package net.minecraft.src;


public class GuiCreateWorldAether extends GuiCreateWorld {
	private int musicID;

	public GuiCreateWorldAether(GuiScreen guiscreen, int i) {
		super(guiscreen);
		this.musicID = i;
	}

	protected void actionPerformed(GuiButton guiscreen) {
		this.mc.theWorld = null;
		this.mc.thePlayer = null;
		GuiMainMenu.mmactive = false;

		GuiMainMenu.musicId = -1;
		GuiMainMenu.loadingWorld = true;
		super.actionPerformed(guiscreen);
	}
}
