package code.java.basic.interfaceDemo.Polygon;

public class Triangle implements Area ,Perimeter {
	private double a;
	private double b;
	private double c;
	
	

	public Triangle(double a, double b, double c) {
		super();
		this.a = a;
		this.b = b;
		this.c = c;
	}



	@Override
	public double getArea() {
		double p = calculatedPerimeter()/2;	
		return Math.sqrt(p*(p-a)*(p-b)*(p-c));
	}



	@Override
	public double calculatedPerimeter() {
		return a+b+c;
	}

}
