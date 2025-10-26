package Strings;

public class reversestring {

	public static void main(String[] args) {
	
//		String s = "welcome";
//		
//		String rev="";
//		
//		for(int i=s.length()-1;i>=0;i--	) {
//			
//			rev = rev + s.charAt(i);
//			
//					}
//		
//		System.out.println("string is reversed: "+rev);
//		
	//by array method
		
//		String s= "welcome";
//		String rev = "";
//		char a[] = s.toCharArray();
//		
//		for(int i=a.length-1;i>=0;i--) {
//			
//			rev = rev + a[i];
//					
//		}
//		
//		System.out.println(rev);
//		
		
		//reversing string by using stringbuilder and stringbuffer;	
		
		StringBuilder s = new StringBuilder("welcome");
		s.reverse();
		
		System.out.println(s);
		
		//stringbuilder
		
		StringBuffer str = new StringBuffer("Ujjiwan");
		str.reverse();
		System.out.println(str);
		
		
		
		
		
		
		
		
		
		

	}

}
