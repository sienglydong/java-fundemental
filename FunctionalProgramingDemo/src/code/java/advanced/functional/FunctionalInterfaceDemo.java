package code.java.advanced.functional;

import code.java.advanced.impl.AddFive;
import code.java.advanced.impl.AddNumber;
import code.java.advanced.impl.AddfiveImpl;

public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		AddFive addfive = new AddfiveImpl();
		int result = addfive.add(50);
		System.out.println(result);
		
		AddNumber addNumber = new AddNumber() {
			
			@Override
			public int add(int num) {
				return num + 100;
			}
		};
		int result2 = addNumber.add(25);
		System.out.println(result2);
		
		//==================
		AddNumber addNumberlambda = (int l) -> l+300;
		System.out.println(addNumberlambda.add(30));
	}

}
