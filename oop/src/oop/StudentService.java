package oop;

import java.util.Scanner;

public class StudentService {
	
	
	
	
	public Student oldestStudent(Student[] students) {
		Student maxAgeofStudent = students[0];
		for(int i =1 ; i < students.length ; i++) {
			if(maxAgeofStudent.getAge()< students[i].getAge()) {
				maxAgeofStudent = students[i];
				
			}
			
		}
		return maxAgeofStudent;
	}

	public void sortByname(Student[] students) {
		for(int i = 0 ; i < students.length ; i++) {
			for(int j = i+1 ; j< students.length ; j++) {
				if(students[i].getName().compareTo(students[j].getName())>0) {
					Student temp = students[i];
					students[i]= students[j];
					students[j]= temp;					
										
				}
				
			}
			
		}
		
	}
	public void sortByAge(Student[] students) {
		for(int i = 0 ; i < students.length ; i++) {
			for(int j = i+1 ; j< students.length ; j++) {
				if(students[i].getAge()>students[j].getAge()) {
					Student temp = students[i];
					students[i]= students[j];
					students[j]= temp;					
										
				}
				
			}
			
		}
		
	}
	
	public void print(Student[] students) {
		for(Student st : students) {
			System.out.println(st.toString());
		}
		
	}
	public Student createStudent() {
		
		Scanner scanner = new Scanner(System.in);
		Student st = new Student();
		
		System.out.print("Enter Name:");
		st.setName(scanner.next());
		
		System.out.print("Enter Gender:");
		st.setGender(scanner.next());

		System.out.print("Enter Age:");
		st.setAge(scanner.nextInt());	
						
		return st;
	}
	
	public Student[] createStudentArray(int n) {
		Student[] students = new Student[n];
		
		for(int i =0 ; i < n ; i++) {
			System.out.println("Student"+(i+1));
			students[i]= createStudent();
			
		}
		
		return students;
	}

}
