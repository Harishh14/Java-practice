package Conditionals;

public class assignments {

	public static void main(String[] args) {

//		int a =50,b=65 c=10;
//	1. find smallest in between two numbers program	
//		if(a>b && b<a) {
//			
//			System.out.println("The greater number is "+a);
//		}
//		else {
//			System.out.println("the greater numberis "+b);
//		}
//		int greater= (a>b)? a:b;
//		System.out.println(greater);

//		2.now second is find smallest between three numbers.

//		int a =50,b=5, c=1;
//		
//		if(a<b && a<c) {
//			System.out.println("the smaller number is A "+a);
//		}
//		else if(b<a && b<c) {
//			System.out.println("the smaller number is "+b);
//		}
//		else {
//			System.out.println("the smaller number is c "+c);
//		}

//		3. now build a program that prints weeknumber based on weekname

		String weekname = "saturday";
//		System.out.println(weekname);
		switch (weekname) {

		case "sunday":
			System.out.println(1);
			break;

		case "monday":
			System.out.println(2);
			break;

		case "tuesday":
			System.out.println(3);
			break;
		case "wednesday":
			System.out.println(4);
			break;
		case "thrusday":
			System.out.println(5);
			break;
		case "friday":
			System.out.println(6);
			break;
		case "saturday":
			System.out.println(7);
			break;

		}

	}

}
