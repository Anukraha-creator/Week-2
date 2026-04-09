package request_Body;

import java.util.HashMap;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class RequestBodyAsHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Object, Object> map=new HashMap<Object, Object>();
		map.put("createdBy","project_creator");
		map.put("projectName","Request_Body");
		map.put("status","OnGoing");
		map.put("teamSize", 0);
		
		
		RestAssured.given().contentType(ContentType.JSON)
        .body(map)
        .log().all()
        
        .when()
        .post("http://49.249.28.218:8091/addProject")
        
        .then()
        .statusCode(201)
        .log().all();
	}

}
