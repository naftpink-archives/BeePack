package beepack.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.settings.KeyBinding;

import org.lwjgl.input.Keyboard;

public class Key {

		private int x;
		private int y;
		private boolean press = false;
		private KeyBinding k;
		public Key(KeyBinding k, int x, int y) {
			this.x = x;
			this.y = y;
			this.k = k;
		}
	
	
	public void render(int x, int y) {
		String name = Keyboard.getKeyName(k.getKeyCode());
		boolean pressed = k.isKeyDown();
		if(!pressed) {
			Gui.drawRect(x + this.x, y + this.y, x + this.x + 22, y + this.y + 22, 2013265920);
			Minecraft.getMinecraft().fontRendererObj.drawString(name, x + this.x + 8, y + this.y + 8, 0x80b81228);
		} else {
			Gui.drawRect(x + this.x, y + this.y, x + this.x + 22, y + this.y + 22, 0x80979899);
			Minecraft.getMinecraft().fontRendererObj.drawString(name, x + this.x + 8, y + this.y + 8, 0x80b81228);
		
		}
	}
	
}
