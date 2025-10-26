package casting;

public class typecastingobjectmethod {

	public static void main(String[] args) {
		
		// if you don't know the which type to use in reference as variable class then we use
		//object because object include al;l and every class.
//		Object o = new String("welcome");
//		StringBuffer sb =  (StringBuffer) o;
		//in this rule ist is satisfied that stringbuffer is child or relation of object class
		// and second rule is also passed that refernce class and class method is same c and a
		//but rule 3 is not passed because uderlying object of o is not same or relative of class 
		//method = c . so it's invalid scenario.
		
//		ex 2
		
//		String ss = new String("welcome");
//		StringBuffer sb =  (StringBuffer) ss;
//	rule 1st is failed and so we don't need to check other rules.
		
		
//		ex 3
		Object ss = new String("welcome");
		StringBuffer sb =  (StringBuffer) ss;
		//in this rule 1 is true , rule 2 is passed, rule 3 is failed.
	}

}
