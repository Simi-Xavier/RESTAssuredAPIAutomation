
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;

import base.Base;
import io.restassured.response.Response;

import util.Common;
import util.Endpoints;
import util.payloadStrings.*;

public class AddBookTest extends Base{
	
	public AddBookTest() {};
	
	AddBook addbook = new AddBook();
	@Test
	public void addBook() throws Exception {
		

		given()
			.spec(getRequestSpec())
			.body(addbook.newBookDetails())
		.when()
			.post(Endpoints.ADD_BOOK)
		.then()
			.statusCode(200)
			.body("Msg", equalTo("successfully added"));
	}
	
	@Test
	public void addBook2() throws Exception {
		
		
		Response response = given()
								.spec(getRequestSpec())
								.body(addbook.addBook2())
							.when()
								.post(Endpoints.ADD_BOOK);
		
		Common.validatePostResponse(response);
	}
}