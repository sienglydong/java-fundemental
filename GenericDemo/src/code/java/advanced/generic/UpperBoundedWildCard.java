package code.java.advanced.generic;

import java.util.List;

public class UpperBoundedWildCard {
	public static void main(String[] args) {
		List<Integer> list1 = List.of(1,2,3,4);
		double result =  sum(list1);
		System.out.println(result);
		
		List<Double> list2 = List.of(1.5,2.5,3.5,4.5);
		double result2 =  sum(list2);
		System.out.println(result2);

	}
	
	public static double sum(List<? extends Number> numbers) {
		double total = 0;
		for(Number num : numbers) {
			total+=num.doubleValue();
		}
		return total;
		
	}

}
