package Demo;

import java.util.Arrays;

public class MethodOverloading {
	
	public static void main(String[] args) {
		
		int[]a= {2,3,4};
		printNumber(a);
		
	}
	
	public static void print(double n) {
		System.out.println(n);
	}
	public static void print(String n) {
		System.out.println(n);
	}
	public static void print(int n) {
		System.out.println(n);
	}
	
	public static void printNumber(int...numbers) {
		for(int n : numbers) {
			System.out.println(n);
			
		}
	}

}
