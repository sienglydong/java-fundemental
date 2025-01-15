package code.java.basic;

public class SumNumberwithDowhile {

	public static void main(String[] args) {
		
		int sum = 0;
		int i =2;
		do {
			if(i%5 != 0) {
				sum+=i;
				
				
			}
			i++;
			
		}while(i<=20);
		System.out.println("Total:"+sum);
		
		
	}

}
