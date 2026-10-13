
package new_package;

class A {
	B b;
}

class B {
	A a;
}

public class Isand {

	public static void main(String[] args) {
		A i1 = new A();
		B i2 = new B();

		i1.b = i2;
		i2.a = i1;

		i1 = null;
		i2 = null;
		System.out.println(i1);
		System.out.println(i2);

	}

}
