package looping_statment;

public class Forloop {
	public static void main(String[] args) {
		// syntax
		// for(initialization of variable ; condition; increment/decrement){block of
		// code}

		// for even
		for (int b = 1; b <= 25; b++) {
			if (b % 2 == 0)
				System.out.print(" " + b);
		}
		//for odd
		System.out.println();
		for (int b = 11; b <= 100; b++) {
			if (b % 2 != 0)
				System.out.print(" " + b);
		}System.out.println();
		// for strings
		for (int b = 1 ;b<=15 ; b++) {
			System.out.print( " " +"siddhesh");
		}
		
	}

}
