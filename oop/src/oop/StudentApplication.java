package oop;

public class StudentApplication {

	public static void main(String[] args) {
		
	StudentService studentService = new StudentService();
	//Student s = studentService.createStudent();
	int NumberofStudent = 2;
	Student[] studentArray = studentService.createStudentArray(NumberofStudent);
	studentService.print(studentArray);
	//studentService.sortByname(studentArray);
	//studentService.sortByAge(studentArray);
	//System.out.println("After Sorting");
	//studentService.print(studentArray);
	System.out.println("============Oldest Student=========");
	Student OldestStudent = studentService.oldestStudent(studentArray);
	System.out.println(OldestStudent.getName());
			
	}

}
