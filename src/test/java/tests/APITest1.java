package tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class APITest1 {
	
	@Test
	public void listproducts() {
		
		given()
		
		.when()
		  .get("https://fakestoreapi.com/products")
		  
		
		.then()
		 .statusCode(200)
		 .log().all();
		 
		
	}
	
	@Test
	public void addproduct() {
		
		JSONObject data = new JSONObject();
		
		data.put("title", "test product");
		data.put("price", 13.5);
		data.put("description", "lorem ipsum set");
		data.put("image", "https://i.pravatar.cc");
		data.put("category", "electronic");
		
		/*
		given()
		  .contentType("application/json")
		  .body(data.toString())
		
		.when()
		   .post("https://fakestoreapi.com/products")
		
		.then()
		   .log().all()
		   .statusCode(201)
		   .header("Content-Type", "application/json; charset=utf-8")
		   .body("title", equalTo("test product"))
		   .body("price", equalTo(13.5F))
		   .body("description", equalTo("lorem ipsum set"))
		   .body("image", equalTo("https://i.pravatar.cc"))
		   .body("category", equalTo("electronic"));
		  */
		
		Response res = given()
				.contentType("application/json")
				  .body(data.toString())
		.when()
		.post("https://fakestoreapi.com/products");
		
		 
		
		
		Assert.assertEquals(res.getStatusCode(), 201);
		
		Assert.assertEquals(res.getHeader("Content-Type"), "application/json; charset=utf-8");
		
		Assert.assertEquals(res.jsonPath().getString("title"), "test product");
		
		
	}

}
