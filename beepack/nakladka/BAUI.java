package beepack.nakladka;

import java.awt.Color;
import java.io.IOException;

import beepack.Ustawienia;
import beepack.managers.ConfigManager;
import beepack.managers.UpdaterManager;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class BAUI extends GuiScreen {
	
	ConfigManager configmanager = new ConfigManager();
	UpdaterManager updatermanager = new UpdaterManager();

	public void initGui() {
		super.initGui();
		this.buttonList.clear();
		//this.buttonList.add(new GuiButton(1, this.width/2, this.height/2, 200, 20, "Example button"));
		this.buttonList.add(new GuiButton(1, this.width/2, this.height/2, 200, 20, configmanager.isKeyEnabled() ? "KeyStrokers: ON" : "KeyStrokers: OFF"));
		this.buttonList.add(new GuiButton(2, this.width/6, this.height/3, 200, 20, configmanager.isFPSEnabled() ? "FPS: ON" : "FPS: OFF"));
	}
	
	public void actionPerformed(GuiButton button) throws IOException {
		super.actionPerformed(button);
		if(button.id == 1) {
			button.displayString = (configmanager.isKeyEnabled() ? "KeyStrokers: ON" : "KeyStrokers: OFF");
			configmanager.switchKey(!configmanager.isKeyEnabled());	
		}
		if(button.id == 2) {
			button.displayString = (configmanager.isFPSEnabled() ? "FPS: ON" : "FPS: OFF");
			configmanager.switchFPS(!configmanager.isFPSEnabled());
		}
	}
	
	public void drawScreen(int mouseX, int mouseY, float partialTicks) {
		super.drawScreen(mouseX, mouseY, partialTicks);
		this.drawDefaultBackground();
		//this.drawString(fontRendererObj, "Pack version: " + UpdaterManager.yourVersion, 0, 0, Color.WHITE.getAlpha());
		//this.drawString(fontRendererObj, "BEMI created by the BeePack team (version: " + Ustawienia.BEMIv + ")", 200, 0+16, Color.GREEN.getAlpha());
		//this.drawCenteredString(fontRendererObj, "Test", 50, 50, Color.WHITE.getAlpha());
	}
}
