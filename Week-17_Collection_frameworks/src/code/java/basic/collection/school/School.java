package code.java.basic.collection.school;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

public class School {
	private String name;
	private ArrayList<Student> students = new ArrayList<>();
	
	public void updateStudent(int studentid, Student newStudent) {
		Student student = findById(studentid);
		if(student != null) {
			student.setName(newStudent.getName());
			student.setGender(newStudent.getGender());		
			
		}else {
			System.out.println("Student not found");
		}
		
	}
	
	
	public Student findById(int Id) {
		for(Student student : students){
			if(student.getId() == Id) {
				return student;
			}		
			
		}
		return null;
		
	}
	
	public Student findByName(String name) {
		for(Student student : students){
			if(student.getName().equals(name)) {
				return student;
			}		
			
		}
		return null;
		
	}
	
	public void sortByName() {
		Comparator<Student> comparator = new Comparator<Student>() {
			
			@Override
			public int compare(Student o1, Student o2) {
				return o1.getName().compareTo(o2.getName());
			}
		};
	}
	
	public void registerStudent(Student student) {
		
		students.add(student);	
		
	}
	
	public void displayStudents() {
		for(Student student : students) {
			System.out.println("Id:"+student.getId() +"  "+"name:"+student.getName()+"  "+"Gender:"+student.getGender());
			
		}
		
	}
	
	public void removeStudent(int studentId) {
		Iterator<Student> iterator = students.iterator();
		while(iterator.hasNext()) {
			Student student = iterator.next();
			if(student.getId() ==  studentId) {
				
				iterator.remove();
			}
			
		}
		
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public ArrayList<Student> getStudents() {
		return students;
	}
	public void setStudents(ArrayList<Student> students) {
		this.students = students;
	}
	
	

}
