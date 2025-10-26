package oops;

public class staticdemo {
    static int a= 10;
    String b;
    
    static void m1() {
    	System.out.println("this is a static class.......");
    }
    
    void m2() {
    	System.out.println(b);
    	System.out.println("this is a non-static classs");
    }
    
    void m3() {
    	System.out.println();
    }
	public static void main(String[] args) {
		
		System.out.println(a);
		m1();
		
		staticdemo st = new staticdemo();
		st.b="harish";
		st.m2();
		
		
	}

}
