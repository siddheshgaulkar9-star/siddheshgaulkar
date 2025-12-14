package method_return_type;

public class Return_type {
	int q = 555;
	byte t = 34;
	short y = 120;
	long u = 5656;
	static String a= "apple";
	float f=11.21f;
	
	// with out return statement and no parameter
	public void name() {
		System.out.println(q);
		System.out.println(t);
	}

	// with out return statement and parameter
	public void name1(int e) {
		System.out.println(q);
		System.out.println(y);
	}

	// with return statement and parameter
	public void name2(long i, String s) {
		System.out.println(u);
		System.out.println(a);
		return;
	}

	// with return type & parameter
	public float name3(int o, int p, int g , int v) {
		return o + p +g+v ;
		
				

	}

	public static void main(String[] args) {
		Return_type r = new Return_type();
		r.name();
		r.name1(20);
		r.name2(454544, "ate");
		System.out.println(r.name3(456, 213,417,255));
		

	}
}
