package test;

import java.util.Scanner;

public class ArrayOperatorLab {
	private static int[] arrays = new int[100];
	private static int fullArrayLength = 0;
	 
	
	private static boolean isArrayFull() {
        return fullArrayLength == arrays.length;
    }

	public static void addElementLastIndex(int valueToAdd) {
		int[] b = new int[arrays.length + 1];
		for (int i = 0; i < arrays.length; i++) {
			b[i] = arrays[i];

		}
		b[b.length - 1] = valueToAdd;
		arrays = b;		
	}
	
	public static void addElementAtSpecificIndex(int valueToAdd, int indexToAdd) {

		int[] b = new int[arrays.length + 1];
		for (int i = 0; i < indexToAdd; i++) {
			b[i] = arrays[i];
		}
		b[indexToAdd] = valueToAdd;
		for (int i = indexToAdd + 1; i < b.length; i++) {
			b[i] = arrays[i - 1];

		}
		arrays = b;

	}

	public static void deleteElementByIndex(int indexToDelete) {

		int[] b = new int[arrays.length - 1];
		for (int i = 0; i < indexToDelete; i++) {
			b[i] = arrays[i];

		}
		for (int i = indexToDelete; i < b.length; i++) {
			b[i] = arrays[i + 1];

		}
		arrays = b;

	}

	public static void deleteManyElementByValue(int valueToDelete) {

		int count = 0;
		for (int i = 0; i < arrays.length; i++) {
			if (arrays[i] == valueToDelete) {
				count++;
			}

		}
		int index = 0;
		int[] b = new int[arrays.length - count];
		for (int i = 0; i < arrays.length; i++) {
			if (arrays[i] != valueToDelete) {
				b[index] = arrays[i];
				index++;
			}

		}
		arrays =b;

	}

	public static void deleteFirstElementByValue(int valueToDelete) {

		int[] b = new int[arrays.length - 1];
		int indexofValue = 0;
		for (int i = 0; i < arrays.length; i++) {
			if (arrays[i] == valueToDelete) {
				indexofValue = i;
				break;
			}

		}
		for (int i = 0; i < indexofValue; i++) {
			b[i] = arrays[i];

		}
		for (int i = indexofValue; i < b.length; i++) {
			b[i] = arrays[i + 1];

		}
		arrays = b;

	}

	public static void updateElementbyIndex( int indexToUpdate , int valueToUpdate) {

		arrays[indexToUpdate] = valueToUpdate;

	}

	public static void updateElementByValue(int oldValue, int newValueToUpdate) {

		for (int i = 0; i < arrays.length; i++) {
			if (arrays[i] == oldValue) {
				arrays[i] = newValueToUpdate;
			}

		}

	}

	public static void searchNumberExitornot(int numberToFind) {

		int index = -1;
		for (int i = 0; i < arrays.length; i++) {
			if (arrays[i] == numberToFind) {
				index = i;
			}

		}
		if (index >= 0) {
			System.out.println("Number Exit!");

		} else {
			System.out.println("Number does not Exit!");
		}

	}

	public static void sortASC(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;

				}

			}

		}
	}

	public static void sortDESC(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] < arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;

				}

			}

		}
	}

	public static void diplay(int[] arr) {
		for(int i = 0 ; i < arr.length ; i++) {
			
			System.out.print(arr[i]);
			
		}
		
		System.out.println();
	}	
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);		
		
		while (true) {
			System.out.println("------------------------");
			System.out.println("1. Add");
			System.out.println("2. Delete");
			System.out.println("3. Update");
			System.out.println("4. Search");
			System.out.println("5. Sort");
			System.out.println("6. Display");
			System.out.println("------------------------");
			System.out.print("Please Choose:");

			int option = scanner.nextInt();

			switch (option) {
			case 1:

				System.out.println("---------------------------------");
				System.out.println("1.Add to Last Index");
				System.out.println("2.Add to Specific Index");
				System.out.println("Please choose Add Type:");
				int at = scanner.nextInt();
				if (at == 1) {
					if(!isArrayFull()) {
					System.out.println("Enter your value to add to last index:");
					int valueToAdd = scanner.nextInt();
					ArrayOperatorLab.addElementLastIndex(valueToAdd);
					}		
					
					
				} else if (at == 2) {
					if(!isArrayFull()) {
					System.out.println("Enter your value to add to specific index:");
					int valueToAdd = scanner.nextInt();
					System.out.println("which index you want to add value to?");
					int index = scanner.nextInt();
					ArrayOperatorLab.addElementAtSpecificIndex(valueToAdd, index);
					}					

				}

				break;

			case 2:
				System.out.println("---------------------------------");
				System.out.println("1.Delete element by Index");
				System.out.println("2.Delete many element by value");
				System.out.println("3.Delete first element by value");
				System.out.println("Please choose delete Type:");
				int dt = scanner.nextInt();
				if (dt == 1) {
					System.out.println("Enter index to delete element:");
					int indexToDelete = scanner.nextInt();
					ArrayOperatorLab.deleteElementByIndex(indexToDelete);
				} else if (dt == 2) {
					System.out.println("Enter value to delete many elements:");
					int valueToDelete = scanner.nextInt();
					ArrayOperatorLab.deleteManyElementByValue(valueToDelete);

				} else if (dt == 3) {
					System.out.println("Enter value to delete first element:");
					int valueToDelete = scanner.nextInt();
					ArrayOperatorLab.deleteFirstElementByValue(valueToDelete);
				}
				break;
			case 3:

				System.out.println("---------------------------------");
				System.out.println("1.Update element by Index");
				System.out.println("2.Update element by Value");
				System.out.println("Please choose update Type:");
				int ut = scanner.nextInt();
				if (ut == 1) {
					System.out.println("Enter index to update:");
					int valueToUpdate = scanner.nextInt();
					System.out.println("Enter value u want to update to:");
					int indexToUpdate = scanner.nextInt();
					ArrayOperatorLab.updateElementbyIndex(valueToUpdate, indexToUpdate);

				} else if (ut == 2) {
					System.out.println("Enter your oldValue first:");
					int oldValue = scanner.nextInt();
					System.out.println("Enter your new Value:");
					int newValueToUpdate = scanner.nextInt();
					ArrayOperatorLab.updateElementByValue(oldValue, newValueToUpdate);
				}

				break;
			case 4:
				System.out.println("Enter Number you want to search for:");
				int numberToFind = scanner.nextInt();
				ArrayOperatorLab.searchNumberExitornot(numberToFind);
				break;
			case 5:
				System.out.println("---------------------------------");
				System.out.println("1.Sort ASC");
				System.out.println("2.Sort DESC");
				System.out.println("Please choose sort Type:");
				int st = scanner.nextInt();
				if (st == 1) {					
					ArrayOperatorLab.sortASC(arrays);

				} else if (st == 2) {
					
					ArrayOperatorLab.sortDESC(arrays);

				}				

				break;
			case 6:
				ArrayOperatorLab.diplay(arrays);
				break;
			}
			
			
		}

	}
}
