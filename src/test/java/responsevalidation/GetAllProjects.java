package responsevalidation;

import static org.hamcrest.Matchers.*;


import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class GetAllProjects {
	@Test
	public void getAllProjects() {
		given()
		.contentType(ContentType.JSON)
		.body("")
		
		
		
		.when()
		.post("http://49.249.28.218:8091/getAll")
		
		
		.then()
		.log().all()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L));
		
		
	}

}
