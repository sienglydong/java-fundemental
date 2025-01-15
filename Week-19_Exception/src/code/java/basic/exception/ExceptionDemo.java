package code.java.basic.exception;

public class ExceptionDemo {

	public static void main(String[] args) {
		
		//unchecked exception

		System.out.println("First Line");
		int a = 0 ; 
		int b = 5 ;
		try {
			int result = b/a;
			System.out.println("Result"+result);
			
			// we can use try without catch but catch cannot use without try
			//we also can use try with finally
			
		}catch(ArithmeticException  e) {
			System.out.println("There is ArithmeticException occured");
			//System.out.println(e.getMessage());
			e.printStackTrace();
			//return;
			//System.exit(0);
		}finally {
			System.out.println("end of result");
			// finally block will always excecute although use return keyword
			// case that finally block dont excecute are use system.exit(0) in the catch block 
			// have exception in the finally block
		}
		System.out.println("Second line");
		
	}

}
