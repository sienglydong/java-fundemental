package code.java.advanced.stream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo1 {

	public static void main(String[] args) {
		
		//Stream cannot reuse
		//source
		List<String> names = List.of("sieng","Sweetheart","heeheee","sieng");
		
		Stream<String> streamName = names.stream(); //obtain stream instance
		
		streamName
		//.filter(p -> p.contains("S"))
		//.map(n -> n.length()) // intermediate operation
		//.distinct() // collect only the item that not repeat
		.collect(Collectors.toSet())// or we can use this instead of distinct
		
		.forEach(System.out::println); // terminal operation
		//.count();
		
		
		
		//if we want to count length of name above
		
		List<Integer> collect = names.stream()
		.distinct()
		.map(String::length)
		.collect(Collectors.toList());
		System.out.println(collect);
		
		
		
	}

}
