package Arrays;

import java.util.Arrays;

public class sortingofarraybyforloop {

	public static void main(String[] args) {
			
		int a[] = {4,2,8,5,3};
		System.out.println("before sorting the elements:"+Arrays.toString(a));
		int n=a.length;
		
		for(int i=0;i<n-1;i++) { //for passes like if we have 5no. then pass 4
			for(int j=0; j<n-1;j++) {
				if(a[j]>a[j+1]) {
					
					int temp =a[j];
					a[i]=a[j+1];
					a[j+1]=temp;
				}
			}
			
		}
		System.out.println("after sorting the element"+Arrays.toString(a));
				

	}

}
