package Strings;

import java.util.Arrays;

public class Strings {

	public static void main(String[] args) {
			
//		String s = "Harry";
		
//		
//		System.out.println(s.length());
//		System.out.println("jennyandpenny".length());
		
		//concat two strings
		
//		String a= "heyy ";
//		String b ="i'm a boy with java skills ";
//		String c= "and currently learning automation";
//		System.out.println(a+b);
//		System.out.println(a.concat(b+c));
//		System.out.println(a.concat(b).concat(c));
//		System.out.println(a+b+c);
//		System.out.println("welcome"+"to java");
//		System.out.println("welcome".concat("to java"));
		
		//trim spaces left and right
		
		String s = "   welcome   ";
		System.out.println("before removing the spaces"+s);
		
		System.out.println("after removing the spaces "+s.trim().length());
		
		//for putting out any character from a string
		
		s = "sonam";
		System.out.println(s.charAt(2));
		
		//contains method checks wheather string is part of main 
//		string or not always return true and false 
		
		System.out.println(s.contains("s"));
		System.out.println(s.contains("sm"));
		System.out.println("break");
		
		//equals and equalsIgnorecase()-compare strings
		
		String s1 ="jiya";
		String s2 = "Jiya";
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2)); //case sensitive
		System.out.println(s1.equalsIgnoreCase(s2)); //ignores upper lower
		
		// replace single and multiple(sequences of character in a string
		
		s= "welcome to selenium and java selenium and python course";
		
		System.out.println(s.replace('e', 'f'));
		System.out.println(s.replace("welcome", "ready"));
		
		//substring used to extract some specific part from a string
		
		s1 = "abcdefg";
		
		System.out.println(s1.substring(0,4));//start from zero end with index
		
		//multiple replace
		
		s= "abaabaac";
		
		System.out.println(s.replace('a', 'x').replace('x', 'c'));
		
		//change to uppercase and lowercase
		
		s1 = "welcome";
		s2= "welcome";
		
		System.out.println(s1.toUpperCase());
		System.out.println(s2.toLowerCase());
		
		//split is used to split multiple parts based on delimeter ex:- @ 
		
		s= "sonijoy92@gmail.com";
		
		String a[]=(s.split("@"));
		System.out.println(Arrays.toString(a));
		System.out.println(a[0]);
		System.out.println(a[1]);
		
//		example number 2
		
		s1= "$15,20,25";
		
		System.out.println(s1.replace("$", "").replace(",", ""));
		
//		example 3
		
		s= "abc,xyz@gmail.com";
		
		String arr1[] = s.split(",");
		System.out.println(arr1[0]);
		
		String arr2[] = arr1[1].split("@");
		System.out.println(arr2[0]);
//		
		System.out.println(Arrays.toString(arr2));
		
//		to split from spaces
		s1 = "abc 123 xyz";
		
		String arr[]= s1.split(" ");
		System.out.println(Arrays.toString(arr));
		System.out.println(arr[2]);

//    to check wheather it's part of string or not	
		
//		s= "JOHN kenny";
		s= "JOHN kenny";
		
		System.out.println(s.toLowerCase().replace('j', 'J').contains("John"));
//		System.out.println(s.contains("john"));
		
//		System.out.println(s.toLowerCase().contains("john"));
		
		
		
		
		
		
		
	}

}
