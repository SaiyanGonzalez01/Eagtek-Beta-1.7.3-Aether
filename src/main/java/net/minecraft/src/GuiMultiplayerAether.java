package net.minecraft.src;

import net.PeytonPlayz585.input.Keyboard;

public class GuiMultiplayerAether extends GuiMultiplayer {
	private boolean mainMenu = false;
	private int musicID;
	private GuiScreen parentScreen;

	public GuiMultiplayerAether(GuiScreen guiscreen, int i) {
		super(guiscreen);
		this.parentScreen = guiscreen;
		this.musicID = i;
	}

	public void onGuiClosed() {
		Keyboard.enableRepeatEvents(false);
		if(!this.mainMenu) {
			this.mc.theWorld = null;
			this.mc.thePlayer = null;
			GuiMainMenu.mmactive = false;
			this.mc.ingameGUI = new GuiIngame(this.mc);


			GuiMainMenu.loadingWorld = true;
			GuiMainMenu.musicId = -1;
		}
	}

	protected void actionPerformed(GuiButton guibutton) {
		if(guibutton.id == 1) {
			this.mainMenu = true;
			this.mc.displayGuiScreen(this.parentScreen);
		} else {
			super.actionPerformed(guibutton);
		}

	}
}
