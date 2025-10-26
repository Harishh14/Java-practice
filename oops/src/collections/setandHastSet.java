package collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class setandHastSet {

	public static void main(String[] args) {
		
		/*collection is route interface and extended by list and set interface and
		 * implemented by ArrayList and HashSet class 
		 * collection means:- collection or group of data/object/elements.
		 * collection is an interface which is available in java util class.
		 * 
		 *  HashSet is a class which is implemented by Set interface.
		 *  1) it stores type of hetrogenous data
		 *  2)doesn't allows null multiple nulls
		 *  3)doesn't allows duplicate values
		 *  4) insertion is not possible or preserved.
		 */
//this for hertrogeneous data storing if you want to date of same nature and same data type 
		//then you have you write data type after hashset or set.
//		HashSet <Integer> myset = new HashSet<Integer>(); //like this
		
//		Set myset = new HashSet();
		HashSet myset = new HashSet();
		
		myset.add(100);
		myset.add("Himanshu");
		myset.add(true);
		myset.add(100.5);
		myset.add('A');
		myset.add(100);
		myset.add(null);
		myset.add(null);
		
		System.out.println(myset.size()); //for size
		System.out.println(myset); //for print
		
		//if we want to remove in hashset so because there's no index so we have to direct 
		//enter value that we want to remove.
		myset.remove('A');
		System.out.println(myset); //after removal
		
//		insertion is not possible because there's no array
		
		//access specific element is not possible and if still you want to access then you 
		//need to covert hashset into arraylist.
		
		ArrayList arr = new ArrayList(myset);
		System.out.println(arr.get(2));
		
		//if want to update.
		arr.set(2, "himanshu");
		System.out.println(arr);
		
		//if you want to read all elements so we cannot do it by for loop because we dont have
		//access to index of array. we have to use foreach loop.
		
		for(Object x:myset) {
			System.out.println(x);
		}
		
//		if want to do with iterator
		
		Iterator <Object> it = myset.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		//if want to clear then we use this below.
		
		myset.clear();
		//after clear
		System.out.println(myset.isEmpty());
		
		
	}

}
