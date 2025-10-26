package Assignment;

import java.util.Scanner;

public class reverse_string {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("type your string");
		
		String s = sc.next();
		String orgstring = s;
		
		char c[] = s.toCharArray();
//		int len = s.length();
		for(int i=c.length-1; i>=0 ;i--) {
			System.out.print(c[i]);
		}
		System.out.println("");
		
		if(s.equals(orgstring)) {
//		if(s==orgstring) {
			System.out.println("pallindrome string");
		}else {
			System.out.println("not pallindrome string");
			
		}

	}

}
