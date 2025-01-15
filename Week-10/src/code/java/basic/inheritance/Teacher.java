package code.java.basic.inheritance;

public class Teacher extends Person{

	private double salary ;
	
	public Teacher() {
		super("Sieng","male",20);
		this.salary=2000;
	}
	
	@Override
	public String toString() {
		return "Teacher [salary=" + salary + ", name=" + name + ", gender=" + gender + ", age=" + age + "]";
	}
	public void setSalary(double salary) {
		this.salary = salary;
		
	}
	public double getSalary() {
		return salary;
	}
}
