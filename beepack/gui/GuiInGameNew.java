package beepack.gui;

import beepack.utils.Render;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import optfine.Config;

public class GuiInGameNew extends GuiIngame {


	protected final Minecraft mc;
	private final Render red;
	
	 public GuiInGameNew(Minecraft mcIn) {
		 super(mcIn);
	     this.mc = mcIn;
	     red = new Render();
	    }
	 
	 
	 @Override
	 public void renderGameOverlay(float partialTicks) {
		 super.renderGameOverlay(partialTicks);
		 red.render();
	 }
}
