package code.java.basic;

import java.util.Scanner;

public class SumTwoNumber {
	public static void main(String[] args) {			
	
	
		Scanner scanner = new Scanner(System.in);
		System.out.print("Input Number1:");
		double num1 = scanner.nextDouble();
		System.out.print("Input Number2:");
		double num2 = scanner.nextDouble();
		double total= num1+num2;
		System.out.println("Total:" + total);
		
	}
}
