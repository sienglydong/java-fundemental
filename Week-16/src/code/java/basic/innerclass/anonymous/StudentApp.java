package code.java.basic.innerclass.anonymous;

import java.util.Arrays;
import java.util.Comparator;

public class StudentApp {

	public static void main(String[] args) {
		Student[] students = new Student[] {
			new Student("Sieng",20,"Male"),
			new Student("LY",20,"Male")
		};
		for(Student student : students) {
			System.out.println(student);
			
		}
		Comparator<Student> sortByname =  new Comparator<Student>() {
			
			@Override
			public int compare(Student o1, Student o2) {
				return o1.getName().compareTo(o2.getName());
			}
		};
		
		Arrays.sort(students, sortByname);
		System.out.println("======================");
		for(Student student : students) {
			System.out.println(student);
			
		}
	}

}
