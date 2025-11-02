package tests;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Test01_GET {
	
	@Test
	void test_01(){
		Response response = RestAssured.get("https://amazon.com");
		//System.out.println("Smitha - " + response.asString());
		System.out.println("Smitha 1 is " + response.getStatusLine());
		System.out.println("Smitha 2 is "+ response.statusCode());
		//System.out.println("Smitha 3 is "+ response.getBody().asString());
	}
	
}
