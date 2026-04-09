package responsevalidation;

import static org.hamcrest.Matchers.*;


import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class UpdateProject {
	@Test
	public void updateProject() {
		given()
		.pathParam("projectId","NH_PROJ_001")
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"createdBy\": \"Oppo\",\r\n"
				+ "  \"projectName\": \"Oppo_Testing\",\r\n"
				+ "  \"status\": \"Completed\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}")
		
		
		
		
		.when()
		.patch("http://49.249.28.218:8091/project/{projectId}")
		
		
		
		
		
		.then()
		.log().all()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L));
		
	}

}
