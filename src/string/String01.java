package string;

public class String01 {
	public static void main(String[] args) {
		// Declaration of string
		// by two methods
		// 1. by literal type
		String s = "good";
		String s2 = "good";
		System.out.println(s);
		System.out.println(s2);
		// it save data like
		// s = s2 = good (with respective value of variable)
		// this data is get stored in memory but in SCP (string constant pool)
		// part of heap area
		// because it works with respective value of variable

//-----------------------------------------------------------------------------------------//
		// 2. by using new key word
		// it stored data in 2 object
		// A. Heap Area
		// B. SCP area
		//Heap area:- its store data with respective variable
		// SCP:- with respective value of  variable 
		String s3 = new String("work");
		String s4 = new String("done");
		String s5 = new String("done");
		System.out.println(s3);
		System.out.println(s4);
		System.out.println(s5);
		// it stored in Heap area like
		// Heap:- S3=work,S4=done,S5=done (with respective variable )
		// SCP:- S3=work & S4=S5=done(with respective value of variable)

	}

}
