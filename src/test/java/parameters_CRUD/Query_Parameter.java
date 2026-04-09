package parameters_CRUD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Query_Parameter {
	@Test
	public void queryParameter() {
		RestAssured.given()
		.queryParam("projectId", "NH_PROJ_003")
		
		
		
		
		.when()
		.post("http://49.249.28.218:8091/project")
		
		
		
		.then()
		.log().all();
	}
	

}
