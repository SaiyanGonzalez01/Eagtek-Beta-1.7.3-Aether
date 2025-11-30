package net.minecraft.src;

public class GuiConnectFailed extends GuiScreen {
	private String errorMessage;
	private String errorDetail;

	public GuiConnectFailed(String s, String s1, Object[] aobj) {
		StringTranslate stringtranslate = StringTranslate.getInstance();
		this.errorMessage = stringtranslate.translateKey(s);
		if(aobj != null) {
			this.errorDetail = stringtranslate.translateKeyFormat(s1, aobj);
		} else {
			this.errorDetail = stringtranslate.translateKey(s1);
		}

	}

	public void updateScreen() {
	}

	protected void keyTyped(char c, int i) {
	}

	public void initGui() {
		StringTranslate stringtranslate = StringTranslate.getInstance();
		this.controlList.clear();
		this.controlList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120 + 12, stringtranslate.translateKey("gui.toMenu")));
	}

	protected void actionPerformed(GuiButton guibutton) {
		if(guibutton.id == 0) {
			this.mc.displayGuiScreen(new GuiMainMenu());
		}

	}

	public void drawScreen(int i, int j, float f) {
		this.drawDefaultBackground();
		this.drawCenteredString(this.fontRenderer, this.errorMessage, this.width / 2, this.height / 2 - 50, 16777215);
		String[] as = this.errorDetail.split("\n");

		for(int k = 0; k < as.length; ++k) {
			this.drawCenteredString(this.fontRenderer, as[k], this.width / 2, this.height / 2 - 10 + k * 10, 16777215);
		}

		super.drawScreen(i, j, f);
	}
}
