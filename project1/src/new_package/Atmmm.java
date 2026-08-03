package new_package;

public class Atmmm {
	static String bankName="SbI";
	int accountNumber;
	int balance;
	void deposit() {
		balance=balance+10000;
		System.out.println("Deposited successful");
		}
	void withdraw() {
		balance=balance-5000;
		System.out.println("withdraw successful");
		}
	void checkBalance() {
		
		System.out.println("Bank Name:"+bankName);
		System.out.println("Account Number:"+accountNumber);
		System.out.println("Balance:"+ balance);
		System.out.println("------------");
		
		}
	
  public static void main(String[] args) {
		Atmmm a1= new Atmmm();
		a1.accountNumber=10001;
		a1.balance=50000;
		
		Atmmm a2= new Atmmm();
		a2.accountNumber=10002;
		a2.balance=60000;
		
		a1.deposit();
		a1. withdraw();
		a1.checkBalance();
		
		a2.deposit();
		a2. withdraw();
		a2.checkBalance();
  }
}