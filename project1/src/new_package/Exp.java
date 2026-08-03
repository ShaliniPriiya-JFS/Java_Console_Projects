package new_package;

public class Exp {
	String name;
	void method() {
		Exp e1 = new Exp();
		e1.name = "shalini";
		System.out.println(e1.name);
		
	}
	public static void main(String[]args) {
		Exp e2 = new Exp();
		e2.method();
		
	}

}
