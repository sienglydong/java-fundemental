package code.java.basic.exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CheckedException {

	public static void main(String[] args) {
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

}
