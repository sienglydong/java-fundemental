package code.java.basic;

public class DisplayEvenforloop {

	public static void main(String[] args) {
		int total =0;
		
		for(int i = 0 ; i<10 ; i++) {
			/*if(i%2 == 0) {
				System.out.println("Even Number:"+i);
				break;
			}*/
			total += 2*i -1;		
			
		}
		System.out.println(total);
		
	}

}
