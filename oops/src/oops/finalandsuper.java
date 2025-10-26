package oops;
//if i use final infront of a class then i couldn't be able to extends it into an another class

/*final class varr{
	// if i use finl keyword besides int a then it'll not change when we try to change 
	int a = 100;

	// if i use final in front of a method then i cannot overide it in another class
	 void display() {
		System.out.println(a);
	}
}

class varr2 extends varr{

	void display() {
		System.out.println(a+a);
	}
}

public class finalandsuper {

	public static void main(String[] args) {
		 
		varr v = new varr();
		v.a=200;
		v.display();
		
		varr2 v2 = new varr2();
		v2.display();

	}

}
*/
//super key word is use when we try to inherit the properties of a perent class
//into a child class with the old values of parent class

class animal{
	int a =100;
	void show() {
		System.out.println(a);
	}
	void eats() {
		System.out.println("khaa raha hoon");
	}
}

class lion extends animal{
	int a = 500;
	
	void show() {
		System.out.println(super.a); // here it's use like this for variable.
	}
	void eats() {
		System.out.println("mai sher hoon or khaana khaa raha hoon");
		super.eats(); // here it's used for a method.
	}
	
}

public class finalandsuper {

	public static void main(String[] args) {
		
		lion sher = new lion();
		
		sher.eats();
		sher.show();
		

		
		
		
	}
}
