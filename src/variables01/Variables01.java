package variables01;

public class Variables01 {
	//instance variable 
	int q=10;
	String w="hello";
	//static variable
	static byte r=99;
	static char t='u';
	//instance variable
	//instance method
	public void hello() {
		System.out.println(q);
	
	}
	//static method
	public static void how() {
		Variables01 p=new Variables01();
		System.out.println(p.w);
	}
	//static variable
	//instance method
	public void are () {
		System.out.println(Variables01.r);
	}
	//static methode
	public static void you () {
	System.out.println(t);
		
	}
	//local variable
	public void small () {
		double y=99.89;
		long u=959595;
		System.out.println(y);
		System.out.println(u);
		
	}
	
	public static void main(String[] args) {
		//instance variable
		Variables01 a=new Variables01 ();
		a.hello();
		Variables01.how();
		//static variable
		Variables01 b=new Variables01 ();
		b.are();
		Variables01.you();
		//local variable
		Variables01 c=new Variables01 ();
		c.small();
	}

}
