package casting;

class parent {
	String name = "himanshu";

	void m1() {
		System.out.println("this is m1 from parent class");
	}
}

class child extends parent {
	int id = 100;

	void m2() {
		System.out.println("this is m2 from child class");
	}
}

public class typecastingbyobjects {

	public static void main(String[] args) {

//	child c = new child();
//	String n = c.name;
//	System.out.println(n);
//	c.m1();
//	System.out.println(c.id);
//	c.m2();

// now we'll perform upcasting .

//		parent p = new child();
//		p.m1(); // we can access parent variables and method but we cannot access child's
				// because
// reference variable is from parent class and object is from child class.

// now we'll perform downcasting.
		parent p = new child();
		child c = (child) new parent();
//		a     b   =   c           d
	/*1.rules of downcasting first rule  relation between c=casting type and d .lower class either same as refernce variable class 
	of there should be a relation between refernce class and downcasting class.
	2.c must be same or child of a
	
	3.the underlying type of object d must be same or child of c */
		
//	4. if rule 1,2 is failed then we get compiler error and if rule 3 is failed then we get
//	runtime error
	
	
	}

}
