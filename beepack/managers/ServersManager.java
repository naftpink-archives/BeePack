package beepack.managers;

import io.netty.buffer.Unpooled;

import java.awt.TextComponent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;

import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.Minecraft;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import beepack.Ustawienia;
import beepack.enums.AuthType;
import beepack.servers.ServersXD;
import beepack.users.BlacklistUser;

public class ServersManager {
	
	private ArrayList<ServersXD> servers = new ArrayList<ServersXD>();
	public String serwerip;
	
	public void loadServers() {
	    servers.clear();
	    try {
	      URL website = new URL("https://example.com/beepack/api/validation/servers.txt");
	      URLConnection connection = website.openConnection();
	      BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	      String inputLine;
	      while ((inputLine = in.readLine()) != null) {
	    	  if (inputLine.contains(";")) {
		          String serverip = "";
		          String owner = "";
		          //String[] ss = inputLine.split(" ");
		          String[] ss = inputLine.split(";");
		          serverip = ss[0];
		          owner = ss[1];
		          servers.add(new ServersXD(serverip, owner));
	    	  } 
	    }
	    }	catch (IOException iOException) {}
	  }
	
	
	@SuppressWarnings("unlikely-arg-type")
	public void checkServer(String serwerip, final NetworkManager netManager) {
				if(servers.contains(serwerip)) {
					netManager.sendPacket(new C17PacketCustomPayload(Ustawienia.pakiet, (new PacketBuffer(Unpooled.buffer())).writeString(ClientBrandRetriever.getClientModName())));
				}	
	}
}
