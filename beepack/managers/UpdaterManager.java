package beepack.managers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;

import net.minecraft.client.Minecraft;
import beepack.Ustawienia;
import beepack.gui.BlacklistGui;
import beepack.users.BlacklistUser;

public class UpdaterManager {

	
	public static String yourVersion = Ustawienia.version;
	public static String newVersion;
	
	public void checkVersion() {
	    try {
	      URL website = new URL("https://example.com/beepack/api/validation/ver.txt");
	      URLConnection connection = website.openConnection();
	      BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	      String inputLine;
	      while ((inputLine = in.readLine()) != null) {
	          String name = inputLine;
	          newVersion = name;
	      } 
	    } catch (IOException iOException) {}
	  }
	
}
