package code.java.basic;

public class StaticKeywordDemo {

	public static void main(String[] args) {
		 
		Student s1 = new Student("Sieng",Gender.MALE, Grade.ONE);
		Student s2 = new Student("Saa",Gender.FEMALE, Grade.THREE);
		
		System.out.println(s1);
		System.out.println(s2);
		Student.print();
	}

}
