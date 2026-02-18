package util;

import java.util.HashMap;
import java.util.Map;

public class GenericHeaders{
	
	
	public static Map<String, String> getHeaderDetails(){
		
		
		Map<String, String> headers = new HashMap<>();
		
		headers.put("Content-Type", "application/json");
		
		
		return headers;
		
		
		
	}
	
	
	
}