package code.java.basic;


public class Sumwithforloop {

	public static void main(String[] args) {
		int total = 0;;
		
		for(int i =2 ; i<=20 ; i++) {
			if(i%5 != 0) {
				
				total += i;
			}			
			
		}
		System.out.println("Total:"+ total);
		
	}

}
