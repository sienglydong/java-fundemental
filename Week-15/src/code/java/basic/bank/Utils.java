package code.java.basic.bank;

import java.util.Scanner;

public class Utils {
	public static String getString(String label)
	{
		System.out.print(label);
		Scanner scanner = new Scanner(System.in);
		return scanner.next();
		
	}
	public static double getDouble(String label)
	{
		String text = getString(label);
		Scanner scanner = new Scanner(System.in);
		return Double.parseDouble(text);
	}
	public static int getInt(String label)
	{
		String text = getString(label);
		Scanner scanner = new Scanner(System.in);
		return Integer.parseInt(text);
	}
}
