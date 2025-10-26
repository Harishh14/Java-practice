
package Arrays;
import java.util.Arrays;

public class sortingstrings {

	public static void main(String[] args) {
		
//		char c[] = {'a','z','b','s','c','d'};
		String s[] = {"harry","priya","jerry","kamlesh"};
		System.out.println("before sorting: "+Arrays.toString(s));
		
		Arrays.sort(s);
		
		System.out.println("after sorting: "+Arrays.toString(s));
		
	}

}
