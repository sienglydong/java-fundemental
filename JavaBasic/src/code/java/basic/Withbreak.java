package code.java.basic;

public class Withbreak {

	public static void main(String[] args) {
		int sum = 0;
		int i = 2;
		while(true) {
			if(i%5 != 0) {
				sum+=i;
				
			}
			i++;
			if(i>20) {
				break;
				
			}
			
		}
		System.out.println("Total:"+sum);
	}

}
