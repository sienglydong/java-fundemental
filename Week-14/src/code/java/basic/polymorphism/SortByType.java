package code.java.basic.polymorphism;

import java.util.Comparator;

public class SortByType implements Comparator<Shape> {

	@Override
	public int compare(Shape o1, Shape o2) {
		return (int)(o1.getType().compareTo(o2.getType()));
	}

}
