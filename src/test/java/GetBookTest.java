import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import io.restassured.response.Response;

import util.Common;
import util.Endpoints;
import util.ExtentLogger;
import util.payloadStrings.*;
@Test

public class GetBookTest extends Base{
	
	public void getbook1() {
		
		ExtentLogger.info("Starting GET User API Test");
		
		Response response = given()
						  		.spec(requestSpec)
						  		.queryParam("ID","tew311")
						    .when()
						    	.get(Endpoints.GET_BOOK);
		
        ExtentLogger.logResponse(
                response.getStatusCode(),
                response.getBody().asPrettyString()
        );
		
		Assert.assertEquals(response.getStatusCode(), 200, "Invalid status code");
		System.out.println("Response Body:" + response.getBody().asString());
		Assert.assertTrue(response.jsonPath().getString("book_name").contains("small things"));
		Assert.assertEquals(response.jsonPath().getString("isbn[0]"), "tew");
		Assert.assertEquals(response.jsonPath().getString("aisle[0]"), "311");
		Assert.assertEquals(response.jsonPath().getString("author[0]"), "test1");
		
		
	}
	
	public void getbook2() {
		
		Response response = given()
							.spec(requestSpec)
							.queryParam("ID", "jdk008")
							.when()
							.get(Endpoints.GET_BOOK);
		
				response.then()
						.spec(responseSpec);
				
				Assert.assertEquals(response.jsonPath().getString("book_name[0]"), "Testing Profession");		
				Assert.assertEquals(response.jsonPath().getString("isbn[0]"), "jdk");
				Assert.assertEquals(response.jsonPath().getString("aisle[0]"), "452");
				
	}
	
	
}