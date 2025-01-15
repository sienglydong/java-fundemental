package code.java.advanced.generic;

import java.util.List;

public class GenericWildCard {

	public static void main(String[] args) {
		List<Integer> list = List.of(1,2,3,4);
		display(list);
	}
	public static void display(List<?> list) {
		for(int i = 0 ; i < list.size() ; i ++) {
			System.out.println(list.get(i));
			
		}
		
	}

}
