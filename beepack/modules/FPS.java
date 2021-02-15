package beepack.modules;

import net.minecraft.client.Minecraft;

public class FPS {
	
	private int x;
	private int y;
	
	public FPS(int x, int y){
		this.x = x;
		this.y = y;
	}
	
	public void render(int x, int y) {
		String name = "FPS: " + Minecraft.getMinecraft().getDebugFPS();
		String name1 = "X: " + Minecraft.getMinecraft().thePlayer.posX;
		String name2 = "Y: " + Minecraft.getMinecraft().thePlayer.posY;
		String name3 = "Z: " + Minecraft.getMinecraft().thePlayer.posZ;
		Minecraft.getMinecraft().fontRendererObj.drawString(name, x + this.x + 0, y + this.y + 0, 0x80b81228);
		//Minecraft.getMinecraft().fontRendererObj.drawString(name1, x + this.x + 100, y + this.y + 100+16, 0x80b81228);
		//Minecraft.getMinecraft().fontRendererObj.drawString(name2, x + this.x + 102, y + this.y + 102, 0x80b81228);
		//Minecraft.getMinecraft().fontRendererObj.drawString(name3, x + this.x + 104, y + this.y + 104, 0x80b81228);
	}

}
