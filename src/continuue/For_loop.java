package continuue;

public class For_loop {

	public static void main(String[] args) {
		// for loop method with continue key word
		// taking counting from 55 to 35
		// skip number 45 and 40
		System.out.println("-----for loop-----");

		for (int a = 55; a >= 20; a--) {
			if (a == 45) {
				continue;

			}
			if (a == 35) {
				continue;
			}

			System.out.print(a+" ");
		}
		System.out.println();
		System.out.println("---------do while loop-------");
		// from 211 to 222
				// using do while loop
				int c = 211;
				do {
					c++;
					if (c == 220) {
						continue;
					}
					System.out.print(c+" ");

				} while (c <= 222);
				System.out.println();
				System.out.println("-----while loop-----");
				// from 110 to 90
				// skips the number 100 and 105
				int b = 111;
				while (b>=91) {
					b--;
					if (b==100) {
						continue ;
					}
					if (b==105) {
						continue;
					}
					
				
				System.out.print(b + " ");
			}


	}
}


