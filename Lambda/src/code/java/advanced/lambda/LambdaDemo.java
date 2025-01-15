package code.java.advanced.lambda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LambdaDemo {

	public static void main(String[] args) {
		
		// match lambda to interface
		/*
		 * 1.functional interface
		 * 2.Parameter of lambda must be the same in the method interface
		 * 3.Same return type
		 */
		
	/*	Info info = () -> System.out.println("hello bart");
		info.info(); // lambda zero parameter
		
		Info2 info2 = t -> System.out.println(t);
		info2.show("Sieng"); // lambda one parameter
		
		
		List<String> names = new ArrayList<>();
		names.add("Cyong");
		names.add("Sieng");
		names.add("Hanxin");
		Collections.sort(names, (o1,o2)-> o1.compareTo(o2)); // lambda multiple parameters
		System.out.println(names); */
		
		
		Info info = (a,b)-> a*b*10;
		int info2 = info.info(4, 5);
		System.out.println(info2);
		
		
		
		
		
		

	}

}
