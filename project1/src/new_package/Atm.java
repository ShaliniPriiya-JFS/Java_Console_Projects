package new_package;

public class Atm {
	static String bankName = "Union Bank of India";
	long accountNumber;
	static int balance=10000;
	
	static void deposit() {
		balance=balance+100;
		System.out.println("deposit amount ="+balance);
		Atm a2 = new Atm();
		a2.withdraw();
	}
	
	void withdraw() {
		balance=balance-100;
		System.out.println("deposit amount ="+balance);	
		checkBalance();
	}
	
	void checkBalance() {
		System.out.println("final balance:"+balance);		
	}
	

	public static void main(String[] args) {
		Atm a2 = new Atm();
		deposit();
		System.out.println(a2.accountNumber = 123456789);
	

	}

}
