package Arrays;

import java.util.Arrays;

public class sortingarraynum {

	public static void main(String[] args) {
		
		int a[]= {100,700,900,400,500,300};
		
//		for(int x:a) {
//			System.out.println(x);
//		}

//		just for printing use this statement
		
		
//		before sorting
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		
//		aftersorting
		
		System.out.println(Arrays.toString(a));
	}

}
