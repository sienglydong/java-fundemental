package code.java.advanced.functional.inter;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public class UnaryOperatorDemo {

	public static void main(String[] args) {
		
		UnaryOperator<String> uppercase = text -> text.toUpperCase();
		String upper = uppercase.apply("sieng");
		System.out.println(upper);
		//-------------
		UnaryOperator<Integer> power= n -> n*n;
		Integer result = power.apply(7);
		System.out.println(result);
		// sieng => 5 => 25
		Function<String, Integer> tolength = t -> t.length();
		UnaryOperator<Integer> mypower = n -> n*n;
		Integer result1 = tolength.andThen(mypower).apply("sieng");
		System.out.println(result1);
	}

}
