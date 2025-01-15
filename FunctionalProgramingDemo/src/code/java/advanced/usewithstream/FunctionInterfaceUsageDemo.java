package code.java.advanced.usewithstream;

import java.util.List;

public class FunctionInterfaceUsageDemo {

	public static void main(String[] args) {
		List<String> names = List.of("sieng","sa","sweetheart","Yangkur","Tilong");
		//print all
		//names.stream()
		//.forEach(n -> System.out.println(n));
		
		//print upper
//		names.stream()
//		.map(t -> t.toUpperCase())
//		.forEach(n -> System.out.println(n));
		
		// or we call use this advanced code
//		names.stream()
//		.map(String::toUpperCase)
//		.forEach(System.out::println);
		
		
		//print only name which has length more than 4
		names.stream()
		.filter(name -> name.length()>4)
		.forEach(System.out::println);
		
	}

}
