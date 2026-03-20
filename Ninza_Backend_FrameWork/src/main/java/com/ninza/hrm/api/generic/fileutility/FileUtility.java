package com.ninza.hrm.api.generic.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	private FileInputStream fis;
	
	public String getDataFromPropertiesFile(String key) throws IOException {
		fis= new FileInputStream("./src/main/resources/ConfigEnvData.properties");
		Properties prop= new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;
	} 
}
