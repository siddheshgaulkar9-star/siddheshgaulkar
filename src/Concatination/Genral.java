package Concatination;

import java.sql.Array;

public class Genral {
	byte w;
	int r;
	short t;
	long d;
	float f;
	double d1;
	char c;
	boolean b3;
	String s3;
	Array []a; 
	
	//Concatenation
		public static void main(String[] args) {
		String a = "Hello";
		String b = " world";
		System.out.println(a + b);
		int i = 123;
		int v = 987;
		System.out.println(i + v);
		byte u = 23;
		byte p = 41;
		System.out.println(u * p);
		float f = 99.9f;
		float t = 1.5f;
		System.out.println(f / t);
	 Genral c=new Genral();
	 System.out.println("the value of this is:"+c.w);
	 System.out.println(c.t);
System.out.println(c.d);
System.out.println(c.f);
System.out.println(c.b3);
System.out.println(c.f);
System.out.println(c.d);
System.out.println(c.c);
System.out.println(c.s3);
System.out.println(c.a);


	}

}
