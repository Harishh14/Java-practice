package loops;

public class whilevsdowhileloop {

	public static void main(String[] args) {
		
//		int i =1;
//		
//		while(i<=5) {
//			System.out.println(i);
//			i++;
//		}
		
		
		
		
//		do while loop
		
		int i=1;
		
		do {
			if(i%2==0) {
				
				System.out.println(i+ " even number");
			}
			else {
				System.out.println(i+" odd number");
			}
			i++;
		}while(i<=15);

	}

}
