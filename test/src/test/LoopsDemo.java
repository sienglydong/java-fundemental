package test;

public class LoopsDemo {

	public static void main(String[] args) {
		
		//In the example below, the code in the loop will run, over and over again, as long as a variable (i) is less than 5:
			
			int i = 0;
			while (i < 5) {
			  System.out.println(i);
			  i++;//Do not forget to increase the variable used in the condition, otherwise the loop will never end!
			}
			
	   //The example below uses a do/while loop. The loop will always be executed at least once, even if the condition is false, because the code block is executed before the condition is tested:

				
			int j = 0;
			do {
			  System.out.println(j);
			  j++;//Do not forget to increase the variable used in the condition, otherwise the loop will never end!
			}
			while (j < 5);
			
			
		//The example below will print the numbers 0 to 4:

			
			for (int k = 0; k < 5; k++) {
			  System.out.println(k);
			}


				


		
	}

}
