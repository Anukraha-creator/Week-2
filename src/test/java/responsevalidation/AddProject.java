package responsevalidation;

import static org.hamcrest.Matchers.*;


import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class AddProject {
	@Test
	public void addProject() {
		given()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"createdBy\": \"Oppo\",\r\n"
				+ "  \"projectName\": \"Oppo_Testing\",\r\n"
				+ "  \"status\": \"OnGoing\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}")


		
		
		.when()
		.post("http://49.249.28.218:8091/addProject")
		
		
		
		.then()
		.log().all()
		.assertThat()
		.statusCode(201)
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L));
		
	}

}
