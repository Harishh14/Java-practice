package Conditionals;

public class elseif {

	public static void main(String[] args) {
		
		
//		int num=-1;
//		
//		if (num>0){ 
//		System.out.println("positive number");
//		}		
//
//		else if(num<0) {
//		System.out.println("negative number");
//		}
//	
//		else {
//		System.out.println("zero or nutral");
//		}
//		
		
		int a=45,b=60,c=15;
		
		if(a>b && a>c) {
			
			System.out.println("the greatest number is A = "+a);
		}
		else if(b>a && b>c) {
			System.out.println("the greatest number is B = "+b);
		}
		else if(c>a && c>b) {
			System.out.println("the greatest number is c = "+ c);
		}
		else {
			System.out.println("no one is bigger");
		}
		
		
		
	}
}
