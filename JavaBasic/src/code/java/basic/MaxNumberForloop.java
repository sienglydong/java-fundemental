package code.java.basic;

import java.util.Scanner;

public class MaxNumberForloop {
	public static void main(String[] args) {
		
		
	System.out.println("Show Max Number!");	
	Scanner scanner =new Scanner(System.in);
	System.out.print("Input N:");
	int n = scanner.nextInt();
	int max =0;
	for(int i = 1 ; i<=n ;i++ )
	{		
		System.out.print("Number"+i+"=");
		int number = scanner.nextInt();
		if(max < number) {
			max = number;
			
			
		}
						
	}
	System.out.println("Max Number:"+max);
	
	}

}
