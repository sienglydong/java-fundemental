package code.java.advanced.functional.inter;

import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public class BifunctionDemo {

	public static void main(String[] args) {

		BiFunction<String, Integer, Integer> getlengthAndPower = (text, power) -> (int) Math.pow(text.length(), power);
		UnaryOperator<Integer> pow = n -> (int) Math.pow(n, n);
		Integer result = getlengthAndPower.andThen(pow).apply("Sieng", 2);
		System.out.println(result);

	}

}
