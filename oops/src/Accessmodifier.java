
	
	class test1 {
		
		private int x = 100;
		
		private void m1() {
			System.out.println("its m1 class");
		}
		
		void getx() {
			System.out.println(x);
		}
		 void callm1() {
			m1();
		}
		
	}
	public class Accessmodifier {
	
	public static void main(String[] args) {
		//access modifiers are 4 types 
		/*public
		protected
		default
		private*/
		/* for accessing private access modifiers you have to create getter and setters
		for accessing a package into another package you have to use import currentpack.needpack
		for accessing protected you have to use inheritance in another class and if you  are 
		using or want to use a classs into different package then first you have to import that 
		package then after that you'll entends that class and then you are able to use 
		the protected access modifier.  */
		
		//in public access modifier you don't need to extends or do anything you can access
		//it anywhere you want to print data.
		
		test1 a = new test1();
		a.getx();
		a.callm1();
	}
	
}
