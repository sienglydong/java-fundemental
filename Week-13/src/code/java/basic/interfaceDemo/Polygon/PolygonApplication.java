package code.java.basic.interfaceDemo.Polygon;

public class PolygonApplication {

	public static void main(String[] args) {
		Rectagle rectagle = new Rectagle(4, 5);
//		rectagle.getArea();
//		System.out.println(rectagle);
//		System.out.println(rectagle.getArea());
//		
		System.out.println(rectagle.calculatedPerimeter());
		Triangle triangle = new Triangle(3, 4, 5);
//		triangle.getArea();
//		System.out.println(triangle.getArea());
		System.out.println(triangle.calculatedPerimeter());
		
		Polygon.display();
	}

}
