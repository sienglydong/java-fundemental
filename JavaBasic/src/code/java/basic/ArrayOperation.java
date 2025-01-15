package code.java.basic;

import java.util.Arrays;

public class ArrayOperation {

	public static void main(String[] args) {
		
		//addElementLastIndex();
		//addElementAtSpecificIndex();
		//updateElementbyIndex();
		//updateManyElement();
		//removeElementByIndex();
		//removeManyElementByValue();
		deleteFirstElementByValue();
		//Homework();		
		
	}

	public static void addElementLastIndex() {
		int[]a = {20,30,40,50};
		int valueToAdd =60;
		int[]b = new int [a.length+1];
		for(int i=0; i<a.length; i++) 
		{
			b[i]=a[i];
			
		}
		b[b.length-1]= valueToAdd;
		a=b;
		System.out.println(Arrays.toString(a));
		
	}


	public static void addElementAtSpecificIndex() {
	int[]a = {20,30,40,50};
	int valueToAdd =60;
	int indexToAdd = 1;
	int []b = new int[a.length+1];
	
	for(int i=0; i<indexToAdd;i++) {
		b[i]=a[i];
		
		
	}
	b[indexToAdd]=valueToAdd;
	for(int i = indexToAdd+1; i<b.length ; i++) {
		b[i]= a[i-1];
		
	}
	a=b;
	System.out.println(Arrays.toString(a));

}

	public static void updateElementbyIndex() {
		int[]a= {20,30,40,50};
		int valueToUpdate = 60;
		int indexTOUpdate = 2;
		a[indexTOUpdate]= valueToUpdate;
		System.out.println(Arrays.toString(a));
	}

	public static void updateManyElement() {
		int[]a = {10,20,30,60,70};
		int valueToUpdate = 20;
		for(int i=0; i<a.length; i++) {
			if(a[i]>=60) {
				a[i]+=valueToUpdate;
				
			}
			
		}
		System.out.println(Arrays.toString(a));
	}

	public static void removeElementByIndex() {
		
		int[] a = {20,30,40,50,60};
		int indexToDelete = 2;
		int []b = new int[a.length-1];
		for(int i=0; i<indexToDelete; i++) {
			b[i]=a[i];
			
		}
		for(int i = indexToDelete ; i<b.length; i++) {
			b[i]=a[i+1];
			
		}
		a=b;
		
		System.out.println(Arrays.toString(a));
		
		
	}

	public static void removeManyElementByValue() {
		int[]a= {20,30,50,60,50,70,50,90,50,60,50};
		int valueToDelete =50;
		int count=0;
		
		for(int i=0 ; i<a.length; i++) {
			if(a[i] == valueToDelete) {
				count++;
				
			}
			
		}
		int index =0;
		int[]b = new int [a.length-count];
		for(int i=0; i<a.length; i++) {
			if(a[i]!=valueToDelete) {
				
				b[index]= a[i];
				index++;
			}
			
			
		}
		System.out.println(Arrays.toString(a));		
		
		System.out.println(Arrays.toString(b));
		
		
		
	}

	public static void deleteFirstElementByValue() {
		int[]a = {40,25,30,35,25,45,50,55,60,40};
		int[]b = new int [a.length-1];
		int valueTodelete = 40;
		int indexofValue = 0;	
		
		for(int i= 0; i<a.length ; i++) {
			if(a[i]==valueTodelete) {
				indexofValue =i;
				break;				
			}
										
		}
		for(int i =0 ; i < indexofValue; i++) {
			b[i]= a[i];
			
		}
		for(int i = indexofValue ; i < b.length ; i++) {
			b[i]= a[i+1];
			
		}
		a=b;
		
		System.out.println(Arrays.toString(a));
		
		
		 
		
		
		
		
	}
	
	public static void Homework() {
		
		int[]a= {35,45,23,14,56,34};
		int indexToAdd =2;
		int[]elementToAdd = {100,200,300,45,60};
		
		int[]b = new int [a.length + elementToAdd.length];
		
		int i=0;	
				
		
		for(; i<indexToAdd ;i++) {
			b[i]=a[i];			
			
		}
	
		for(int j = 0; j<elementToAdd.length; j++) {
			b[i++]= elementToAdd[j];			
			
		}
		
		for(; i <b.length; i++) {
			
			b[i]= a[i-elementToAdd.length]; 
		
		}
		System.out.println(Arrays.toString(b));
		
		
	}
			
}