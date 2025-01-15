package code.java.basic.polymorphism;

import java.util.Arrays;

public class PolymorphismDemo {

	public static void main(String[] args) {
		Shape[] shapes = new Shape[] {
				new Circle(4),
				new Rectangle(4, 5),
				new Triangle(3, 4, 5),
				new Circle(5),
				new Rectangle(5, 7)
				
				
		};
		
		//SortbyArea sortbyArea = new SortbyArea();
		Arrays.sort(shapes,new SortByType());
		
		
		
		for(Shape shape : shapes) {
			shape.display();
			
		}
		
		double totalArea = 0;
		for(Shape shape : shapes) {
			totalArea+=shape.getArea();
			
		}
		System.out.println("TotalArea:"+totalArea);
		
		
	}

}
