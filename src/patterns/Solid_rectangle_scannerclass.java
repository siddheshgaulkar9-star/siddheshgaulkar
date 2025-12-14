package patterns;

import java.util.Scanner;

public class Solid_rectangle_scannerclass {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int rows=sc.nextInt();
		int coloums = sc.nextInt();
		for (int r = 1; r <= rows; r++) {
			for (int s = 1; s <= coloums; s++) {
				if (r == 1 || r == rows|| s == 1 || s == coloums) {

					System.out.print("# ");
				} else {
					System.out.print("  ");
					
				}

			}System.out.println();
		}

	}

	private static void Int() {
		// TODO Auto-generated method stub
		
	}

}
