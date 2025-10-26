package day03;

public class Operators_and_expressions {

	public static void main(String[] args) {	
		
//		int a =5;
//		int b= 6;
//		
//		System.out.println(a+" "+b);
		
//		airthmatic operators
//		+ - * / %
//		int a=10, b = 15;
//		System.out.println("sum of a and b is:"+(a%b));
		
//		relational operators
//		returns boolean value
		
		int a=1000, b = 150;
		
		System.out.println(a==b);
		System.out.println(a!=b);
		
//		3) logical operators
//		&& || !
		
		boolean x = true;
		boolean y = false;
		
		System.out.println(x && y); 
		System.out.println(x || y);
		System.out.println(x!=y);
		
		boolean b1 = 10>20;
		System.out.println(b1);
		
		boolean b2 = 20>10;
		System.out.println(b2);

		
		System.out.println(b1 && b2);
		System.out.println(b1 || b2);
		System.out.println(!b1);
		
		System.out.println((10<20) && (20>10));
		
//		increment operators
		int j = 10;
//		int res = j++;
		int res = ++j;
		System.out.println(res);
				
//		assignment operator 
		
		int p =10;
		
		p +=10;
		System.out.println(p);
		
		p -=5;
		System.out.println(p);
		
		p *=2;
		System.out.println(p);
	}

}
