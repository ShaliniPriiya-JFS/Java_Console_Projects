package new_package;

public class Reassigning_References {

	public static void main(String[] args) {
		Reassigning_References r1 = new Reassigning_References();
		Reassigning_References r2 = new Reassigning_References();
		r1 = r2;
		System.out.println(r1=r2);

	}

}
