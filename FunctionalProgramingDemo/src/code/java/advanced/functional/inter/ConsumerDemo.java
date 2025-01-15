package code.java.advanced.functional.inter;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ConsumerDemo {

	public static void main(String[] args) {
		
		Consumer<String> print = t -> System.out.println(t);
		print.accept("sieng hrrr");
		
		List<Integer> list = List.of(1,2,3,4,5);
		Consumer<List<Integer>> display = intlist -> {
			System.out.println("=====================");
			System.out.println(intlist);
				
		};
		//display.accept(list);
		
		Consumer<Integer> display2 = num -> System.out.println(num);
		//list.forEach(display2);
		//list.forEach(n -> System.out.println(n));
		
		//Method Reference = list.forEach(n -> System.out.println(n));
		list.forEach(System.out::println);
		Supplier<String> supplier = ()->"Sieng";
		supplier.get();
		
		
		
		
		
		list.forEach(System.out::println);
		
		
		
	}

}
