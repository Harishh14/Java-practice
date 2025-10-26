package oops;

//single inheritance
	
	class A {
		int a =100;
		void display() {
			System.out.println(a);
		}
	}
	
	class B extends A{
		int b = 200;
		void show() {
			System.out.println(b);
		}
	}
	
	class C extends B{
		
		int c = 300;
		void print() {
			System.out.println(c);
		}
	}
	public class inheritancedemo {
	
	public static void main(String[] args) {
		//way to pass parameter in main method 
//		System.out.println(args.length);
//		
//		for(String value:args) {
//			System.out.println(value);
//		}

		//single inheritance
		
//		B b1 = new B();
//		System.out.println(b1.b);
//		System.out.println(b1.a);
//		
//		b1.display();
//		b1.show();
		
		//multi level inheritance
		
		C c1 = new C();
		System.out.println(c1.a);
		System.out.println(c1.c);
		
		c1.print();
		
	}

}
