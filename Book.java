package library;

public class Book {
	private String title ;
	private String author ;
	private String IDnumber ;
	private String category;
	
	public Book(String title, String author, String IDnumber, String category) {
        this.title = title;
        this.author = author;
        this.IDnumber = IDnumber;
        this.category = category;
    }

    public Book(String title, String author, String IDnumber) {
    	this.title = title;
        this.author = author;
        this.IDnumber = IDnumber;

	}

	// getters & setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIDnumber() { return IDnumber; }
    public void setIsbn(String isbn) { this.IDnumber = isbn; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
