package code.java.advanced.generic;

import java.util.ArrayList;
import java.util.List;

public class GenericMethod {

	public static <T> boolean isEqual(GenericType<T> t1 , GenericType<T> t2) {
		
		return t1.getValue().equals(t2.getValue());
	}
	
	public static <T> List<T> combine(List<T> list1 , List<T>list2){
		List<T> result = new ArrayList<>();
		result.addAll(list1);
		result.addAll(list2);
				
		return result;
		
	}
	public static void main(String[] args) {
//		GenericType<Double> t1  = new GenericType<>();
//		t1.setValue(5.0);
//		
//		GenericType<Double> t2  = new GenericType<>();
//		t2.setValue(5.01);
//		
//		boolean test  = GenericMethod.<Double>isEqual(t1, t2);
//		System.out.println(test); 
		
		List<Integer> list1 = new ArrayList<>();
		list1.add(100);
		list1.add(200);
		
		List<Integer> list2 = new ArrayList<>();
		list2.add(300);
		list2.add(400);
		
		List<Integer> result = combine(list1, list2);
		System.out.println(result);
		
		
	}
}
