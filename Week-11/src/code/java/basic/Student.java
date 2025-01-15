package code.java.basic;

public class Student {
	private String name;
	private Gender gender; 
	private Grade grades;
	
	public static void print() {
		System.out.println("Hello World!");
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", gender=" + gender + ", grades=" + grades.getValue() + "]";
	}

	public Student(String name, Gender gender, Grade grades) {
		super();
		this.name = name;
		this.gender = gender;
		this.grades = grades;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public Grade getGrades() {
		return grades;
	}

	public void setGrades(Grade grades) {
		this.grades = grades;
	}
	
	
	

}
