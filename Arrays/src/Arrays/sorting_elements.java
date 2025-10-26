package Arrays;

import java.util.Arrays;
//import java.util.Collections;

public class sorting_elements {

	public static void main(String[] args) {

//		Integer a[]=	{30,50,20,60,10,40};
		int a[] = { 30, 50, 20, 60, 10, 40 };
		System.out.println("array element before sorting: " + Arrays.toString(a));

		int n = a.length;
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - 1; j++) {

				if (a[j] > a[j + 1]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
				}

			}
		}

		System.out.println("after sorting the elements: " + Arrays.toString(a));

		//// for printing in a decending order
//		Arrays.sort(a,Collections.reverseOrder());
//		
//		System.out.println(Arrays.toString(a));

	}

}
