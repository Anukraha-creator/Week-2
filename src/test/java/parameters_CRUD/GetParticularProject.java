package parameters_CRUD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetParticularProject {
	@Test
	public void getParticularProjectsByID() {
		
		
		RestAssured.given()
		.pathParam("projectId", "NH_PROJ_003")
		
		
		
		.when()
		.get("http://49.249.28.218:8091/project/{projectId}")
		
		
		
		.then()
		.log().all();
		
	}
	

}
