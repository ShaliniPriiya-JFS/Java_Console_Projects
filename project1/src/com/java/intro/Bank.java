package com.java.intro;

public class Bank {
	String accountHolderName;
	int balance ;
	static long accountNumber =  62310100120l;
	static String ifsc = "ABCD123456" ;
	String branchName;
	
	{
		accountNumber++;
	}


	public static void main(String[] args) {
		Bank user1 = new Bank();
		System.out.println(user1.accountHolderName = "sumalatha");
		System.out.println(user1.balance = 2000 );
		System.out.println(accountNumber );
		System.out.println(Bank.ifsc);
		System.out.println(user1.branchName = "union bank of india");
		
		Bank user2 = new Bank();
		System.out.println(user2.accountHolderName = "shalini");
		System.out.println(user2.balance = 4000 );
		System.out.println(accountNumber);
		System.out.println(Bank.ifsc);
		System.out.println(user2.branchName = "Axis bank");
		
		Bank user3 = new Bank();
		System.out.println(user3.accountHolderName = "sivakumar");
		System.out.println(user3.balance = 5000 );
		System.out.println(accountNumber );
		System.out.println(Bank.ifsc);
		System.out.println(user3.branchName = "Bank of Baroda");
		
	
	
		
	}

}
