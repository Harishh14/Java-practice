package loops;

public class breakstatement {

	public static void main(String[] args) {
		
		for(int i=1; i<=10;i++) {
//			if(i>5) {
//				break;
			if(i==2 || i==6 || i==8) {
				
				continue;
			}
			System.out.println(i);
		}
	}

}
