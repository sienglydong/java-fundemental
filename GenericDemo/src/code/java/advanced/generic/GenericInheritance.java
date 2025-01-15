package code.java.advanced.generic;

public class GenericInheritance {

	public static void main(String[] args) {
		String str = "dara";
		Object obj  = "ly";
		obj = str;
		
		
		Sieng<String> strG = new Sieng<>();
		Sieng<Object> objG = new Sieng<>();
		//objG = strG;//cannot
		//obj = strG;//can
		
		Ly<Object> sub1= new Ly<>();
		objG = sub1;
		
		Yang<String , Integer> sub2 = new Yang<>();
		strG =  sub2;
		
		
	}
	
	static class Sieng<T>{
		
	}
	
	static class Ly<T> extends Sieng<T>{
		
	}
	static class Yang<T,E> extends Sieng<T>{
		
	}
}
