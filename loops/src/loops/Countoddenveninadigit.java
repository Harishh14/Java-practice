package loops;

public class Countoddenveninadigit {

	public static void main(String[] args) {
		
		int num = 1235449;
		
		String count_even = "";
		String count_odd = "";
		
		while(num>0) {
			
			int rem= num%10;
			if(rem%2==0) {
//				for only count we use count_even++;
				count_even= count_even + " "+ rem;
			}
			else {
				count_odd =rem +" "+count_odd;
			}
			num=num/10;
							
		}
		
		System.out.println("so even number count is: "+count_even);
		System.out.println("so odd number count is: "+count_odd);
			
		

	}

}
