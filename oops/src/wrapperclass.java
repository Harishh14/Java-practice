
public class wrapperclass {

	public static void main(String[] args) {
		//wrapper class are used to wrapping out one data type into another data type
		
		String s1 = "25";
		String s2 = "25";
		// for parsing string into integer
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));
		
		// for parsing string into double and float data type
		
		String s3 = "25.5";
		String s4 = "25.5";
		
		System.out.println(Double.parseDouble(s3)+Double.parseDouble(s4));
		
		//for parsing string inro boolean data type
		// we cannot add string in s5 variable.
		String s5 ="true";
		System.out.println(Boolean.parseBoolean(s5));
		
		//changing int,double,char,boolean into string
		
		int a = 15;
		boolean b= true;
		char c ='c';
		double d = 10.5;
		
		System.out.println(String.valueOf(a)+" "+String.valueOf(b));
		System.out.println(String.valueOf(c)+" "+String.valueOf(d));
		
			
		
		
	}

}
