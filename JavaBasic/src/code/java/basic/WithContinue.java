package code.java.basic;

public class WithContinue {

	public static void main(String[] args) {
		
		int sum=0;
		for(int i =2; i<=20; i++) {
			if(i%5 == 0) {
				continue;
				
			}
			sum+=i;
			
			
			
		}
		System.out.println("Total:"+sum);
	}

}
