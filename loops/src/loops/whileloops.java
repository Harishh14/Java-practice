package loops;

public class whileloops {

	public static void main(String[] args) {

//	print hello 10 time
//		int i = 1;
//		
//		
//		while(i<=10) {
//			System.out.println("hello");
//			i++;
//		}

//		example 2:- print even number from 2 to 10
//		int i = 2;
//		
//		while(i<=10) {
//			System.out.println(i);
//			i+=2;
//		}
//		
////		approach#2
////		with the help of loop
//		int i = 1;
//
//		while (i <= 10) {
//
//			if (i % 2 == 0) {
//				System.out.println(i);
//			}
//			i++;
//		}
		
		
//		approach 3 print odd and even in front of them
		
		int i = 10;
		
		while(i>=1) {
			
			if(i%2==0) {
				
				System.out.println(i+" even number");
			}
			else {
				System.out.println(i+" odd number");
			}
			i--;
		}
	
	
	}

}
