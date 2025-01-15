package code.java.basic;

import java.util.Arrays;
import java.util.Scanner;

public class Function {

	public static void main(String[] args) {
		int[] arr = {10,20,30,40};
		int[] NewArr= {40,60,90};
		String[] arr1 = {"Jeep","Marcedes"};
;		//power(2,6);
		//printArray(a);
		//sumArray(a);
		//findMaxNumber(a);
		//getArray(4);
		//int total = sumArrayReturntype(arr)+sumArrayReturntype(NewArr);
		//System.out.println(total);
		printString(arr1);
		
		
	}
	
	public static String printString(String[] arr) {
		
		for(String n : arr) {
			System.out.println(n);
		}
				
		return "";		
		
	}
	
	public static int sumArrayReturntype(int[]arr) {
		int result=0;
		for(int i = 0; i < arr.length ; i++) {
			result += arr[i];
			
		}		
		return result;
	}
	public static void getArray(int n) {
		Scanner scanner = new Scanner(System.in);
		int[]a = new int[n];
		for(int i =0 ; i < a.length ; i++) {
			System.out.print("Number"+(i+1)+":");
			a[i]=scanner.nextInt();
			
		}
		printArray(a);
		
		
	}
	
	public static void findMaxNumber(int[]arr) {
		
		if(arr.length !=0 ) {
		int max = arr[0];
		for(int i = 1 ; i < arr.length ; i++) {
			if(max < arr[i]) {
				max = arr[i];				
			}
			
		}
		System.out.println("Max:"+max);
		}
	}
	
	
	public static void printArray(int[] arr) {
		for(int n : arr) {
			System.out.println(n);
			
		}
		
	}
	public static void sumArray(int[] arr) {
		int total =0;
		for(int n : arr) {
			total+= n;
						
		}
		System.out.println("Total:"+total);
		
	}

	public static void power(int n , int m) {
		int result = 1;
		for(int i=0; i<m ; i++) {
			result *= n;
			
		 }
		System.out.println("The Power:"+result);
		
		
	}
}
