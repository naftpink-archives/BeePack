package beepack.managers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;

import net.minecraft.client.Minecraft;
import beepack.gui.BlacklistGui;
import beepack.users.BlacklistUser;

public class BlacklistManager {

	private static ArrayList<BlacklistUser> players = new ArrayList<BlacklistUser>();
	
	public void loadBlacklist() {
	    players.clear();
	    try {
	      URL website = new URL("https://example.com/beepack/api/blacklists.txt");
	      URLConnection connection = website.openConnection();
	      BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	      String inputLine;
	      while ((inputLine = in.readLine()) != null) {
	        //if (inputLine.contains(" ")) {
	    	  if (inputLine.contains(";")) {
	          String name = "";
	          String admin = "";
	          String reason = "";
	          //String[] ss = inputLine.split(" ");
	          String[] ss = inputLine.split(";");
	          name = ss[0];
	          admin = ss[1];
	          reason = ss[2];
	          players.add(new BlacklistUser(name, admin, reason));
	        } 
	      } 
	    } catch (IOException iOException) {}
	  }
	public void checkBlacklist(String name) {
		for(BlacklistUser u : players) {
				if(u.getName().equalsIgnoreCase(name)) {
					Minecraft.getMinecraft().displayGuiScreen(new BlacklistGui(name, u.getAdmin(), u.getReason()));
				}
		}
	}
}
