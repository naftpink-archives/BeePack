package beepack.managers;

import java.net.URL;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import net.minecraft.client.Minecraft;

public class UtilsManager {
	
	public HashMap<String, Integer> users_wings = new HashMap<String, Integer>();
	
	@SuppressWarnings("resource")
	public void load(){
		try{
			Scanner sc = new Scanner(new URL("https://example.com/beepack/api/wings.txt").openStream());
			while (sc.hasNext()){
				String[] chuj = sc.next().split(";", 2);
				String nick1 = chuj[0];
				int id1 = Integer.parseInt(chuj[1]);
				users_wings.put(nick1, Integer.parseInt(chuj[1]));
				
			}
		}
		catch (Exception e){
			e.printStackTrace();
		}
		
	}
}
