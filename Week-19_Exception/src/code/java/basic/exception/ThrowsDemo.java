package code.java.basic.exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ThrowsDemo {

	public static void main(String[] args) throws FileNotFoundException{
		//readFile();
//		try {
//			readFile1();
//		} catch (FileNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		readFile1();
		
	}

	public static void readFile(){
File file = new File("D:\\test\\person.txt");
		
		try{
			Scanner scanner = new Scanner(file);
			while(scanner.hasNext()) {
				System.out.println(scanner.nextLine());				
			}
			
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}

	}
	public static void readFile1() throws FileNotFoundException{
		File file = new File("D:\\test\\person1.txt");			
				
		Scanner scanner = new Scanner(file);
		while(scanner.hasNext()) {
		System.out.println(scanner.nextLine());				
	  }
	}
}
