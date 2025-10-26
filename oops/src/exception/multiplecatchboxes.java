package exception;

import java.util.Scanner;

public class multiplecatchboxes {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("type a string");
		
		try {
			
			String s = sc.next();
			if(s.equalsIgnoreCase("null")) {
				s = null;
			}
			System.out.println(s.length());
		}
		catch(NullPointerException e) {
			System.out.println("please write a string you cannot use length for null value.");
		}
		catch(ArithmeticException e) {
			System.out.println("it's an arithmetic error");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("items of array is out of range");
		}
//		catch(Exception e) {
//			System.out.println("message"+e.getMessage());
//		} we use this when we dont know the name of exception.
		
		finally {
			System.out.println("finally will be always executed every this wheather exception is present or not");
			
		}
	
	
	}
	

}
