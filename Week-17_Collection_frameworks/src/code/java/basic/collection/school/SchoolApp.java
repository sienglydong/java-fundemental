package code.java.basic.collection.school;

public class SchoolApp {

	public static void main(String[] args) {
		School school = new School();
		school.setName("Java Developer School");
		//register student
		Student s1 = new Student(1, "Sieng", Gender.M);
		Student s2 = new Student(2, "Sweetheart", Gender.M);
		Student s3 = new Student(3, "Saaa", Gender.F);
		
		school.registerStudent(s1);
		school.registerStudent(s2);
		school.registerStudent(s3);
		//display student
		school.displayStudents();
		//remove student 
		school.removeStudent(2);
		System.out.println("====after remove======");
		school.displayStudents();
		
		// sort by name
		school.sortByName();
		
		//find by name
		/*System.out.println("============Search by Name===========");
		Student foundStudent = school.findByName("Sieng1");
		if(foundStudent != null) {
			System.out.println(foundStudent);
		}else {
			System.out.println("Name not found!");
		}*/
		
		// update student by id
		System.out.println("=======after update============");
		Student student = new Student("tongtong",Gender.M);
		school.updateStudent(3, student);
		school.displayStudents();
		
	}

}
