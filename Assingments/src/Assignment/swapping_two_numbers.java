package Assignment;

public class swapping_two_numbers {

	public static void main(String[] args) {
		 
//		using a third variable
		int a= 10;
		int b =20;
//		int t = 0;
//		t=a; //now t =10
//		a=b; //a=20
//		b=t; //now b =10
		
		
		//using a + b method.
//		a= a+b; //a=30
//		b=a-b; //b=30-20=10
//		a=a-b; //a= 30-10=20
		
		//using multiplication and dision method.
		
//		a=a*b; //200
//		b=a/b; //200/20=10
//		a=a/b; //200/10=20
		
		//using bitwise.
//		a=a^b;
//		b=a^b;
//		a=a^b;
 
//using single line statement.		
		
		//program goes right to left 
//   b= 10+20=30  and a =20 
		//b=10
		b=a+b -(a=b); 
		System.out.println(a+" "+b );
		
		
		

	}

}
