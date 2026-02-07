package obj.utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigFileReader {
	Properties pro;
	public ConfigFileReader() {
		try {
			File src = new File("./PropertiesFile/config.properties");
			FileInputStream fis = new FileInputStream(src);
			
			pro = new Properties();
			pro.load(fis);
			
			
		}catch(Exception e){
			System.out.println("Exception is ...."+e.getMessage());
			
		}
		
	}
	public String getChromePath() {
		String path = pro.getProperty(getChromePath());
		return path;
		
	}
    public String getAppURL() {
    	String Url = pro.getProperty("baseUrl");
    	return Url;
		
	}
    public String UName() {
    	String name = pro.getProperty("Uname");
    	return name;
    }
    public String PWord() {
    	String pswd = pro.getProperty("Psd");
    	return pswd;
    }
    public String signButton() {
    	String button = pro.getProperty("SignIn");
    	return button;
    }
    
	

}
