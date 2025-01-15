package code.java.basic;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayDemo {

	public static void main(String[] args) {
		//findAverage();
		//findMaxnumber();
		//checkNumberExitornot();
		//createArrayFromKeyboard();
		//generateSequence1();
		generateSequence2();
	}
	
	
	public static void findAverage() {
		int[]a = {20,30,43,50,60};
		int total = 0;
		int numberOfelement = a.length;
		
		for(int i = 0; i < a.length ; i++) {
			total+= a[i];			
		}
		double avg = (double)total/numberOfelement;
		System.out.println("Average:"+avg);
		
		
	}

	public static void findMaxnumber() {
		int[]a = {200,30,43,50,60,90};
		
		int max = a[0];
		for(int i=1; i<a.length; i++) {
			
			if(max < a[i]) {
				max = a[i];
				
			}
		}
		System.out.println("MaxNumber:"+max);
		
	}

	public static void checkNumberExitornot(){
		int[]a = {20,30,43,50,60};
		int findNumber = 43;
		int index = -1;
		for(int i =0 ; i<a.length; i++) {
			if(a[i] == findNumber) {
				index = i;
				
			}
			
		}
		if(index >= 0) {
			System.out.println("Number Exit");
			
		}else {
			System.out.println("Number does not Exit");
		}
		
	}

	public static void createArrayFromKeyboard() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Please input N:");
		int n = scanner.nextInt();
		int[]a = new int[n];		
		for(int i = 0; i<n ; i++) {
			System.out.print("Number"+(i+1)+":");
			a[i]= scanner.nextInt();
			
		}
		System.out.println("New Array That Create from Keyboard:"+Arrays.toString(a));
	}

	public static void generateSequence1()
	{
		//output:5,9,13,17 as array		
		
		int[]a = new int [5];
		for(int i =0 ; i<a.length; i++ ) {
			a[i] = 4*i + 5;
			
		}
		System.out.println("Generate Sequence:"+Arrays.toString(a));
		
	}
	
	public static void generateSequence2() {
		//output:2,4,6,8 as array		
		
				int[]a = new int [5];
				for(int i =0 ; i<a.length; i++ ) {
					a[i] = 2*i + 2;
					
				}
				System.out.println("Generate Sequence:"+Arrays.toString(a));
				
	}
}
