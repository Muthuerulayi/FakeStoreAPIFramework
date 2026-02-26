package testcases;

//import static io.restassured.RestAssured.given;
//import static org.hamcrest.Matchers.greaterThan;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
//import static io.restassured.matcher.RestAssuredMatchers.*;


import java.util.List;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Cart;
import routes.Routes;

public class CartTests extends BaseClass{
	
	    //1) Test to retrieve all cart items
		//@Test
		public void testGetAllCartItems()
		{
			given()
			
			.when()
				.get(Routes.GET_ALL_CARTITEMS)
			.then()
				.statusCode(200)
				.body("size()",greaterThan(0));
				//.log().body();  //Not needed since we used logging filter mechanism on the Base Class
				
		}
		
		//2) Test to retrieve cart item by id
		//@Test
		public void testGetCartItemById() {
			
			int cartId = configReader.getIntProperty("cartId");
			
			given()
				.pathParam("id", cartId)
			
			.when()
				.get(Routes.GET_CARTITEM_BY_ID)
			
			.then()
				.statusCode(200)
				.body("id", equalTo(1));
		}
		
		//3) Test to retrieve limited number of cart items
		//@Test
		public void testGetLimitedCartItems() {
			
			given()
				//.queryParam("limit", 3)  //giving error
				.pathParam("limit", 3)
			
			.when()
				.get(Routes.GET_CARTITEMS_WITH_LIMIT)
			
			.then()
				.statusCode(200)
				.body("size()", lessThan(4))
				.body("size()", greaterThan(0));
			
		}
		
		//4) Test to retrieve cart items in descending order
		//@Test
		public void testGetSortedCartItemsDesc() {
			
			Response response = given()
				.pathParam("order", "desc")
			
			.when()
				.get(Routes.GET_CARTITEMS_SORTED)
			
			.then()
				.statusCode(200)
				.extract().response();
			
			List<Integer> cartIds = response.jsonPath().getList("id");  //This line also works instead next line with generic type class argument
			//List<Integer> cartIds=response.jsonPath().getList("id", Integer.class);
			assertThat(isSortedDescending(cartIds),is(true));
			
		}
		
		//5) Test to retrieve cart items in ascending order
		//@Test
		public void testGetSortedCartItemsAsc() {
			
			Response response = given()
				.pathParam("order", "asc")
			
			.when()
				.get(Routes.GET_CARTITEMS_SORTED)
			
			.then()
				.statusCode(200)
				.extract().response();
			
			List<Integer> cartIds = response.jsonPath().getList("id");
			assertThat(isSortedAscending(cartIds),is(true));
			
		}
		
		//6) Test to retrieve cart item by user id
		//@Test
		public void testGetCartItemByUserId() {
			
			int userId = configReader.getIntProperty("userId");
			
			given()
				.pathParam("usrId", userId)
			
			.when()
				.get(Routes.GET_CARTITEMS_BY_USERID)
			
			.then()
				.statusCode(200)
				//.body("userId", equalTo(1))  //without everyItem() gives error since (list of) two records are returned with userId 1 (Expected <1> Actual <[1, 1]> assertion exception)
				.body("userId", everyItem(equalTo(1)));
		}
		
		//7) Test to retrieve cart items by date range
		@Test
		public void testGetCartItemsByDateRange() {
			
			String startDate = configReader.getProperty("startdate");
			String endDate = configReader.getProperty("enddate");
			
			given()
				.pathParam("startDate", startDate)
				.pathParam("endDate", endDate)
			
			.when()
				.get(Routes.GET_CARTITEMS_BY_DATERANGE)
			
			.then()
				.statusCode(200);
		}
		
		//8) Test to add a new cart item
		//@Test
		public void testAddNewCartItem() {
			
			Cart newCartItem = Payload.cartPayload();
			
			int cartItemId = given()
				.contentType(ContentType.JSON)
				.body(newCartItem)
			
			.when()
				.post(Routes.CREATE_CARTITEM)
			
			.then()
				.statusCode(201)
				.body("size()", greaterThan(0))
				.body("id", notNullValue())
				//.body("products.quantity[1]", equalTo(newCartItem.getQuantity(0)))  //Don't know how to get. Not able to fetch members of CartProductList class using Cart instance.
				.body("userId", equalTo(newCartItem.getUserId()))
				.extract().jsonPath().getInt("id");
			
			System.out.println(cartItemId);
		}
		
		//9) Test to update an existing cart item
		//@Test
		public void testUpdateExistingCartItem() {
			
			int cartId = configReader.getIntProperty("cartId");
			
			Cart newCartItem = Payload.cartPayload();
			
			given()
				.contentType(ContentType.JSON)
				.body(newCartItem)
				.pathParam("id", cartId)
			
			.when()
				.put(Routes.UPDATE_CARTITEM)
			
			.then()
				.statusCode(200)
				.body("size()", greaterThan(0))
				.body("id", notNullValue())
				//.body("products[1].quantity", equalTo(newCartItem.getProducts()))  //Don't know how to get. Not able to fetch members of CartProductList class using Cart instance.
				.body("userId", equalTo(newCartItem.getUserId()));
		
		}
		
		//10) Test to delete an existing cart item
		//@Test
		public void testDeleteExistingCartItem() {
			
			int cartId = configReader.getIntProperty("cartId");
			
			given()
				.pathParam("id", cartId)
			
			.when()
				.delete(Routes.DELETE_CARTITEM)
			
			.then()
				.statusCode(200);  //In real APIs, 204 No Content for DELETE HTTP method (protocol)
				//.log().body();  //Since it's a fake API, even after deleting cartId 1 response body will be showing up because it's the static default content.
			
		}

}
