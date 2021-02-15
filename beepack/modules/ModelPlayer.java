package beepack.modules;

import beepack.gui.GuiInGameNew;
import beepack.managers.ConfigManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;

public class ModelPlayer extends GuiInGameNew {
	
	public ModelPlayer(Minecraft mcIn) {
		super(mcIn);
	}

	ConfigManager configmanager = new ConfigManager();

	public void renderGameOverlay(int scaledW, int scaledH, float partialTicks) {
		if(!configmanager.isModelPlayerEnabled()) return;
		if (!(this.mc.currentScreen instanceof GuiInventory))
        {
            GlStateManager.pushMatrix();
            GlStateManager.color(1.0F, 1.0F, 1.0F);
            GlStateManager.translate((float)2, (float)2, 0.0F);
            RenderHelper.enableStandardItemLighting();
            GlStateManager.enableAlpha();
            GlStateManager.disableLighting();
            GlStateManager.shadeModel(7424);
            GlStateManager.enableAlpha();
            GlStateManager.enableDepth();
            GlStateManager.rotate((float) 0, 0.0F, 0.0F, 0.0F);
            GuiInventory.drawEntityOnScreen(20, 80, 30, 0.0F, 0.0F, Minecraft.getMinecraft().thePlayer);
            GlStateManager.depthFunc(515);
            GlStateManager.resetColor();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableDepth();
            GlStateManager.popMatrix();
        }
    }

}
