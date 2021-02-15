package beepack.managers;

import beepack.utils.Configuration;

public class ConfigManager {
	
	public void switchKey(boolean value){
		Configuration.setProperty("keystrokers", String.valueOf(value));
	}
	
	public boolean isKeyEnabled(){
		return Boolean.valueOf(Configuration.getProperty("keystrokers"));
	}
	
	public void switchModelPlayer(boolean value){
		Configuration.setProperty("modelplayer", String.valueOf(value));
	}
	
	public boolean isModelPlayerEnabled(){
		return Boolean.valueOf(Configuration.getProperty("modelplayer"));
	}
	
	public void switchFPS(boolean value){
		Configuration.setProperty("fpsshow", String.valueOf(value));
	}
	
	public boolean isFPSEnabled(){
		return Boolean.valueOf(Configuration.getProperty("fpsshow"));
	}
	
	public void switchOFCape(boolean value){
		Configuration.setProperty("OFcape", String.valueOf(value));
	}
	
	public boolean isOFCapeEnabled(){
		return Boolean.valueOf(Configuration.getProperty("OFcape"));
	}
	
	public void switchWings(boolean value){
		Configuration.setProperty("wings", String.valueOf(value));
	}
	
	public boolean isWingsEnabled(){
		return Boolean.valueOf(Configuration.getProperty("wings"));
	}
	
	
	public void switchItem(boolean value){
		Configuration.setProperty("item", String.valueOf(value));
	}
	
	public boolean isItemEnabled(){
		return Boolean.valueOf(Configuration.getProperty("item"));
	}
	
}
