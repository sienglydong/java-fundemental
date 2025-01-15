package code.java.basic.interfaceDemo.Polygon;

public interface Polygon extends Area, Perimeter {
	void draw();
	default void info() {
		System.out.println("It is from Polygon");
		test();
	};
	static void display() {
		System.out.println("hello");
	};
	private void test() {
		System.out.println("hi");
	}
}
