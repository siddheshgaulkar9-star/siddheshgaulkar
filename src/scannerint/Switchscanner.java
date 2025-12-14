package scannerint;

import java.util.Scanner;

public class Switchscanner {

	public static void main(String[] args) {
		Scanner si=new Scanner(System.in);
		System.out.println("enter first value =");
		int a=si.nextInt();
		System.out.println("enter second value =");
		int b=si.nextInt();
		System.out.println("enter arrathmatic symbol =");
		char c=si.next().charAt(0);
		System.out.println("result =");
		switch (c) {
		case '*': System.out.println(a*b);
		break;
		case'+': System.out.println(a+b);
		break;
		case'-' : System.out.println(a-b);
		break;
		case'/':System.out.println(a/b);
		break ;
		default : System.out.println("Error");
		
		
		
		}

	}

	
	}


