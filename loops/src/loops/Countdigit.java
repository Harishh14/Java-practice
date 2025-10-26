package loops;

import java.util.Scanner;

public class Countdigit {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter you number: ");
		
		long num = sc.nextInt();
		
//		int num = 123456;
		int count = 0;
		
		while(num>0) {
			
			num= num/10;
			count++;
		}
		
		System.out.println("total digits are: "+count);
	}

}
