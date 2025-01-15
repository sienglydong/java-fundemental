package code.java.basic.io.practice.entity;

public class Student {
	private int Id;
	private String name;
	private Gender gender;
	private int grade;
	
	
	
	public Student(int id, String name, Gender gender, int grade) {
		super();
		Id = id;
		this.name = name;
		this.gender = gender;
		this.grade = grade;
	}
	
	public String info() {
		return "Id="+Id +"  "+"name="+name + "  "+ "Gender="+gender +"  "+"Grade="+grade;
	}
	public String toData () {
		String data = Id + "," + name +"," +gender+","+grade;
		return data;
	}
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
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
	public int getGrade() {
		return grade;
	}
	public void setGrade(int grade) {
		this.grade = grade;
	}
	
	
	

}
