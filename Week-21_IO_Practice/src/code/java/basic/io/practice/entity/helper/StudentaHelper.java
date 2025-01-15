package code.java.basic.io.practice.entity.helper;

import java.util.List;
import java.util.Scanner;

import code.java.basic.io.practice.entity.Gender;
import code.java.basic.io.practice.entity.Student;

public class StudentaHelper {
	private static int count  = 0;
	private static Scanner scanner = new Scanner(System.in);
	public static Student createStudent() {	
		setCount();// get the latest numeber
		
		String name = getString("Input Name:");
		String gender = getString("Input Gender:");
		int grade = getInt("Input grade:");
		
		
		int id = ++count;
		Student student = new Student(id, name, Gender.valueOf(gender), grade);			
		
		return student;
	}
	private static String getString(String label) {
		System.out.print(label);
		return scanner.next().toUpperCase();
	}
	private static int getInt(String label) {
		
		return Integer.parseInt(getString(label));
	}
	private static void setCount() {
		List<String> data = FileHelper.readData();
		String lastData = data.get(data.size()-1);
		String[] texts = lastData.split(",");
		int lastindexofdata = Integer.parseInt(texts[0]);
		count = lastindexofdata;
	}

}
