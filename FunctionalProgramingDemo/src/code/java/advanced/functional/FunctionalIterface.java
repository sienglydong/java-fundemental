package code.java.advanced.functional;

@FunctionalInterface
public interface FunctionalIterface {
	void getArea(); // we can noticed that functionalInterface only have 1 abstract method (SAM)
	default void show() {
		
	}

}
