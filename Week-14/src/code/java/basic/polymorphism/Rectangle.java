package code.java.basic.polymorphism;

public class Rectangle extends Shape{
	
	private double width;
	private double height;
	

	public Rectangle(double width, double height) {
		super();
		this.width = width;
		this.height = height;
	}

	@Override
	public double getArea() {
		return width*height;
	}

	@Override
	public String getType() {
		return "Rectangle";
	}

}
