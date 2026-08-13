package com.comcast.crm.generic.fileutility;
import java.io.FileReader;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonUtility {
	public String getDataFromJsonFile(String key) throws Throwable {
		FileReader fileR= new FileReader("./confifAppData/appCommondata.json");
		JSONParser pa=new JSONParser();
		Object obj = pa.parse(fileR);
		JSONObject map=(JSONObject) obj;
		String data=(String) map.get(key);
		return data;
		
		 
	}
}
