package comparsion_opretor;

public class Logical_opretor {
	public static void main(String[] args) {
		// logicaland
		// t t-- t
		int a = 100;
		int b = 23;
		boolean c = a > b && b < a;
		System.out.println(c);
		// t f--- f
		boolean d = a > b && b > a;
		System.out.println(d);
		// f t---f
		boolean e = a < b && b < a;
		System.out.println(e);
		boolean f = a < b && b > a;
		System.out.println(f);
		// logicalor
		boolean g = a > b || b < a;
		System.out.println(g);
		boolean h = a < b || b < a;
		System.out.println(h);
		boolean h1 = a < b || b < a;
		System.out.println(h1);
		boolean h2 = a < b || b > a;
		System.out.println(h2);
		// logical not
		System.out.println(a != 100);
		System.out.println(a >= 100);
		System.out.println(a == 100);
		System.out.println(a < 100);
		System.out.println(a > 50);

	}
}
