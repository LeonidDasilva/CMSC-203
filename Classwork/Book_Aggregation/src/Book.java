
public class Book {

	private int isbn;
	private String title;
	private double price;

	private Author author;

	public Book(){
		price = 15.99;
	}
	public Book(String title, double price, Author _author){
		this.title = title;
		this.price = price;
		author = _author;
	}
	public Book(String title, double price, int isbn, Author _author){
		this.title = title;
		this.price = price;
		this.isbn = isbn;
		author = _author;
	}
	public Book( Book book){
		this.title = book.getTitle();
		this.price = book.getPrice();
		this.isbn = book.getISBN();
		this.author = book.getAuthor();
	}

	public void setISBN(int isbn){
		this.isbn = isbn;
	}
	public void setTitle(String title){
		this.title = title;
	}
	public void setPrice(double price){
		this.price = price;
	}
	public void setAuthor(Author author) {
		this.author = author;
	}

	public Author getAuthor() {
		return author;
	}
	public int getISBN(){
		return isbn;
	}
	public String getTitle(){
		return title;
	}
	public double getPrice(){
		return price;
	}


	public void print(){
		System.out.println("I am printing the book");
	}
	public void displayInfo(){
		System.out.println("Book Title: " + title);
		System.out.println("ISBN of book: " + isbn);
		System.out.printf("Price of book: $%.2f ", price);
	}

	@Override
	public String toString(){
		return "Book " + " [Title: " + title + ", Price: " + price + ", [Author: " + author +  "]]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}

		if ((obj == null) || (this.getClass() != obj.getClass())) {
			return false;
		}

		Book other = (Book) obj;

		return (this.isbn == other.isbn) && this.title.equals(other.title) && (this.price == other.price)
				&& this.author.equals(other.author);
	}

}