package code.java.basic;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Please Input Number:");
		double num1 = scanner.nextDouble();
		double result = num1%2;
		
		
		if (result == 0) {
			System.out.println("Even Number!");
		}else {
			System.out.println("Odd Number");
		}
	}
}
