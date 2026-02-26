package payloads;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

import com.github.javafaker.Faker;

import pojo.Address;
import pojo.Cart;
import pojo.CartProductList;
import pojo.Geolocation;
import pojo.Name;
import pojo.Product;
import pojo.User;


public class Payload {

	private static final Faker faker=new Faker();
	private static final String categories[]= {"electronics", "furniture", "clothing", "books", "beauty"};
	
	private static final Random random=new Random();
	
		
	//Product
	public static Product productPayload()
	{
		//String name=faker.commerce().productName();  //??
		String title=faker.commerce().productName();
		double price=Double.parseDouble(faker.commerce().price());
		String description=faker.lorem().sentence();
		String imageUrl="https://i.pravatar.cc/100";
		String category=categories[random.nextInt(categories.length)];
		
		//new Product(name, price, description, imageUrl, category);  //Not needed I guess. Also 'name' is not a correct variable name It should be 'title' I guess
		
		return new Product(title, price, description, imageUrl, category);
		
		/*
		 * Product p = new Product(name, price, description, imageUrl, category);  //Above one line can be written as these two lines also 
		 * return p;
		 */
	}
	
	
	//Cart
	public static Cart cartPayload()
	{
		int userId = faker.number().numberBetween(1, 10);
		String date = faker.date().toString();
		//Date date1 = faker.date().birthday();
		int productId1 = faker.number().numberBetween(1, 20);
		int quantity1 = faker.number().numberBetween(1, 5);
		int productId2 = faker.number().numberBetween(1, 20);
		int quantity2 = faker.number().numberBetween(1, 5);
		CartProductList cartProducts1 = new CartProductList(productId1, quantity1);
		CartProductList cartProducts2 = new CartProductList(productId2, quantity2);
		List<CartProductList> cartProducts = new ArrayList<CartProductList>();
		cartProducts.add(cartProducts1);
		cartProducts.add(cartProducts2);
		
		return new Cart(userId, date, cartProducts);
		
		/*
		 * Product p = new Product(name, price, description, imageUrl, category);  //Above one line can be written as these two lines also 
		 * return p;
		 */
	}
	
	
	//User
	
	public static User userPayload()
	{
		//name
		String firstname=faker.name().firstName();
		String lastname=faker.name().lastName();
		
		Name name=new Name(firstname,lastname);
		
		//location
		String lat=faker.address().latitude();
		String lng=faker.address().longitude();
		
		Geolocation location=new Geolocation(lat,lng);
		
		
		//Address
		
		String city=faker.address().city();
		String street=faker.address().streetName();
		int number=random.nextInt(100);
		String zipcode=faker.address().zipCode();
		Address address=new Address(city,street,number,zipcode,location);
		
		
		//User
		String email=faker.internet().emailAddress();
		String username=faker.name().username();
		String password=faker.internet().password();
		String phonenumber=faker.phoneNumber().cellPhone();
		
		User user=new User(email,username,password,name,address,phonenumber);
		
		return user;
		
	}
	
	
	//Login
}
