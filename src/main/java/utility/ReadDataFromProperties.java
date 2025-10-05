package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataFromProperties {
	
	public static String readproperty(String key) throws IOException {
		
		//create properties
			Properties prop = new Properties();
			
			//create stream b/w editor and properties file
			FileInputStream fis = new FileInputStream(".\\src\\main\\resources\\Configuration.properties");
			
			//load the stream to properties
			prop.load(fis);
			
			//read data from properties file
			String data = prop.getProperty(key);
			return data;
		}

}
