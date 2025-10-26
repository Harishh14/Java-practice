package oops;

public class polyadder {
	int a=10,b=20;
	void sum() {
		System.out.println(a+b);
	}
	
	void sum(int x, int y) {
		System.out.println(x+y); //number different means int, double ,bool
	}
	
	void sum(int x , double y) { //data type different int and double is different
		
		System.out.println(x+y);
		
	}
	
	void sum(double x , int y) { //order different 
		System.out.println(x+y);
	}
	
	void sum(int a,int b,int c) {
		System.out.println(a+b+c);
		
	}
	
	public static void main(String[] args) {
		
		polyadder addobj = new polyadder();
		addobj.sum();
		addobj.sum(100, 200);
		addobj.sum(10.5,15);
		addobj.sum(15, 20.5);
		addobj.sum(15, 20, 15);
	}

}
