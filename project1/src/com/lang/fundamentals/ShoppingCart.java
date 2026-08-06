package com.lang.fundamentals;

public class ShoppingCart {
	int items;
	double totalAmount;
	String status;
	static String website = "www.pizzahut.com";
	
	void addItem() {
		items++;
	}
	void placeOrder() {
		status = "orderPlaced";
		System.out.println("Order placed successfully");
		
	}
	void cancelOrder() {
		status = "order cancelled";
		System.out.println("order cancelled succesfully");
		System.out.println("amount Refunded");
	}
	void displayCart() {
		System.out.println("total no.of items ordered:  "+items);
		System.out.println("total amount :  "+totalAmount);
		System.out.println("website Name: "+website);
	}
	void changeName() {
		website = "www.hotpizza.com";//changed the web site name
		System.out.println("website name changed to:" +website); // displayed the web site name
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ShoppingCart s1 = new ShoppingCart();
		s1.items = 3;
		s1.addItem();
		s1.totalAmount = 599.00;
		s1.status = "OrderPlaced";
		s1.placeOrder();
		s1.displayCart();
		s1.changeName();
		
		System.out.println("*****************************************************");
		
		
		ShoppingCart s2 = new ShoppingCart();
		s2.items = 4;
		s2.addItem();
		s2.totalAmount = 799.00;
		s2.cancelOrder();
		s2.displayCart();
		s1.changeName();

		

	}

}
