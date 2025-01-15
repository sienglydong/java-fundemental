package code.java.basic;

public class Homework {
	
	public static void main(String[] args) {
		int u1 = 1;
		int u2 = 3;
		int un = 7;
		double d = u2 - u1;
		double cardinal = un/d -u1 + 1;		
		
		double cardinal2;
		if(cardinal % 2 == 0) {
			
			 cardinal2 = cardinal;
		}else {
			cardinal2 = Math.ceil(cardinal);
		}
		
		int Intvalue = (int)cardinal2;
		
		int sum = Intvalue * (un+u1)/2;		
		System.out.print("Result:"+ sum);		
		
		
	}
	

}
