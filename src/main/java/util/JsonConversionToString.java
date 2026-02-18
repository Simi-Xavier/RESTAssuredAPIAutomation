package util;

import org.json.JSONObject;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;


public class JsonConversionToString{
	
	
	public static String getPayLoadToString(String jsonVar, String fileName) throws Exception{
		
		InputStream is = JsonConversionToString.class
						.getClassLoader()
						.getResourceAsStream("json/"+fileName);
		
        if (is == null) {
            throw new RuntimeException("File not found: " + fileName);
        }
		
		String content = new String(is.readAllBytes(), StandardCharsets.UTF_8);
		
		JSONObject jsonObject = new JSONObject(content);
		
		JSONObject payloadContent = jsonObject.getJSONObject(jsonVar);
		
		return payloadContent.toString();

		
	}
	
	
	
	
}