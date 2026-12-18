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
import java.util.ResourceBundle;

import org.json.JSONObject;


//userEndpoints.java
//created to perform CURD operations (Create,Read,Update,Delete)
//

public class UserEndPoint2 {
	
	static ResourceBundle getURL()
	{
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}
	
	public static Response createUser(User payload)
	{
		String post_url = getURL().getString("post_url");
		
		
		Response res = given()
		
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
		
		.when()
			.post(post_url);
		
		return res;
			
		
	}
	
	
	public static Response readUser(String userName)
	{
		String get_url = getURL().getString("get_url");
		
		Response res = given()
		
			.pathParam("username",userName)
		
		.when()
			.get(get_url);
		
		return res;
			
	}
	
	public static Response updateUser(String userName, User payload)
	{
		
		String update_url = getURL().getString("update_url");
		
		Response res = given()
		
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.pathParam("username", userName)
			.body(payload)
		
		.when()
			.put(update_url);
		
		return res;
			
	}
	
	public static Response deleteUser(String userName)
	{
		
		String delete_url = getURL().getString("delete_url");
		
		Response res = given()
		
			.pathParam("username",userName)
		
		.when()
			.delete(delete_url);
		
		return res;
			
	}
	
	

}
