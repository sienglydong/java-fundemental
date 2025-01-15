package code.java.basic.io.practice.entity.service;

import java.util.ArrayList;
import java.util.List;

import code.java.basic.io.practice.entity.Gender;
import code.java.basic.io.practice.entity.Student;
import code.java.basic.io.practice.entity.helper.FileHelper;

public class StudentService {

	public void saveStudent(Student student) {
		FileHelper.saveTostring(student.toData());
		System.out.println("Save Successfully");
		
	}
	public List<Student> getStudent() {
		List<String> dataList = FileHelper.readData();
		List<Student> students = new ArrayList<>();
		
		for(String text : dataList) {
		Student student = toStudent(text);
		students.add(student);
			
		}
		return students;
		
	}
	
	private Student toStudent(String text) {
		String[] data = text.split(",");
		int id = Integer.parseInt(data[0]);
		String name = data[1];
		Gender gender =  Gender.valueOf(data[2]);
		int grade =  Integer.parseInt(data[3]);
		Student student = new Student(id, name, gender, grade);
		return student;
		
		
		
	}
}
