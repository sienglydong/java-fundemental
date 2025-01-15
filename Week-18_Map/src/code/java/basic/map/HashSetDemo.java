package code.java.basic.map;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
//		
//		HashSet<String> names = new HashSet<>();
//		//add element to set
//		names.add("siengggg");
//		names.add("heeeee");
//		names.add("haaaa");
//		System.out.println(names);
//		List<String> list = new ArrayList<>();
//		list.add("Sasa");
//		list.add("haha");
//		names.addAll(list);
//		System.out.println(names);
//		//remove
//		names.remove("haha");
//		
//		// use iterator
//		Iterator<String> iterator = names.iterator();
//		while(iterator.hasNext()) {
//			String name = iterator.next();
//			System.out.println(name);
//			
//		}
		
		
		Set<Integer> set1 = new HashSet<>();
		set1.add(10);
		set1.add(20);
		set1.add(30);
		set1.add(40);
		Set<Integer> set2 = new HashSet<>();
		set2.add(10);
		set2.add(40);
		set2.add(20);
		set2.add(30);
		//set1.addAll(set2); // union
		//set1.retainAll(set2); // intersect
		//set1.removeAll(set2); // it mean somnom A-B
		
		boolean containsAll = set1.containsAll(set2); // it mean somnom rong so element in set2 must have in set1 
		
		
		System.out.println(containsAll);
	}

}
