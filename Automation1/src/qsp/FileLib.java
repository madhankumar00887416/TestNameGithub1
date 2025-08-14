package qsp;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * This is generic class for DataDrivenTesting
 * 
 * @author User
 */
public class FileLib {
/**
 * This is generic method for reading the data from property file
 * @throws IOException 
 */
	public String getPropertyData(String key) throws IOException  {
	FileInputStream fis = new FileInputStream("./data/commondataproperty");	
	Properties p = new Properties();
	p.load(fis);
	String data = p.getProperty(key);
	return data;
		
	}
	
	
	

}
