package beepack.gui;

import java.awt.Color;
import java.io.IOException;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class BlacklistGui extends GuiScreen {

	
	private String name;
	private String admin;
	private String reason;
	
	public BlacklistGui(String name, String admin, String reason) {
		this.name = name;
		this.admin = admin;
		this.reason = reason;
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
		this.drawCenteredString(fontRendererObj, "Blacklist", this.width/2, this.height/2, Color.BLUE.getAlpha());
		this.drawCenteredString(fontRendererObj, "Username: " + name, this.width/2, this.height/2+16+16+16, Color.CYAN.getAlpha());
		this.drawCenteredString(fontRendererObj, "Reason: " + reason, this.width/2, this.height/2+16+16, Color.CYAN.getAlpha());
		this.drawCenteredString(fontRendererObj, "Admin: " + admin, this.width/2, this.height/2+16, Color.CYAN.getAlpha());
	}
	
}
