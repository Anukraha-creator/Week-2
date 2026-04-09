package request_Body;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;

public class RequestBody_FromAMethod {
	public static void main(String[] args) {
		RestAssured.given()
		
		.contentType(ContentType.JSON)
		.body(PayLoad.CreateAProject())
		.log().all()
		
		.when()
		      .post("http://49.249.28.218:8091/addProject")
		
		.then()
		      .log().all();
	

}
}