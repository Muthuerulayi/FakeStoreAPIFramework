package pojo;

import java.util.List;

public class Cart {
	
	//private Integer userId;
	private int userId;
	private String date;
	private List<CartProductList> products;
	
	// Constructor
	public Cart(int userId, String date, List<CartProductList> products) {
		this.userId = userId;
		this.date = date;
		this.products = products;
	}
	
    // Getters and Setters
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public List<CartProductList> getProducts() {
		return products;
	}
	public void setProducts(List<CartProductList> products) {
		this.products = products;
	}

}
