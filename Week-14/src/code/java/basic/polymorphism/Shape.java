package code.java.basic.polymorphism;

public abstract class Shape /*implements Comparable<Shape> */{
	
	public abstract double getArea();
	public abstract String getType();
	
	public void display() {
		System.out.println(getType() + " , " + getArea());
	}

	/*@Override
	public int compareTo(Shape other) {
		//return (int)(other.getArea()-this.getArea()); //sort by value
		return (int)(this.getType().compareTo(other.getType())); // sort by type
	}*/
	

}
