package test;

import java.util.Scanner;

public class Testing {

	public static void main() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("-------------------------------------------------------------");
		
		System.out.print("Enter Your School Name:");
		String school = scanner.nextLine();
		
		System.out.print("Enter Your Name:");
		String name = scanner.nextLine();
		
		System.out.print("Enter Your Age:");
		int  age = scanner.nextInt();
		System.out.print("Enter Your Height:");
		double 	height = scanner.nextDouble();
		System.out.print("Enter Your Your Status:");
		boolean isSingle = scanner.nextBoolean();
		System.out.print("Enter Your ReExam:");
		byte reExam = scanner.nextByte();
		System.out.print("Enter Your price:");
		double price = scanner.nextDouble();
		
		System.out.println("-------------------------------------------------------------");
		System.out.println("School\tName\t\tAge\tHeight\tSingle\tAmount");
		System.out.println(school+"\t"+name+"\t"+age+"\t"+height+"M"+"\t"+isSingle+"\t"+(reExam*price)+"$");
		System.out.println("-------------------------------------------------------------");
		
		System.out.print("Enter Your Money:");
		double money = scanner.nextDouble();
		int change$ = (int)(money - (reExam*price));
		System.out.println("Change$:"+change$);
		double changeRiels = (money - (reExam*price));
		double convertToRiels = changeRiels - change$;
		int riels = (int) Math.round(convertToRiels);
		System.out.println("ChangeRiels:"+(riels*4100)+"riels");
		
		
		
	}

}
