package code.java.basic.AbstractDemo;

public abstract class Animal {
	protected String name;
	protected int age;
	
	public void eat() {
		System.out.println("Animal Can Eat!");
	}
	
	public abstract void makeSound();

}
