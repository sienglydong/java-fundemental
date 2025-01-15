package code.java.basic.map;

import java.util.SortedMap;
import java.util.TreeMap;

public class TreeMapDemo {

	public static void main(String[] args) {
		TreeMap<String, Integer> fruitMap = new TreeMap<>();
		fruitMap.put("apple", 20);
		fruitMap.put("banana", 30);
		fruitMap.put("orange", 80);
		fruitMap.put("mango", 10);
		fruitMap.put("test", 90);
		// show firstkey ,and last key   when we add element to map it will ascending sort
		System.out.println(fruitMap);
//		System.out.println(fruitMap);
//		System.out.println(fruitMap.firstKey());
//		System.out.println(fruitMap.lastKey());
//		System.out.println(fruitMap.firstEntry());
//		System.out.println(fruitMap.lastEntry());
		
		//System.out.println(fruitMap.higherKey("mango"));
		//System.out.println(fruitMap.lowerKey("o"));
		//System.out.println(fruitMap.ceilingKey("bananag"));
		//System.out.println(fruitMap.floorKey("orange"));
//		System.out.println(fruitMap.pollFirstEntry());
//		System.out.println(fruitMap.pollLastEntry());// return and delete element
//		System.out.println(fruitMap);
		
		
//		SortedMap<String, Integer> headMap = fruitMap.headMap("mango",true);
//		System.out.println(headMap);
//		
		
//		SortedMap<String, Integer> tailMap = fruitMap.tailMap("mango",false);
//		System.out.println(tailMap);
//		
		
		System.out.println(fruitMap.subMap("banana",false, "orange",true));
		
	}

}
