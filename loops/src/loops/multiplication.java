package loops;

public class multiplication {

	public static void main(String[] args) {
		
		int num = 12345;
		int fac =1;
		
		for(;num>0;num = num/10) {
			int last =num%10;		
			fac = fac*last;
			
			
		}
		System.out.println(fac);
	}

}
