package code.java.basic;

import java.util.Arrays;

public class BookApplication {

	public static void main(String[] args) {
		int NumberofBook = 2;
		BookService bookService = new BookService();
		Book[] books = bookService.createBooks(NumberofBook);
		System.out.println("====================");
		bookService.print(books);
		System.out.println("====================");
		Arrays.sort(books);
		//bookService.print(books);
		double totalAmount = bookService.totalAmount(books);
		System.out.println("Total Amount:"+totalAmount);
	}

}
