package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.util.Properties;

public class Fileutility {

	public String getDataFrompropertiesFile(String Key) throws Throwable {
		
		FileInputStream fis = new FileInputStream("./data/commondata.properties");
		Properties pObj = new Properties();
		pObj.load(fis);
		String data = pObj.getProperty(Key);
		
		return data;
	
} 
}
