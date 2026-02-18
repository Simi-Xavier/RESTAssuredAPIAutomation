package util;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader{
	
	
	private static Properties prop = new Properties();
	
	static {
		try {
			 InputStream is = ConfigReader.class
						.getClassLoader()
						.getSystemResourceAsStream("config.properties");
			prop.load(is);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static String getBaseURL(String env) {
		
		//read env from MAvan cmd line
		
		String envVal = System.getProperty("env");
		
		if (envVal==null) {
			envVal = "qa";
		}
		//Construct Key to fetch the baseURL for the mentioned env
		
		String envKey = envVal+".baseURL";
		return prop.getProperty(envKey);
		
	}
	
	public static String getConfigValue(String key) {
		return prop.getProperty(key);
	}
	
}