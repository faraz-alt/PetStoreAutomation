package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoint2;
import api.endpoints.UserEndPoints;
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

import org.apache.logging.log4j.LogManager;
import org.json.JSONObject;


public class UserTest {
	
	Faker faker;
	User userPayload;
	
	
	@BeforeClass
	public void setupData()
	{
		faker= new Faker();
		userPayload = new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().emailAddress());
		userPayload.setPassword(faker.internet().password());
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
//		logger = LogManager.getLogger(this.getClass());
		
	}
	
	
	@Test(priority=1)
	public void testPostUser()
	{
		
		Response res = UserEndPoint2.createUser(userPayload);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
		
		
	}
	
	@Test(priority=2)
	public void testGetUserByname()
	{
		
		
		Response response = UserEndPoint2.readUser(this.userPayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200); // here we need to use getStatus code instead of statusCode when using Assertion
		
		
	}
	
	@Test(priority=3)
	public void testUpdateUserByName()
	{
		//update data using payload
		
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().emailAddress());
		
		
		Response res = UserEndPoint2.updateUser(this.userPayload.getUsername(),userPayload);
		
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
		
		//checking data after update
		
		Response response = UserEndPoint2.readUser(this.userPayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
	@Test(priority=4)
	public void testDeleteUserByName()
	{
		Response res = UserEndPoint2.deleteUser(this.userPayload.getUsername());
		
		Assert.assertEquals(res.getStatusCode(), 200);
	}

}
