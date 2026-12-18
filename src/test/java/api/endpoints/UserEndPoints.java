package api.endpoints;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.util.List;

import org.json.JSONObject;


//userEndpoints.java
//created to perform CURD operations (Create,Read,Update,Delete)
//

public class UserEndPoints {
	
	public static Response createUser(User payload)
	{
		Response res = given()
		
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		
		.when()
			.post(Routes.postUrl);
		
		return res;
			
		
	}
	
	
	public static Response readUser(String userName)
	{
		Response res = given()
		
			.pathParam("username",userName)
		
		.when()
			.get(Routes.getUrl);
		
		return res;
			
	}
	
	public static Response updateUser(String userName, User payload)
	{
		Response res = given()
		
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username", userName)
			.body(payload)
		
		.when()
			.put(Routes.putUrl);
		
		return res;
			
	}
	
	public static Response deleteUser(String userName)
	{
		Response res = given()
		
			.pathParam("username",userName)
		
		.when()
			.delete(Routes.deleteUrl);
		
		return res;
			
	}
	
	

}
