package code.java.advanced.stream;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamDemo2 {

	public static void main(String[] args) {
			
		List<Student> students = List.of(
				
				new Student("sieng", 20, List.of("english","khmer")),
				new Student("sweetheart", 19, List.of("math","history")),
				new Student("hanxin", 18, List.of("japan","math")),
				new Student("Cyong", 17, List.of("math","physic")),
				new Student("Ly Pu E", 16, List.of("chinese","khmer"))				
				
				);
		
		List<String> collect = students.stream()
		.flatMap(st -> st.getSubjects().stream())
		.distinct()
		.collect(Collectors.toList());
		System.out.println(collect);
		
		
		// if we want to group and count
		Map<String, Long> collect2 = students.stream()
		.collect(Collectors.groupingBy(st -> st.getName(), Collectors.counting()));
		System.out.println(collect2);
		
		
	
						
			
			
		
	}

}
