package new_package;

public class Demo5 {
	@Override
	protected void finalize() throws Throwable {
		super.finalize();
		System.out.println("collected ");
	}

	// out of scope
	void method() {
		Demo5 d3 = new Demo5();
		System.out.println("Out of scope");
	}

	public static void main(String[] args) {
		// nullifying the object
		Demo5 d = new Demo5();
		d = null;
		// Reassigning references
		Demo5 d1 = new Demo5();
		Demo5 d2 = new Demo5();
		d1 = d2;
		// Anonymous
		new Demo5();
		d.method();
		System.gc();

	}

}
