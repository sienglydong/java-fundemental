package code.java.advanced.functional.inter;

import java.util.function.Predicate;

public class PredicateDemo {

	public static void main(String[] args) {
		Predicate<String> containS = text -> text.contains("S");
		boolean hasS = containS.test("Sieng");
		System.out.println(hasS);
	}

}
