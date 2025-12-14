package pattern;

public class Hallow_rectangle {
	public static void main(String[] args) {
		// outer loop row 1 to 4
		// inner loop coloum 1 to 6
		// nested loop
		for (int r = 1; r <= 4; r++) {
			for (int c = 1; c <= 6; c++) {
				if (r == 1 || r == 4 || c == 1 || c == 6) {
					System.out.print("*");
				} else {
					System.out.print("  ");
				}
				System.out.println();
			}
		}
	}

}
