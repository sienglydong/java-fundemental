package code.java.advanced.functional.inter;

import java.util.function.Function;

public class FunctionDemo {

	public static void main(String[] args) {
		//normal way
//		Function<String, Integer> getLength = new Tolength();
//		Integer length = getLength.apply("sieng");
//		System.out.println(length);
		//============use Lambda
		Function<String, Integer> length1 = ( String name) -> name.length();
		System.out.println(length1.apply("Ly"));
		//============get only first character
		Function<String, Character> firstChar = text -> text.charAt(0);
		System.out.println(firstChar.apply("dong"));
		//===========power the number
		Function<Integer, Integer> power = n -> n*n;
		System.out.println(power.apply(10));
		

	}
	

}
