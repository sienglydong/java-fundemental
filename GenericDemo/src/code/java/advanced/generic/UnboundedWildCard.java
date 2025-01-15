package code.java.advanced.generic;

import java.util.List;

public class UnboundedWildCard {
	public static void main(String[] args) {
		List<Integer> list = List.of(1,2,3,4);
		displayData(list);
		List<String> list1 = List.of("Sieng","Sweetheart");
		displayData(list1);
	}
	public static void displayData(List<?> list) {
		for(int i = 0 ; i < list.size() ; i ++) {
			System.out.println(list.get(i));
			
		}
		
	}

}
