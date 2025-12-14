package continuue;

public class Do_while {

	public static void main(String[] args) {
		// from 211 to 222
		// using do while loop
		int c = 211;
		do {
			c++;
			if (c == 220) {
				continue;
			}
			System.out.println(c);

		} while (c <= 222);
	}

}
