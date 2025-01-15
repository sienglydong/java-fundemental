package code.java.advanced.functional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StudentApplication {

	private static List<Student> listS = List.of(
			new Student(1,"sieng","M",12),
			new Student(1,"sieng","F",12),
			new Student(1,"sieng","F",12),
			new Student(1,"sieng","F",12),
			new Student(1,"sieng","M",12)
			
			
			);
			
	public static void main(String[] args) {
		List<Student> list1 = getStudentDeclearative(listS);
		list1.forEach(System.out::println);
		
		

	}
	public static List<Student> getStudentDeclearative(List<Student> students){
		
		return students.stream()
		.filter(st->st.getGender().equals("F"))
		.limit(3)
		.collect(Collectors.toList());
		
	}

}
