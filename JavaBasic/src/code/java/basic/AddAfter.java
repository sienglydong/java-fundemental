package code.java.basic;

public class AddAfter {
	
	static int[] addAfter(int index, int[] arr1, int[] arr2) {
        index++;

        int arr1Length = arr1.length;
        int arr2Length = arr2.length;
        int maxLength = arr1Length + arr2Length;
        int[] tempArr = new int[maxLength];

        int arr1Index = 0;

        for (int i = 0; i < maxLength; i++) {
            if (i == index) {
                for (int j = 0; j < arr2Length; j++) {
                    tempArr[i] = arr2[j];
                    i++;
                }
            }
            if (arr1Index < arr1Length) {
                tempArr[i] = arr1[arr1Index];
                arr1Index++;
            }
        }
        return tempArr;    
	}
	



	public static void main(String[] args) {
		
		    int[] arr1 = { 1, 2,3,4 };
	        int[] arr2 = { 6, 7, 8 };

	        int index = 2;

	        int[] newArr = addAfter(index, arr1, arr2);

	        for (int i = 0; i < newArr.length; i++) {
	            System.out.println(newArr[i]);

	        			}
	        
	}

}
