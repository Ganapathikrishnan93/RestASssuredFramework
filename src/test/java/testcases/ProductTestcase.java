package testcases;

import org.testng.annotations.Test;

import POJOS.Product;
import Payloads.Payload;
import Routes.Routes;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.ConfigReader;

import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.*;

import java.util.List;

public class ProductTestcase extends BaseClass {
	
	//1) Test to retrieve all products
	
	@Test
	public void test_GetAllProduct()
	{
		
		
		given()
		
		.when()
		  
		 .get(Routes.GET_ALL_PRODUCTS)
		
		.then()
		.statusCode(200)
		.body("size()", notNullValue());
//		.log().body();
	}
	
	
	//2) Test to retrieve a single product by ID
	
	@Test(priority=2)
	public void test_getSingleProductById()
	{
		
		int productId=configReader.getIntProperty("productId");
		
		given()
		.pathParam("id",productId)
		
		.when()
		  .get(Routes.GET_PRODUCT_BY_ID)
		
		.then()
		.statusCode(200)
		.body("id",equalTo(productId))
		;
	}
	
	
	
	//3) Test to retrive a limited number of products
	
	@Test(priority=3)
	public void testGetLimitedProducts() {
		
		given()
		.pathParam("limit",3)
		
		.when()
		  .get(Routes.GET_PRODUCTS_WITH_LIMIT)
		
		.then()
		.statusCode(200)
		.body("size()",equalTo(3));
	}
	
	//4) Test to retrieve products sorted in descending order
	
	@Test(priority=4)
	public void test_getproductsInAscOrder()
	{
		
		
		Response response=given()
		.pathParam("order","desc")
		
		.when()
		  .get(Routes.GET_PRODUCTS_SORTED)
		
		.then()
		.statusCode(200)
		.extract().response();
		
		List<Integer> list=response.jsonPath().getList("id",Integer.class);
	
		
		assertThat(isSortedDesceding(list),is(true));
		
		
	}
	
	
	//5) Test to retrieve products sorted in Ascending order
	@Test(priority=5)
			public void testGetSortedProductsAsc()
			{
				Response response=given()
					.pathParam("order", "asc")
				.when()
					.get(Routes.GET_PRODUCTS_SORTED)
				.then()
					.statusCode(200)
					.extract().response();
				
				List<Integer> productIds=response.jsonPath().getList("id", Integer.class);
				 assertThat(isSortedAsceding(productIds), is(true));
			}
	
			

	//6) Test to get all product categories
			
	@Test(priority=6)
	public void test_getAllCaategories()
	{
		given()
		
		
		.when()
		.get(Routes.GET_ALL_CATEGORIES)
		.then()
		.statusCode(200)
		.body("size()",greaterThan(0))
		;
	}
	

	//7) Test to get products by category
		
		@Test(priority=7)
		public void testGetProductsByCategory()
		{
			given()
				.pathParam("category", "electronics")
			
			.when()
				.get(Routes.GET_PRODUCTS_BY_CATEGORY)
			.then()
				.statusCode(200)
				.body("size()",greaterThan(0))
				.body("category", everyItem(notNullValue()))
				.body("category", everyItem(equalTo("electronics")));
				
		}
		
		
		//8) Test to add a new product
		
		
//		@Test(priority=8)
//		public void test_AddProduct()
//		{
//		
//			Product productPayload=Payload.productPayload();
//			
//			int productId=given()
//			.contentType(ContentType.JSON)
//			.body(productPayload)
//			
//			.when()
//			.post(Routes.CREATE_PRODUCT)
//			
//			.then()
//			.statusCode(200)
//			.body("id", notNullValue())
//			.body("title", equalTo(productPayload.getTitle()))
//			.extract().response().jsonPath().getInt("id");
//		}
		
		//9) Test to update an existing product
		@Test(priority=9)
		public void updateProduct()
		{
			int productId=configReader.getIntProperty("productId");
			Product updatedProductPayload=Payload.productPayload();
			
			given()
			.contentType(ContentType.JSON)
			.pathParam("id", productId)
			.body(updatedProductPayload)
			
			.when()
			
			.put(Routes.UPDATE_PRODUCT)
			
			.then()
			.statusCode(200)
			.body("title", equalTo(updatedProductPayload.getTitle()));
			
		}
		
		
//		//10) test to delete a product
//				@Test(priority=10)
//				public void testDeleteProduct()
//				{
//					int productId=configReader.getIntProperty("productId");
//					
//					given()
//						.pathParam("id",productId)
//					.when()
//						.delete(Routes.DELETE_PRODUCT)
//					.then()
//						.statusCode(200);
//				}
}
