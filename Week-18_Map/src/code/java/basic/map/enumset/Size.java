package code.java.basic.map.enumset;

import java.util.EnumSet;
import java.util.Set;

public enum Size {
	SMALL,LARGE,MEDIUM,EXTREMELY;
	
	public static Set<Size> getAll (){
		return EnumSet.allOf(Size.class);// return all element in enum
		// we can return enumset cuz it is child of Set Interface;
	}

}
