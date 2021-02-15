package beepack.utils;

import java.io.File;
import java.util.Scanner;

public class Loader {
	
	private Scanner x;
	
	public void openFile(){
		try{
			x = new Scanner(new File("config.beepack"));
		}
		catch(Exception e){
			System.out.println("Cannot load configuration file");
			System.exit(0);
		}
	}

}
