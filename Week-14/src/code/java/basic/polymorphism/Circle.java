package code.java.basic.polymorphism;

public class Circle extends Shape{
	
	private double r;	
	
	

	public Circle(double r) {
		super();
		this.r = r;
	}



	@Override
	public double getArea() {
		return Math.PI * r*r ;
	}

	@Override
	public String getType() {
		return "Circle";
	}

}
