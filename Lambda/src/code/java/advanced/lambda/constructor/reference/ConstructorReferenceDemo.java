package code.java.advanced.lambda.constructor.reference;

public class ConstructorReferenceDemo {

	public static void main(String[] args) {
		
		//StudentService studentService = (n,a) -> new Student (n,a);
		// we can use this also
		StudentService studentService = Student::new;		
		Student st1 = studentService.createStudent("sieng", 20);
		System.out.println(st1.getName());
 
	}

}
