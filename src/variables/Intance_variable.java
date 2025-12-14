package variables;

public class Intance_variable {
//instance variable
	//integer
	int a=55;
	byte w=100;
	short e=555;
	long r=545;
	//floating
	float t=12.00f;
	double y=99.89;
	// non numeric
	char c='l';
	int x=55;
	boolean o=(x>100);
	String s="Siddhesh";
	
	//1.Instance method
	public void name() {
		System.out.println(a);
		System.out.println(s);	
	}
	public void abc() {
		System.out.println(w);
	}
	public void xyz() {
		System.out.println(e);
		System.out.println(o);
	}
	// static method
	public static void method() {
		Intance_variable n=new Intance_variable();
		System.out.println(n.a);
		System.out.println(n.s);
		}
	public static void type() {
		Intance_variable v=new Intance_variable();
		System.out.println(v.r);          
		}
	public static void example() {
		Intance_variable z=new Intance_variable();
		System.out.println(z.t);
		System.out.println(z.y);
	}
	
	public static void main(String[] args) {
		//instance method access
		Intance_variable m=new Intance_variable() ;
        m.name();
        Intance_variable d=new Intance_variable() ;
        d.abc();
        Intance_variable e=new Intance_variable() ;
        e.xyz();
        //static method access
        Intance_variable.method();
        Intance_variable.type();
        Intance_variable.example();
	}

}
