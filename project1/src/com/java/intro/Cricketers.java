package com.java.intro;

public class Cricketers {
	String cricketerName;
	int jerseyNo;
	int age;
	static String countryName;
	static String boardName;
	
	public static void main(String[] args) {
		Cricketers c1 = new Cricketers();
		c1.cricketerName = "Dhoni";
		c1.jerseyNo = 7;
		c1.age = 41;
		countryName = "India";
		boardName = "xyz";
		
		System.out.println("cricketer1 details");
		System.out.println("cricketerName: " + c1.cricketerName);
		System.out.println("jerseyNo : " + c1.jerseyNo);
		System.out.println("age  : " + c1.age);
		System.out.println("countryName : " + countryName );
		System.out.println("boardName: " + boardName);	
	}
}
