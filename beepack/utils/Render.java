package beepack.utils;

import beepack.managers.ConfigManager;
import beepack.modules.FPS;
import beepack.modules.Key;
import beepack.modules.ModelPlayer;
import beepack.nakladka.BAUI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;

public class Render {
    public static int x = 0;
       public static int y = 0;
    public Key[] k;
    public FPS fps;
    public ModelPlayer modelplayer;
    public Minecraft mc = Minecraft.getMinecraft();
    Integer s = mc.getDebugFPS();
    ConfigManager configmanager = new ConfigManager();
    
    public Render() {
        k = new Key[4];
        k[0] = new Key(mc.gameSettings.keyBindForward, 26, 2);
        k[1] = new Key(mc.gameSettings.keyBindBack, 26, 26);
        k[2] = new Key(mc.gameSettings.keyBindLeft, 2, 26);
        k[3] = new Key(mc.gameSettings.keyBindRight, 50, 26);
        //k[4] = new Key(mc.gameSettings.keyBindJump, 26, 40);
        fps = new FPS(0, 0);
        modelplayer = new ModelPlayer(mc);
    }
    
    public void render() {
    	if(!mc.gameSettings.showDebugInfo){
    		if(configmanager.isKeyEnabled()) {
    			for(Key ke : k) {
    				ke.render(x, y);
    			}
    		}
    		if(configmanager.isFPSEnabled()){
                	fps.render(x, y);
    		}
    	}
    }
}