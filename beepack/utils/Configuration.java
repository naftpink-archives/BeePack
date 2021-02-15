package beepack.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import net.minecraft.client.Minecraft;

public class Configuration {

    private static Properties properties = new Properties();
    private static Map<String, String> propertiesMap = new ConcurrentHashMap<String, String>();
	
    private final static File dirFile = new File(System.getenv("APPDATA") + File.separator + ".beepack");
    //private final static File dirFile = new File(Minecraft.getMinecraft().mcDataDir + ".." + ".beepack");
    private final static File configFile = new File(dirFile, "config.beepack");

    public final static void load() {
        if (!dirFile.exists()) dirFile.mkdir();
        if (!configFile.exists()) {
            try {
				configFile.createNewFile();
			} catch (IOException e) { e.printStackTrace(); }
        }
        FileInputStream stream;
		try {
			stream = new FileInputStream(configFile);
			properties.load(stream);
		} catch (Exception e1) { e1.printStackTrace(); }
        propertiesMap.clear();
        properties.stringPropertyNames().forEach(new Consumer<String>() { @Override public void accept(String property) { propertiesMap.put(property, properties.getProperty(property)); } });
    }

    private static void save() throws Exception {
        if (configFile != null) {
            final FileOutputStream stream = new FileOutputStream(configFile);
            propertiesMap.forEach(new BiConsumer<String, String>() {
				@Override
				public void accept(String property, String value) {
					properties.setProperty(property, value);
				}
			});
            properties.store(stream, null);
        }
    }

    public static String getProperty(String property) { return propertiesMap.get(property); }

    public static void setProperty(String property, String value) {
        propertiesMap.remove(property);
        propertiesMap.put(property, value);
        try {
            save();
            Configuration config = new Configuration();
            config.load();
        } catch (Exception ex) { ex.printStackTrace(); }
    }
}
