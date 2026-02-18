package base;


import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import io.restassured.response.*;

import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import io.restassured.builder.*;


import util.ConfigReader;
import util.ExtentLogger;


public class Base {
	
	protected static RequestSpecification requestSpec;
	protected static ResponseSpecification responseSpec;
	
		
    	// getting URLs from config.properties file
		static String baseURL = ConfigReader.getBaseURL("baseURL");
	
		//getting headers values from config.properties file
		 static String contentType = ConfigReader.getConfigValue("contentType");
		
		static {
			  requestSpec = new RequestSpecBuilder()
				     .setBaseUri(baseURL)
				     .addHeader("Content-Type", contentType)
				     .addHeader("Accept", "application/json")
				     .build();
				}
		
		static {
			   responseSpec = new ResponseSpecBuilder()
					    .expectStatusCode(200)
					    .expectContentType("application/json")
					    .build();
		}
		
		
		@BeforeClass
	    public static RequestSpecification getRequestSpec() {
	        return requestSpec;
	    
	    }
		
		@AfterClass
		public void tearDown() {
			System.out.println("Teardown executed");
		}

		  @BeforeMethod
		    public void setUp(java.lang.reflect.Method method) {
		        ExtentLogger.createTest(method.getName());
		    }

		    @AfterMethod
		    public void tearDown(ITestResult result) {
		        ExtentLogger.logResult(result);
		    }

		    @AfterSuite
		    public void afterSuite() {
		        ExtentLogger.flushReport();
		    }
		
 
		
		//end points 
		
		
	/*		public static void main(String[] args) throws Exception {
		AddBook addbook = new AddBook();
		
		//Validate a library add method
		
		RestAssured.baseURI = "http://216.10.245.166";
		RestAssured.given().log().all().header("Content-Type", "application/json")
		
		/*.body("{\n" +
		        "  \"name\": \"Variations of Life\",\n" +
		        "  \"isbn\": \"xdy\",\n" +
		        "  \"aisle\": \"986\",\n" +
		        "  \"author\": \"Samuel\"\n" +
		        "}").when().post("/Library/Addbook.php")*/
		
		
	/*	
		.body(addbook.newBookDetails())
		.when().post("/Library/Addbook.php")		
		.then().log().all().statusCode(200).body("Msg", equalTo("successfully added"));
		
*/		
	
	
	
		
}

