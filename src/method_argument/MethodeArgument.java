package method_argument;

import javax.print.DocFlavor.STRING;

public class MethodeArgument {
	int a;

	int o;
	static int g;
	static float f;
	    static byte s;
	
	public void name(int b,int l) {
		a=b;
		
		o=l ; 
		System.out.println(a);
		System.out.println(o);
		
	}
	public static void name1(byte e,float z, byte c) {
		g=e;
		f=z;
s=c;
		MethodeArgument m=new MethodeArgument ();
		System.out.println(m.g);
		System.out.println(m.f);
	System.out.println(m.s);
		
		
	}
	public static void main(String[] args) {
		MethodeArgument m=new MethodeArgument ();
	m.name(10030 , 8454454);
	name1((byte)78, 78.32f,(byte) 85);
	}

}
