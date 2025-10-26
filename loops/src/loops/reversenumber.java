package loops;

import java.util.Scanner;

public class reversenumber {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number: ");
		
		int num = sc.nextInt();
		
		int rev = 0;
		
		while(num!=0) {
			rev = rev*10+ num%10;
			num = num/10;
			
		}
		System.out.println("reverse number is "+ rev);
		sc.close();
	}
}
//	string buffer method to reverse a number	
//		StringBuffer sb = new StringBuffer(String.valueOf(num));
//		
//		StringBuffer rev = sb.reverse();
//		
//		System.out.println("reverse number is "+ rev);
		
		
		
		
//		now last medthod is stringbuildermethod that uses append 
//		property
		
//		StringBuilder sbl = new StringBuilder();
//		
//		sbl.append(num);
//		
//		StringBuilder rev= sbl.reverse();
//		
//		System.out.println("reverse number is "+ rev);
//	}
//
//}
