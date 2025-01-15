package code.java.basic.employee;

import java.util.Scanner;
import code.java.basic.*;

public class Utils {
	 public static int getInt(String label) {
		 String text = getString(label);
		 Scanner scanner = new Scanner(System.in);
		 return Integer.parseInt(text);	 		 
		 		 		 
	 }
	 public static double getDouble(String label) {
		 String text = getString(label);
		 Scanner scanner = new Scanner(System.in);
		 return Double.parseDouble(text);	 		 
		 		 		 
	 }
	 
	 public static String getString(String label) {
		 System.out.print(label);
		 Scanner scanner = new Scanner(System.in);
		 return scanner.next();
		 }
	 public static Gender getSex(String label) {
		 System.out.print(label);
		 Scanner scanner = new Scanner(System.in); 	 
			 
		 Gender gender= null;
		 String input= scanner.next().toUpperCase();
		 gender = Gender.valueOf(input);		 
		 
		 return gender;
			 
	 }
	 public static EmployeeType getTypeofEmployee(String label) {	
		 System.out.print(label);
		 Scanner scanner = new Scanner(System.in);
		 EmployeeType employeeType = null;	 
		
		 String input = scanner.next().toUpperCase();			 
		 employeeType = EmployeeType.valueOf(input);	 
		 
		
		 return employeeType;
			 
	 }
	 
	 
}
