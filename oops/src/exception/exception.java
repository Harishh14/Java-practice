package exception;

import java.util.Scanner;

public class exception {

	public static void main(String[] args) {
		//there are two type of exceptions checked and unchecked. check is catched by system
		//unchecked is catched or handled by the user
		//this is all part of unchecked exceptions.
		System.out.println("program is started");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		/*int num = sc.nextInt();

		System.out.println(100 / num);

		System.out.println("program is completed");

		System.out.println("program is exited");*/
		// in this example when we divide 100 by zero then this program will give error.

		// example 2----> in this example we'll see when we try to add number more than the
		// length of an array
		//array index out of bond or range exception.
//		int a[]= new int[5]; 
//		System.out.println("type position between 0-4");
//		int p = sc.nextInt();
//		
//		System.out.println("type value");
//		int v = sc.nextInt();
//		
//		a[p] = v;
//		
//		System.out.println(a[p]);
		
		//example 3  //number format exception.
		String s1 = "12345";
		int num =Integer.parseInt(s1);
		System.out.println(num);
				
//		example 4
		//nullpointerexception.
		String s2 = null;
		System.out.println(s2.length());
	}

}
