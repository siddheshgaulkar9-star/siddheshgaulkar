package scannerint;

import java.util.Scanner;

public class Scannerclass {
	public static void main(String[] args) {
		// creating table by using for loop in scannerclass
		System.out.println("Table of number = ");
		Scanner si=new Scanner(System.in);
		int a= si.nextInt();
		for(int b=1;b<=10;b++) {
		System.out.println(b*a);
		}
		
	}

}
