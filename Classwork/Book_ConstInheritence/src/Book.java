
public class Book {

	private int isbn;
	private String title;
	private double price;

	public Book() {
		System.out.println("I am inside Book constructor");
	}
	public Book(double price) {
		this.price = price;
		System.out.println("I am in the parameterized constructor of a book");
	}

	public void setISBN(int isbn) {
		this.isbn = isbn;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void setTitle(String title) {
		this.title = title;
	}

	public String getTitle() {
		return title;
	}
	public int getISBN() {
		return isbn;
	}
	public double getPrice() {
		return price;
	}

	public void print() {
		System.out.println("I am printing the book");
	}

	public void displayInfo() {
		System.out.println("Book Title: " + title);
		System.out.println("ISBN of book: " + isbn);
		System.out.println("Price of book: " + price);
	}

	private void readBook() {
		System.out.println("Reading a Book");
	}
}
