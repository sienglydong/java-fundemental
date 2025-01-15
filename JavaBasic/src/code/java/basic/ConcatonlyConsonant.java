package code.java.basic;

import java.util.Scanner;

public class ConcatonlyConsonant {
	public static void main(String[] args) {
		
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Please input N:");
		int n = scanner.nextInt();
		String text = "";
		
		for(int i = 0 ; i < n ; i++) {
			System.out.print("Word:"+(i+1)+":");
			String word = scanner.next();
			int lastIndex = word.length() -1;
			char lastLetter = word.charAt(lastIndex);
			char ch = Character.toLowerCase(lastLetter);
			
			if (Character.isAlphabetic(lastLetter)) {
				if( ch != 'a' && ch != 'u'&& ch != 'i' && ch != 'e' && ch != 'o') {
					text += word + " ";
				}
				
			}
			
		}
		System.out.println("The Full Word:"+text);
	}

}
