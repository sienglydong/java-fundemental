package code.java.basic;

import java.util.Arrays;

public class ArraySortingDemo {

	public static void main(String[] args) {
		
		int[]a = {13,55,66,34,77,25};
		for(int i = 0; i<a.length; i++) {
			for(int j= i+1; j<a.length; j++) {
				if(a[i]<a[j]) {
					//sorting from bigger to smaller7
					int temp = a[i];
					a[i]=a[j];
					a[j]= temp;
					
				}
				
			}
			
		}
		System.out.println(Arrays.toString(a));
	}

}
