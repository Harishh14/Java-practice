package Arrays;

public class numberfinder {

	public static void main(String[] args) {
		
		int a[] = {200,200,300,400,500,600};
		
		int search_el = 200;
		
		boolean status = false;
//		for(int i=0; i<a.length;i++) {
//			
//			if(a[i]==search_el) {
//				System.out.println("element found "+search_el);
//				status =true;
//				break;
//			}
//			if(status==false) {
//				System.out.println("element not found");
//				break;
//			}
//			
//		}
		
		for(int x:a) {
			if(x==search_el) {
				System.out.println("element found "+search_el);
				status =true;
				break;
			}
			if(status==false) {
				System.out.println("element not found");
				break;
			}
			
		}
		
		
		
	}

}
