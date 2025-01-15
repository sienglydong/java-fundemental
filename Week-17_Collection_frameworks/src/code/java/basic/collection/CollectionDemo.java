package code.java.basic.collection;

import java.util.ArrayList;
import java.util.Comparator;

public class CollectionDemo {

	public static void main(String[] args) {
		
		ArrayList<String> nameList = new ArrayList<>();
		// add element to arraylist
		nameList.add("Sieng");
		nameList.add("ly");
		nameList.add("dong");
		
		
		
		
	/*	// access element by index
		
		System.out.println(nameList);
		String name = nameList.get(0);
		System.out.println(name);
		
		//update element in arraylist		
		nameList.set(2,"SweetHeart");
		System.out.println(nameList);
		
		// remove element from arraylist
		
		nameList.remove(1);
		System.out.println(nameList);
		
		// return length of the arraylist
		System.out.println(nameList.size()); 
		// sort elememt in arraylist
		Comparator<String> compare = new Comparator<String>() {
			
			@Override
			public int compare(String o1, String o2) {
				return o1.compareTo(o2);
			}
		};
		nameList.sort(compare);
		System.out.println(nameList); 
		
		
		boolean exit = nameList.contains("Sieng");
		System.out.println(exit);
		
		// isEmpty let us know arraylist have element or not
		System.out.println(nameList.isEmpty());
		
		// search index of the element in the arraylist if not found index will be -1		
		System.out.println(nameList.indexOf("Sieng")); */
		
		// use for and foreach with arraylist
		
		for(int i = 0 ; i < nameList.size() ; i++) {
			System.out.println(nameList.get(i));
			
		}
		for(String name : nameList) {
			System.out.println(name);
			
		}
		
		
	}

}
