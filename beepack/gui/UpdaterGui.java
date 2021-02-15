package beepack.gui;

import java.awt.Color;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class UpdaterGui extends GuiScreen {

	
	private String oldversion;
	private String newversion;
	
	public UpdaterGui(String oldversion, String newversion) {
		this.oldversion = oldversion;
		this.newversion = newversion;
	}
	
	public void initGui() {
		super.initGui();
		this.buttonList.clear();
		
		}
	public void actionPerformed(char typedChar, int keyCode) throws IOException {
		super.keyTyped(typedChar, keyCode);
				
	}
	
	public void drawScreen(int mouseX, int mouseY, float partialTicks) {
		super.drawScreen(mouseX, mouseY, partialTicks);
		this.drawDefaultBackground();
		this.drawCenteredString(fontRendererObj, "Update", this.width/2, this.height/2, Color.BLUE.getAlpha());
		this.drawCenteredString(fontRendererObj, "Latest version: " + newversion, this.width/2, this.height/2+16+16, Color.CYAN.getAlpha());
		this.drawCenteredString(fontRendererObj, "Your version: " + oldversion, this.width/2, this.height/2+16+16+16, Color.CYAN.getAlpha());
		this.drawCenteredString(fontRendererObj, "You can download the new version on our website", this.width/2, this.height/2+16+16+16+16, Color.CYAN.getAlpha());
		}
	
}
