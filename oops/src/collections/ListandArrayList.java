package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListandArrayList {

	public static void main(String[] args) {
		/*collection is route interface and extended by list and set interface and
		 * implemented by ArrayList and HashSet class 
		 * collection means:- collection or group of data/object/elements.
		 * collection is an interface which is available in java util class.
		 * 
		 *  ArrayList is a class which is implemented by list interface.
		 *  1) it stores type of hetrogenous data
		 *  2)allows null multiple nulls
		 *  3)allows duplicate values
		 *  4) insertion oder is -> index like array.
		 */
	
		//declaration
		
		ArrayList mylist = new ArrayList(); //for hetrogeneous
		// either we can write this-> List mylist = new ArrayList();
	
//		if we want to add homogenous type of data so we have to add wrapper class after Name of 
		// reference class variable
		
//		List <Integer> mylist = new ArrayList <Integer>(); // for homogeneous
//		ArrayList<String> mylist = new ArrayList<String>();
	
		//for adding data to the arraylist 
		mylist.add(100);
		mylist.add("Himanshu");
		mylist.add(true);
		mylist.add(100.5);
		mylist.add('A');
		mylist.add(100);
		mylist.add(null);
		mylist.add(null);
	
		//for calculating the size of arraylist and total items
		
		System.out.println(mylist.size());
	
		//for printing the items in the list.
		System.out.println(mylist);
		
		//for removing the data from the arraylist
		mylist.remove(2);
		//after removing the 3 number
		System.out.println(mylist);
		
		//for updation or replace
		mylist.set(1, "soni");
		//after updation
		System.out.println(mylist);

		//for accesing specific value from the index or arraylist
		System.out.println(mylist.get(2));
		
		//reading all elements.
		//by for loop
		
//		for(int i = 0;i<mylist.size()-1;i++) {
//			System.out.println(mylist.get(i));
//		}
		
		//by advance for loop or for each loop.
		
//		for(Object all:mylist) {
//			System.out.println(all);
//		}
		
		//using iterator and its not follow any index
		
		Iterator it =mylist.iterator();
		//we use while loop for this and use hasnext and next
		
//		while(it.hasNext()) {
//			System.out.println(it.next());
//		}
		
		//checking if arraylist empty or not.
		System.out.println(mylist.isEmpty());
		
		// if we want to remove multiple elements then we have to create an another class and
		//then add names remove them 
		
		ArrayList mylist2 = new ArrayList();
		
		mylist2.add(100);
		mylist2.add("Himanshu");
		mylist2.add(true);
		mylist.removeAll(mylist2);
		System.out.println(mylist);
		
		//if we want to delet all elements from a class then we use clear
		
		mylist.clear();
		System.out.println(mylist.isEmpty());
		
		
	}

}
