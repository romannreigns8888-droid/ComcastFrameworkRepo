package com.comcast.crm.generic.fileutility;

import java.io.FileReader;
import java.io.FileNotFoundException;


import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {
	
	
	
	public String getDataFromJsonFile (String key) throws Throwable, ParseException {
		FileReader fileR = new FileReader("./data/Json.json");
		
        JSONParser par = new JSONParser();
        Object obj = par.parse(fileR);
                
       

        // Step 2: Convert Java object into JSON object using downcasting
        JSONObject map = (JSONObject) obj;

        // Step 3: Get the value from JSON file using key
      
        String data = (String) map.get(key);
        return data;
		
	}
}
