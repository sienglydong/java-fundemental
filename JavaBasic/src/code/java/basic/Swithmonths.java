package code.java.basic;

import java.util.Scanner;

public class Swithmonths {

	public static void main(String[] args) {
		
		System.out.println("--------------------------Input month to see the number of months -----------------------");
		System.out.print("Please choose month:");
		Scanner scanner = new Scanner(System.in);
		int option = scanner.nextInt();
		switch(option) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			System.out.print("Days of the month: 31 days");
			break;
		case 4:		
		case 6:		
		case 9:		
		case 11:		
			System.out.print("Days of the month: 30 days");
			break;
		case 2:
			
			System.out.print("Input Year:");
			int year = scanner.nextInt();
			if(year % 4 == 0) {
				System.out.print("Days of the month: 29 days");						
				
				
			}else {
				System.out.print("Days of the month: 28 days");						
				
				
			}
			
			break;
		default:
			System.out.print("Invalid Input");
			break;
		
		}
	}

}
