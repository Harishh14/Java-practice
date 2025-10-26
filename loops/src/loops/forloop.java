package loops;

public class forloop {

	public static void main(String[] args) {
		
//		first initialization happen then condition is checked if statement is true it prints the statement
//		and then incriment but initialization occurs only once after that condition->statement->increment
		
//		int i = 1;
//		
//		for(i = 1; i<=10;i++) {
//			System.out.println(i);
//		}
		
		for( int i=10; i>=1;i--) {
			if(i%2==0) {
				
				System.out.println(i+ " even number");
			}
			else {
				System.out.println(i+ " odd number");
			}
		}

	}

}
