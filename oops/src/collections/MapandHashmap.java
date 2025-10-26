package collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MapandHashmap {

	public static void main(String[] args) {
		// hasmap is a class implemented map interface
		/* it stores data in form of keys and values , pairs
		 * key should be always unique n=but you can write duplicate values in keys
		 * insertion isn't possible because there's no index to assign.
		 */
		//declaration
//		HashMap hm = new HashMap();
//		Map hmm = new Map();
		
		HashMap <Integer,String> hm = new HashMap<Integer,String>();

		//adding the values in the hashmap
		
		hm.put(100, "HIMANSHU");
		hm.put(101, "Sohan");
		hm.put(102, "Kamal");
		hm.put(103, "Monu");
		hm.put(104, "Pramila");
		hm.put(105, "Sunita");
		
		System.out.println(hm);
		System.out.println(hm.size());
		
		//if you want to remove then
		hm.remove(100);
		//after removing
		System.out.println(hm);
		
		//if you want to access then
		System.out.println(hm.get(102));
		
		//if you want to print all the keys from hasmap then
		System.out.println(hm.keySet());
		//and if values
		System.out.println(hm.values());
		//if want everthing key and values together
		System.out.println(hm.entrySet());
		
		//want to read all values or item from hashmap normal for loop doesnt work foreach
		//will work.
		
		for(Object x:hm.entrySet()) {
			System.out.println(x);
		}
		//either you can use this way too
		
		for(int k:hm.keySet()) {
			System.out.println(k+"      "+hm.get(k));
		}
	
		//by using iterator
		
		Iterator  it =hm.entrySet().iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
	
		}
	
	}

}
