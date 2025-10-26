package Strings;

import java.util.Arrays;

public class immutableandnon {

	public static void main(String[] args) {
//		muttable
		int a[]= {20,30,60,40,10,50};
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		
//		immutable
		String s = "welcome";
		
		System.out.println(s.concat(" to java"));
		
		String s1 = new String("Harish and");
		
		String b2 = s1.concat(" shivam");
		
		System.out.println(b2);
		
		//stringbuffer and builder
		
		StringBuilder s2 = new StringBuilder("Welcome");
		
		System.out.println(s2.append(" to java"));
		
		//builder
		
		StringBuffer s3 = new StringBuffer("aaj ky mukhya samachaar");
		System.out.println(s3.append(" sonam gupta bewafa hai"));
		
		// string comparison n=by equals and == method
		
		 String s4 = new String("welcome");
		String s5 = new String("welcome");

		//compares value
		System.out.println(s4.equals(s5)); //if we use stringbuilder so it will through error as false
		//compares object
		System.out.println(s4==s5);
		
	
	
	
	
	
	}
	

}
