
public class Book {

	private int isbn;
	private String title;
	private double price;
	private Author author;

	public Book() {
		price = 15.99;
	}

	public Book(String title, double price, Author author) {
		this.title = title;
		this.price = price;
		this.author = author;
	}

	public Book(String title, double price, int isbn, Author author) {
		this(title, price, author);
		this.isbn = isbn;
	}

	// Shallow copy constructor
	public Book(Book book) {
		this(book.title, book.price, book.isbn, book.author);
	}

	// Deep copy constructor
	public Book(Book book, boolean deepCopy) {
		this(book.title, book.price, book.isbn,
				deepCopy && (book.author != null) ? new Author(book.author) : book.author);
	}

	public void setISBN(int isbn) {
		this.isbn = isbn;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void setAuthor(Author author) {
		this.author = author;
	}

	public int getISBN() {
		return isbn;
	}
	public String getTitle() {
		return title;
	}
	public double getPrice() {
		return price;
	}
	public Author getAuthor() {
		return author;
	}



	@Override
	public String toString() {
		return "Book [Title: " + title + ", ISBN: " + isbn + ", Price: " + price + ", Author: " + author + "]";
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if ((obj == null) || (getClass() != obj.getClass())) {
			return false;
		}

		Book other = (Book) obj;

		return (isbn == other.isbn) && (Double.compare(price, other.price) == 0)
				&& java.util.Objects.equals(title, other.title) && java.util.Objects.equals(author, other.author);
	}
}
