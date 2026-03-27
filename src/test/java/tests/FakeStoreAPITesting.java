package tests;

import static org.hamcrest.Matchers.equalTo;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class FakeStoreAPITesting {
	
/*
 JSONObject data = new JSONObject();
			
			data.put("id","4");
			data.put("name", "Scott");
			data.put("location", "USA");
			data.put("phone", "9898320042");
			
			//course having 2 values so here we need to create JavaArray and then we need to put same array as a value
			String CourseArr [] = {"python","postman"};
			data.put("courses" , CourseArr);
			
			given()
			
			   .contentType("application/json")
			   .body(data.toString())
			
			.when()
			   .post("http://localhost:3000/Student")
			.then()
			   .statusCode(201)
			   
			   //validate response body
			   .body("id", equalTo("4"))
			   .body("name", equalTo("Scott"))
			   .body("location", equalTo("USA"))
			   .body("phone", equalTo("9898320042"))
			   .body("courses[0]", equalTo("python"))
			   .body("courses[1]", equalTo("postman"))
			   
			   //validate repsonse headers
			   .header("Content-Type", "application/json")
			   
			   //want to print entire reponse body
			   .log().all();
		}	
		
		
		Response res = given()
		   .contentType(ContentType.JSON)
		 .when()
		   .get("http://localhost:3000/store");
		
		//validating response using testNG Assertion
		Assert.assertEquals(res.getStatusCode(),200); //statuscode
		Assert.assertEquals(res.getHeader("Content-Type"),"application/json"); //Headers
		
		//validate last record tiltel should title-9
		String title = res.jsonPath().get("book[8].title").toString();
		Assert.assertEquals(title,"title-9");
		
 */
	
	
	@Test(priority=1)
	void GetAllProducts() {
		
		given()
		
		  .when()
		    .get("https://fakestoreapi.com/products")
		.then()
		   .statusCode(200)
		   .log().all();
		
	}
	
	@Test(priority=2)
	void addproduct() {
		
		JSONObject data = new JSONObject();
		
		data.put("title", "test product111");
		data.put("price", 1350.5);
		data.put("description", "test product111");
		data.put("image", "https://i.pravatar.cc");
		data.put("category", "clothing");
		
		given()
		
		   .contentType("application/json")
		   .body(data.toString())
		
		.when()
		   .post("https://fakestoreapi.com/products")
		.then()
		   .statusCode(201)
		   .body("title", equalTo("test product111"))
		   .body("price", equalTo(1350.5f))
		   .body("description", equalTo("test product111"))
		   .body("image", equalTo("https://i.pravatar.cc"))
		   .body("category", equalTo("clothing"))
		   .header("Content-Type", "application/json; charset=utf-8")
		   .log().all();
		
	}

}
