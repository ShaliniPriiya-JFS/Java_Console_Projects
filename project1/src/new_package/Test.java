package new_package;

public class Test {
	static int a = 4;
	static int b = 2;
	static Test t1 = new Test();
	
	static void addition() {
		System.out.println("addition:"+ a+b);
		substraction();	
	}
	static void substraction() {
		System.out.println(a-b);
		t1.multiplication();	
	}
	void multiplication() {
		System.out.println(a*b);	
		t1.division();
	}
	void division() {
		System.out.println(a/b);
	}
	
	public static void main(String[] args) {
		addition();

	}

}


































