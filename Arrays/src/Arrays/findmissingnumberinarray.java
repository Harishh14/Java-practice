package Arrays;

public class findmissingnumberinarray {

	public static void main(String[] args) {
		 
		int a[]= {1,2,4,5,6,3,8,9,10};
		
		int sum1 =0;
		for( int i=0;i<a.length;i++) {
			
			sum1=sum1+a[i];
							
		}
		
		System.out.println("sum1 total is the: "+ sum1);
		
		int sum2=0;
		
		for(int i=1;i<=10;i++) {
			sum2 =sum2 +i;
		}
		
		System.out.println("sum2 total is the: "+ sum2);

		System.out.println("missing number is: "+(sum2-sum1));
	}

}
