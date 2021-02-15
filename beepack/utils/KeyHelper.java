package beepack.utils;

import net.minecraft.client.Minecraft;

import org.lwjgl.input.Keyboard;

import beepack.nakladka.BAUI;

public class KeyHelper {

	public static void KeyPressed(int k) {
		if(k == Keyboard.KEY_G) {
			Minecraft.getMinecraft().displayGuiScreen(new BAUI());
		}
	}
	
}
