package code.java.basic.map.enumset;

import java.util.EnumSet;

public class EnumsetDemo {

	public static void main(String[] args) {
		
		//System.out.println(Size.getAll());
		EnumSet<Size> size1 = EnumSet.allOf(Size.class);
		//System.out.println(size1);
		
		EnumSet<Size> set3 = EnumSet.noneOf(Size.class);
		set3.add(Size.EXTREMELY);
		//System.out.println(set3);
		
		EnumSet<Size> set4 = EnumSet.range(Size.MEDIUM, Size.EXTREMELY);
		//System.out.println(set4); //it will return value between medium and extremely
		EnumSet<Size> set5 = EnumSet.of(Size.MEDIUM, Size.EXTREMELY);
		System.out.println(set5);//what we put in there it wil return the same 
	}

}
