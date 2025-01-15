package Demo;

public class Student {
	
	private String name;
	private int age;
	
	
	public Student() {
		this("Sieng",20);
	}
	
	public Student(String n ) {
		this(n,15);		
		
	}
	public Student(String n , int a) {
		name = n;
		age = a;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + "]";
	}
	
	

}
