package code.java.basic.exception;

import java.io.FileNotFoundException;

public class ThrowDemo {

	public static void main(String[] args) throws FileNotFoundException // we also can use EXCEPTION 
	{
		// Raise exception 
		int age = 17 ; 
		if (age<18)  {
			//throw new RuntimeException("age under 18 cannot vote");
			throw new FileNotFoundException(); // if we want to throw checked exception
			
		}
		System.out.println("Can vote");

	}

}
