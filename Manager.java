package library;
import java.util.ArrayList;

public class Manager {
	private ArrayList<Book> books = new ArrayList<>();
	
	public void addBook(Book b) {
		books.add(b);
	}
	
	public ArrayList<Book> displayBooks(){
		return books;
	}
	
	public Book searchBook(String IDnumber) {
		for (Book b:books) {
			if (b.getIDnumber().equals(IDnumber)) {
				return b;
			}
		}
		return null;
	}
	
	public Book searchBookByTitle(String title) {
		for (Book book : books) {
			if (book.getTitle().equalsIgnoreCase(title)) {
				return book;
			}
		}
		return null;
	}
	
	public void deleteBook(Book b) {
		books.remove(b);
	}
	
	public boolean editBook(String IDnumber , String newTitle , String newAuthor ) {
		Book b = searchBook (IDnumber);
		if (b != null ) {
			b.setTitle(newTitle);
			b.setAuthor(newAuthor);
			return true;
		}
		return false ;
	}
}
