package code.java.advanced.stream;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamDemo3 {

	public static void main(String[] args) {
		
		List<String> names = List.of("sieng","Sweetheart","heeheee","eng");
		
		// anyMatch
		boolean endWithT = names.stream()
		.anyMatch(s -> s.endsWith("t"));
		System.out.println(endWithT);
		
		//allMatch
		boolean AllcontainT = names.stream()
		.allMatch(t -> t.contains("t"));// it mean all the element must contain t if not it will return false
		System.out.println(AllcontainT);
		
		//find first
		Optional<String> nameWithSpecificlength = names.stream()
		.filter(s->s.length() > 7)
		.findFirst();
		//nameWithSpecificlength.isPresent();
		System.out.println(nameWithSpecificlength.get());// we use method get() if what we filter doesnt have it will error occured
		
		//Max and Min
		
		Optional<String> longestName = names.stream()
		.max((x,y)-> x.length() - y.length());
		System.out.println(longestName);
		
		Optional<String> lowestName = names.stream()
		.min((x,y)-> x.length() - y.length());
		System.out.println(lowestName);
		
		
		//reduce
		Optional<String> concatName = names.stream()
		.reduce((a,b)-> a+"--"+b);
		System.out.println(concatName);
		
		String concatName1 = names.stream()
		.reduce("",(a,b)-> a+"==>"+b);
		System.out.println(concatName1);
		
		
		
		
		
		
	}

}
