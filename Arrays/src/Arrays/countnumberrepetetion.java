package Arrays;

public class countnumberrepetetion {

	public static void main(String[] args) {
		
		int a[]= {100,200,300,300,400,300,500};
		int search_e = 300;
		int count = 0;
		
	
		
//		for(int i=0; i<a.length;i++) {
//			if(a[i]==search_e) {
//				count++;
//				
//			}
//		}
//			
		for(int x:a) {
			if(x==search_e) {
				count++;
				
			}
			
		}
		
		
		System.out.println("total number of repetetions are: "+count);
		
				
	}

}
