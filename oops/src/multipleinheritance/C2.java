package multipleinheritance;

public class C2 extends C1 implements I1 , I2 { 
	// so that's how you can do multiple inhertance 
	//between classes and interfaces
	public void m1() {
		System.out.println(x);
	}
	public void m2() {
		System.out.println(z);
	}
	public static void main(String[] args) {
		
		C2 cobj = new C2();
		cobj.m1();
		cobj.m2();
		cobj.m3();
		
	}

}
