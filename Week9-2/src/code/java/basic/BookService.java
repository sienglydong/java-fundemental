package code.java.basic;


public class BookService {
	
	public double totalAmount(Book[] books) {
		double total = 0;
		for(Book book : books) {
			total+=book.getPrice();					
		}
		return total;
	}
	
	public Book createBook() {
		
		String title = Utils.getString("Please Input title:");
		String author = Utils.getString("Please Input author");
		double price = Utils.getDouble("Please Input Price:");
		
		Book book = new Book(title, author,price);
						
		return book;
	}
	
	public Book[] createBooks (int n) {
		
		Book[] books = new Book[n];
		for(int i =0 ; i < n ; i++) {
			System.out.println("----------------------------------");
			books[i]= createBook();			
		}
				
		return books;
	}
	public void print(Book[] books) {
		for ( Book book : books) {
			System.out.println(book.toString());
		}
		
	}
	
	
	
	

}
