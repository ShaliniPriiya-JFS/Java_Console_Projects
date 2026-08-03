package new_package;

public class Atmm {
	
		static String bankName = "Union Bank of India";
		long accountNumber;
	    int balance;
	    

		void deposit() {
			balance = balance+100;
			System.out.println("deposit amount:" + balance);
		}
		
		void withdraw() {
			balance = balance-100;
			System.out.println("withdraw amount:" + balance);	
		}
		
		void checkBalance() {
			System.out.println("final balance:"+balance);	
		}
		

		public static void main(String[] args) {
			
			System.out.println("name of the bank:" + bankName);
			Atmm a1 = new Atmm();
			a1.accountNumber = 123456789;
			System.out.println("ACC NUMBER:"+ a1.accountNumber);
			a1.balance = 20000;
			System.out.println("balance:"+ a1.balance);
			a1.deposit(); 
			a1.balance = 3000;
			a1.withdraw();
			a1.checkBalance();
			
			
			System.out.println("name of the bank:" + bankName);
			Atmm a2 = new Atmm();
			a2.accountNumber = 444456789;
			System.out.println("ACC NUMBER:"+ a2.accountNumber);
			a2.balance = 20000;
			System.out.println("balance:"+ a2
					.balance);
			a2.deposit();
			a2.withdraw();
			a2.checkBalance();
			
				

		}

}
