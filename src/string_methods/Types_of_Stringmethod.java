package string_methods;

import java.lang.invoke.StringConcatFactory;

public class Types_of_Stringmethod {
	public static void main(String[] args) {
		// 1. is empty method
		String s = "Working Ability";
		System.out.println("1.the out put of s:" + s.isEmpty());
		String s1 = "";
		System.out.println("2.the out put of s1:" + s1.isEmpty());
		// 2.length method (length start from 1)
		// in this it shows the number of alphabet along with space
		System.out.println("3.the out put of length method is:" + s.length());
		// 3.index of method( index starts from 0)
		// in this it method it shows the number of index
		System.out.println("4.the y character is present at index no:" + s.indexOf("y"));
		// 4.replace (in this we can replace character)
		System.out.println("5.the new change character is : " + (s.replace("Ability", "Experience")));
		// 5. char at method
		// we know the each alphabet number index
		System.out.println("6.character is present at 0 position is :" + s.charAt(0));
		// 6.to lower case
		// in this we convert upper case character in lower case
		String S1 = "WATER";
		System.out.println("7.The lower case is :" + S1.toLowerCase());
		// 7.to upper case
		// in this it convert it into upper case
		String S2 = "water";
		System.out.println("8.the upper case is :" + S2.toUpperCase());
		// 8.substring method
		// in this we can split the string
		System.out.println("9.the split part remain of 2 index :" + S1.substring(2));
		System.out.println("10.the character remain after split from front and back :" + S1.substring(1, 4));
		// 9.concat---use for join strings
		System.out.println("11. The result after concat is :" + S1.concat("Fall model"));
// 10.contains---pass word is present in string or not is show in boolean
		System.out.println("12.the word W is present in S1 string :" + S1.contains("W"));
//11.equals to -- in this we show the two strings are similar or not to each other
		String S3 = "WATER";
		System.out.println("13.String S1 and S2 is similar to each other : " + S1.equals(S2));
		System.out.println("14.String S1 and S3 is similar to each other : " + S1.equals(S3));
//12 equal ignore case in this there is no impact of case of character
		System.out.println("15.String S1 and S2 is similar to each other : "+ S1.equalsIgnoreCase(S2));
	//13 ends with in this we check the string ending with the enter char or not is check 	
	System.out.println("16.the string s is ends with 'lity' check : " + s.endsWith("lity"));
	//trim in this we check the trim option of any string
	String S4="    siddhesh     ";
	System.out.println("17.the trim part to S4 string is :"+ S4.trim());
	
	}

}
