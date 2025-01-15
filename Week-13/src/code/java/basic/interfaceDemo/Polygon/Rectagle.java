package code.java.basic.interfaceDemo.Polygon;

public class Rectagle extends Triangle implements Polygon{
	private double width;
	private double height;
	
	
	@Override
	public String toString() {
		return "Rectagle [width=" + width + ", height=" + height + ",Area="+getArea()+"]";
	}


	public double getWidth() {
		return width;
	}


	public void setWidth(double width) {
		this.width = width;
	}


	public double getHeight() {
		return height;
	}


	public void setHeight(double height) {
		this.height = height;
	}


	public Rectagle(double width, double height) {
		super(2.2,3.3,4.4);
		this.width = width;
		this.height = height;
	}


	public double getArea() {
		return width*height;
	}


	@Override
	public double calculatedPerimeter() {
		return (width+height)*2;
	}


	@Override
	public void draw() {
		System.out.println("Draw Rectangle");
	}

}
