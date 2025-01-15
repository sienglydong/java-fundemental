package test;

import java.util.Scanner;

public class SwitchExercise {

	public static void main(String[] args) {
		
	for(int j = 0 ; j<100 ; ) {
		Scanner scanner = new Scanner(System.in);		
		System.out.println("1.");
		System.out.println("2.");
		System.out.println("3.");
		System.out.print("Enter your Choice:");
		int choice =  scanner.nextInt() ;
		if(choice>=1 && choice<=3)	{	
		switch (choice) {
		case 1: 			
			Testing.main();
			break;
		
		case 2:
			ControlStatementLab.main();
			break;
		
		case 3 :
			Excerciseloop.main();
			break;
			
		
			
		}
		
		}else {
			for(int i = 0 ; i<100 ;i++) {
				System.out.println("Invalid! you should enter the number between 1-3");
				System.out.print("Enter your Choice:");
				int choice1 =  scanner.nextInt() ;
				if(choice1>=1 && choice1<=3)	{	
					switch (choice1) {
					case 1: 
						
						Testing.main();
						break;
					
					case 2:
						ControlStatementLab.main();
						break;
					
					case 3 :
						Excerciseloop.main();
						break;					
						
					}
					break;
					}			
				
			}
		}
		System.out.println("One More Y/N?");
		String option = scanner.next();
		option.toLowerCase();
		if(option.equals("y")) {
			j++;
		}else {break;}
		
		
	}	
	

	}

}
