package Assignment;

import java.util.Scanner;

public class reverse_number {

	public static void main(String[] args) throws InterruptedException {
//		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your number");
		
		int num = sc.nextInt();
		int orgnum= num;
		int rev =0;
//		int fac=1;
//		while(num!=0) {
//			
//			rev = rev*10+num%10;
//			num = num/10;
//			
//		}
		
//	using for loop.
		for(;num!=0;num=num/10) {
			rev = rev*10+num%10; //use for reversing.
//			fac = fac*(num%10); //use for factorization
		}
			if(rev==orgnum) {
				System.out.println("pallindrome");
			}
			else {
				System.out.println("not pallindrome");
				
			}
			
		
//		System.out.println(rev);
		
//		for(int i=1;i<=10;i++) {
//			System.out.println(i*5);
////			System.out.println(i);
//			Thread.sleep(500);
//		}
//		
		
		
		
		
		
		

	}

}
