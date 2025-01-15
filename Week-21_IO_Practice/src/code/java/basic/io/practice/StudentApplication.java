package code.java.basic.io.practice;

import java.util.List;

import code.java.basic.io.practice.entity.Gender;
import code.java.basic.io.practice.entity.Student;
import code.java.basic.io.practice.entity.helper.FileHelper;
import code.java.basic.io.practice.entity.helper.StudentaHelper;
import code.java.basic.io.practice.entity.service.StudentService;

public class StudentApplication {

	public static void main(String[] args) {
		/*
		//Student student1 = new Student(1, "Sieng", Gender.MALE, 12);
		//Student student2 = new Student(2, "Sey Monster", Gender.FEMALE, 11);
		StudentService studentService = new StudentService();
		//studentService.saveStudent(student2);
		//List<String> data = FileHelper.readData();
		//System.out.println(data);
		//for(String st : data) {
		//	System.out.println(st);
			
		//}
		List<Student> student = studentService.getStudent();	
		for(Student st:student) {
			System.out.println(st.info());
			
		} */
		StudentService studentService = new StudentService();
		
		
		int numberofStudent = 2;
		for (int i = 0 ; i < numberofStudent ; i++) {
			Student student = StudentaHelper.createStudent();
			studentService.saveStudent(student);
		}

	}

}
