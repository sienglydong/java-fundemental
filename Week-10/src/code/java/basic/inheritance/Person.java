package code.java.basic.inheritance;

public class Person {
	
	protected String name;
	protected String gender;
	protected int age;
	final int HOUR=50;
	
	
	
	public Person(String name, String gender, int age) {
	
		this.name = name;
		this.gender = gender;
		this.age = age;
	}
	@Override
	public String toString() {
		return "Person [name=" + name + ", gender=" + gender + ", age=" + age + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}	
	public void setGender(String gender) {
		this.gender = gender;
		
	}	
	public String getGender() {
		return gender;
	}
	public void setAge(int age) {
		this.age = age;
		
	}
	public int getAge() {
		return age;
	}
	
	

	
	

}
