package util;

import io.restassured.response.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

public class Common{
	
	public static void validatePostResponse(Response response) {
		
		//status code validation
		
		Assert.assertEquals(response.getStatusCode(), 200, "Status code mismatched");
		
		Assert.assertTrue(response.getContentType().contains("application/json"), "Invalid content type");
		
		//Body Validation
		
		response.then()
				.assertThat()
				.body("$", notNullValue());
			//	.body("id", notNullValue());
				
		
		
	}
}

