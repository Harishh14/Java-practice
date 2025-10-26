package oops;

class abc{
	
	void m1(int a) {
		System.out.println(a);
		
	}
	
	void m2(int b) {
		System.out.println(b);
	}
}

class xyz extends abc{
	/*overiding means declartion of heading of methods is same but inside method
	or content can be changed*/
	void m1(int a) {
		System.out.println(a*a);
	}
	
	/* overloading means only mathood name is same but declaration is always changed
	 */
	 void m2(int a ,int b) {
		 System.out.println(a+b);
	 }
}



public class overloadvsoveride {

	public static void main(String[] args) {
		
		xyz over = new xyz();
		over.m1(10);
		over.m2(100); //overiding.
		over.m2(10, 40); //overloading
	}

}
