package exception;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class checkedexcep_throw {

	public static void main(String[] args) throws InterruptedException, FileNotFoundException {
		
		System.out.println("program is started");
		System.out.println("program is processing");
		
		//if we want to add a delay between printing of these declaration we use thread.sleep
		
//			try {
//			Thread.sleep(5000);
//			}
//			catch(InterruptedException e) 
//			{
//				
//			}
			// if you use throws then name of exception directly printed to the main method
				
			Thread.sleep(5000);
			
			FileInputStream file = new FileInputStream("C:\\TEXT.text");  
			
		System.out.println("program is executed");
		System.out.println("program is closed");

	}
//unchecked exceptions cab be only handled by try and catch method and checked exceptions
	//can be handled by try and catch and with throws also.
}
