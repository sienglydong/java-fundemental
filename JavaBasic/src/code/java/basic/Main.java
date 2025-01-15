package code.java.basic;

	import java.util.Scanner;

	public class Main {
	    private static int avaliableIndex = 0;
	    private static int[] array = new int[100];

	    private static int search(int target) {
	        for (int i = 0; i < avaliableIndex; i++) {
	            if (array[i] == target) {
	                return i;
	            }
	        }
	        return -1;
	    }

	    private static boolean arrayIsFull() {
	        return avaliableIndex == array.length;
	    }

	    private static void Add(int value) {
	        System.out.println("-------------------");
	        if (arrayIsFull()) {
	            System.out.println("array is full");
	        } else {
	            if (avaliableIndex == 0 && value == 0) {
	                System.out.println("success: added value " + value + " -> [" + avaliableIndex + "]");
	                avaliableIndex++;
	                return;
	            }

	            if (search(value) != -1) {
	                System.out.println("error: value " + value + " already existed");
	            } else {
	                array[avaliableIndex] = value;
	                System.out.println("success: added value " + value + " -> [" + avaliableIndex + "]");
	                avaliableIndex++;
	            }
	        }
	    }

	    private static void insert(int index, int value) {
	        System.out.println("-------------------");
	        if (arrayIsFull()) {
	            System.out.println("array is full");
	            return;
	        }

	        if (index > avaliableIndex) {
	            System.out.println("error: index " + index + " is not avaliable");
	            return;
	        }

	        if (search(value) != -1) {
	            System.out.println("error: value " + value + " already existed");
	            return;
	        }

	        int[] newArray = new int[array.length];
	        newArray[index] = value;
	        System.out.println("success: inserted value " + value + " -> [" + index + "]");

	        for (int i = 0; i < index; i++) {
	            newArray[i] = array[i];
	        }
	        for (int i = index + 1; i < array.length; i++) {
	            newArray[i] = array[i - 1];
	        }

	        avaliableIndex++;
	        array = newArray;
	    }

	    private static void deleteByValue(int value) {
	        System.out.println("-------------------");

	        int targetIndex = search(value);
	        if (targetIndex == -1) {
	            System.out.println("error: value " + value + " not existed");
	            return;
	        }

	        System.out.println("success: deleted value " + value + " from [" + targetIndex + "]");
	        for (int i = targetIndex; i < avaliableIndex; i++) {
	            array[i] = array[i + 1];
	        }
	        array[avaliableIndex] = 0;
	        avaliableIndex--;
	    }

	    private static void updateByValue(int targetValue, int neWvalue) {
	        System.out.println("-------------------");

	        boolean isExistedNewValue = search(neWvalue) != -1;
	        if (isExistedNewValue) {
	            System.out.println("error: new value " + neWvalue + " already existed");
	            return;
	        }

	        int targetIndex = search(targetValue);
	        if (targetIndex == -1) {
	            System.out.println("error: target value " + targetValue + " is not found");
	            return;
	        }

	        array[targetIndex] = neWvalue;
	        System.out.println("success: update value from " + targetValue + " to " + neWvalue);
	    }

	    private static void updateByIndex(int index, int value) {
	        System.out.println("-------------------");
	        if (index > avaliableIndex) {
	            System.out.println("error: index " + index + " is not avaliable");
	            return;
	        }

	        int isExistedValue = search(value);
	        if (isExistedValue != -1) {
	            System.out.println("error: value " + value + " already existed");
	            return;
	        }

	        System.out.println("success: set [" + index + "] to value " + value);
	        array[index] = value;
	    }

	    private static void Display() {
	        System.out.println();
	        System.out.println("------- Display --------");
	        System.out.println("index\tvalue");
	        System.out.println("---------------");
	        for (int i = 0; i < avaliableIndex; i++) {
	            System.out.print(i + "\t");
	            System.out.println(array[i]);
	        }
	    }

	    private static void displayMenu() {
	        System.out.println("------------------------");
	        System.out.println("1. Add");
	        if (avaliableIndex > 0) {
	            System.out.println("2. Insert");
	            System.out.println("3. Delete");
	            System.out.println("4. Update");
	            System.out.println("5. Search");
	            System.out.println("6. Sort");
	            System.out.println("7. Display");
	        }
	    }

	    private static int intInput(Scanner sc, String property) {
	        System.out.println("----------------");
	        System.out.print(property + ": ");
	        int value = sc.nextInt();
	        sc.nextLine();
	        return value;
	    }

	    /*
	     * reference: https://www.geeksforgeeks.org/bubble-sort-algorithm/
	     */
	    private static void sort(String option) {
	        for (int i = 0; i < avaliableIndex; i++) {
	            for (int j = 0; j < avaliableIndex; j++) {
	                if (i != j) {
	                    boolean condition;
	                    switch (option) {
	                        case "asc":
	                            condition = array[i] < array[j];
	                            break;
	                        case "desc":
	                            condition = array[i] > array[j];
	                            break;
	                        default:
	                            condition = false;
	                            break;
	                    }

	                    if (condition) {
	                        int value = array[i];
	                        array[i] = array[j];
	                        array[j] = value;
	                    }
	                }
	            }
	        }

	        System.out.println("------------------------");
	        System.out.println("sorted array");
	    }

	    public static void main(String[] arg) {
	        Scanner sc = new Scanner(System.in);

	        while (true) {
	            displayMenu();

	            int option = intInput(sc, "Choose");
	            if (avaliableIndex == 0 && option != 1) {
	                continue;
	            }

	            int index, value;

	            switch (option) {
	                case 1:
	                    value = intInput(sc, "Add value");
	                    Add(value);
	                    break;
	                case 2:
	                    index = intInput(sc, "Enter index to insert");
	                    value = intInput(sc, "Enter value");
	                    insert(index, value);
	                    break;
	                case 3:
	                    value = intInput(sc, "Enter value to delete");
	                    deleteByValue(value);
	                    break;
	                case 4:
	                    int targetValue = intInput(sc, "Enter target value to update");
	                    int neWvalue = intInput(sc, "Enter new value");
	                    updateByValue(targetValue, neWvalue);
	                    break;
	                case 5:
	                    value = intInput(sc, "Enter target value");
	                    int targetIndex = search(value);
	                    System.out.println("----------------");
	                    if (targetIndex == -1) {
	                        System.out.println("error: not found");
	                    } else {
	                        System.out.println("success: found");
	                    }
	                    break;
	                case 6:
	                    System.out.println("a. ASC");
	                    System.out.println("b. DESC");

	                    System.out.print("Enter sorting option: ");
	                    String opt = sc.next();
	                    if (opt.equals("a")) {
	                        sort("asc");
	                    } else if (opt.equals("b")) {
	                        sort("desc");
	                    }
	                    break;
	                case 7:
	                    Display();
	                    break;
	                default:
	                    break;
	            }
	        }
	    }
	}


	


