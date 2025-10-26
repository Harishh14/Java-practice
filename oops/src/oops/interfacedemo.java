package oops;

interface shape{
	int length = 10 ;
	int width = 20 ;
	
	//abstract object or method and its public by nature and we dont add any implementations
	//in abstract method.
	void circle();
	
	//interface allows only default and static methods to add implementations 
	
	default void square() {
		System.out.println("hello i'm a default square");
	}
	
	static void rectangle() {
		System.out.println("hellow i'm a static method");
	}
}

// we writes implements after main class
public class interfacedemo implements shape {
	
	public void circle() {
		System.out.println("hello i'm a circle-abstract method");
	}
	
	void triangle() {
		System.out.println("hellow i'm a triangle method");
	}
	public static void main(String[] args) {
		
		interfacedemo idobj = new interfacedemo();
		idobj.triangle();
//		idobj.circle();
//		idobj.square();
//		shape.rectangle(); // we access static methods directly in same but because its not
		//in a same class and belongs to interface so that's why we have to add interface name
		
		//scenario #2
		
//		shape sh = new shape(); we cannot store interface object by using interface reference
//		class we cannot instanciate interface
// 	but we can use it as a reference interface variable

// its holding only interface methods and variables and do not resposible for any outside class 		
		shape sh = new interfacedemo();
		sh.circle();
		sh.square();
		shape.rectangle();
		//sh.triangle(); we cannot access 
		// we can access varibles directly if they are static by using just interface name or 
		//class name
		System.out.println(shape.length*shape.width);
		
	}

}
