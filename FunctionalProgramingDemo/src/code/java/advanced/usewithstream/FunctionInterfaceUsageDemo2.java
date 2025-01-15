package code.java.advanced.usewithstream;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import code.java.advanced.functional.Student;

public class FunctionInterfaceUsageDemo2 {
	static List<Student> students = List.of(
			new Student(1, "sieng", "M", 20),
			new Student(2, "sonary", "F", 19),
			new Student(3, "reaksmey", "F", 18),
			new Student(4, "Dalin", "F", 17),
			new Student(5, "hanxin", "M", 16),
			new Student(6, "sreypich", "F", 15),
			new Student(7, "T.rex", "M", 14)
			
	);

	public static void main(String[] args) {
		
		//output only female student
		students.stream()
		.filter(g -> g.getGender()=="F")
		.forEach(n -> System.out.println(n.getName()));
		
		// get first 3 students
		
		students.stream()
		.filter(g -> g.getGender()=="F")
		.sorted((o1,o2)-> o1.getAge() - o2.getAge())
		.limit(3)
		.forEach(st -> System.out.println(st.getName()+ " ," +st.getAge() ));
		
		
		//group by gender
		Map<String, List<Student>> mapGroupbyGender = students.stream()
		.collect(Collectors.groupingBy(g -> g.getGender()));
		System.out.println(mapGroupbyGender);
		
		
		//group by using filter
		List<Student> femalelist = students.stream()
		.filter(g -> g.getGender() == "F")
		.collect(Collectors.toList());
		
		List<Student> malelist = students.stream()
		.filter(g -> g.getGender() == "M")
		.collect(Collectors.toList());
		System.out.println(femalelist);
		System.out.println(malelist);
		
		// group by age 
		Map<Integer, List<Student>> mapGroupbyAge = students.stream()
		.collect(Collectors.groupingBy(g -> g.getAge()));
		System.out.println(mapGroupbyAge);
		
		
		//group by age and count
		Map<Integer, Long> mapGroupbyGendercount = students.stream()
		.collect(Collectors.groupingBy(g -> g.getAge(),Collectors.counting()));
		System.out.println(mapGroupbyGendercount);
		
		
		//group student who can vote and cannot vote
		Map<Boolean , List<Student>> map = students.stream()
				.collect(Collectors.partitioningBy(st -> st.getAge()>=18));
		System.out.println(map);
		
		
	}
	
	
	
}
