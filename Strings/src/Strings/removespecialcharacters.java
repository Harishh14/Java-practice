package Strings;

public class removespecialcharacters {

	public static void main(String[] args) {
		
		String s ="%%%$$ java #### selenium&&&&& ***** !! testing !2@";
		s= s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s);

		String s1 ="java testing selenium    monster";
		s1=s1.replaceAll("[\\s]", "");
				System.out.println(s1);
		
	}

}
