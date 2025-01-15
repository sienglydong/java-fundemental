package code.java.basic.inheritance;

public class Student extends Person{

	private int grades;
	
	public Student() {
		super("Saa", "Female", 19);
		this.grades = 12;
	}
	
	
	@Override
	public String toString() {
		return "Student [grades=" + grades + ", name=" + name + ", gender=" + gender + ", age=" + age + "]";
	}


	public void setGrade(int grades) {
		this.grades= grades;
	}
	public int getGrade() {
		return grades;
	}
}
