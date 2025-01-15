package oop;

public class Student {
	private String Name;
	private String Gender;
	private int Age;
	
	public String toString() {
		return "Name:"+Name+";Gender:"+Gender+";Age:"+Age;
	}
	
	public void setAge(int A) {
		if(A > 0) {
	this.Age = A;
		}
		
	}
	public void setName(String Name) {
		
		this.Name = Name;
		
	}
	public void setGender(String Gender) {
		this.Gender = Gender;
		
	}
	public int getAge() {
		return Age;
		
	}
	public String getName() {
		return Name;
	}
	public String getGender() {
		return Gender;
	}

}
