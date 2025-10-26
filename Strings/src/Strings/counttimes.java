package Strings;

public class counttimes {

	public static void main(String[] args) {
			
//		String s = "abbdadaadddaaaa";
//		char a[]= s.toCharArray();/
//		int target = 'a';
//		int count = 0;
//		
//		
//		for(int i=0;i<s.length();i++) {
//			if(s.charAt(i)==target) {
//				count++;
//			}
//			
//		}
//		
//		System.out.println(count);

		String s = "abbdadaadddaaaa";
		
		int beforecal= s.length();
		
		int aftercal = s.replace("a","").length();
		
		
		System.out.println(beforecal-aftercal);
		
		
	}

}
