package Strings;

import java.util.Scanner;

public class palindromstring {

	public static void main(String[] args) {
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("type your string");
//		
//		String str = sc.next();		
//		
//		String rev="";
//		
//		for(int i=str.length()-1;i>=0;i--) {
//			
//			rev = rev + str.charAt(i);				
//		}
//		if(rev.equals(str)) {
//			System.out.println(" its a palindrome string");
//						}
//		else {
//			System.out.println(" its not a palindrome string");
//		}
			
		String s = "welcome";
		String rev ="";
		for(int i=s.length()-1;i>=0;i--) {
			 rev = rev + s.charAt(i);
			
		}
			if(rev.equals(s)) {
				System.out.println("its a palindrome string");
			}
			else {
				System.out.println("its not a palindrome string");
			}
			
			System.out.println(rev);
		
		
		
		
		
		
	}

}
