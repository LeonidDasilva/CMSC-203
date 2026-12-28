public class Book {
	private int isbn;
	private String title;
	private double price;

	private static final String publisher = "Oracle Publications";


	public Book()
	{
		price = 15.99;
	}

	public static String getPublisher()
	{
		return publisher;
	}
	public Book(String title, double price)
	{
		this.title = title;
		this.price = price;
	}
	public Book(String title, double price, int isbn)
	{
		this.title = title;
		this.price = price;
		this.isbn = isbn;
	}
	public Book( Book book)
	{
		this.title = book.getTitle();
		this.price = book.getPrice();
		this.isbn = book.getISBN();
	}

	public void setISBN(int isbn)
	{
		this.isbn = isbn;
	}
	public int getISBN()
	{
		return isbn;
	}
	public void setTitle(String title)
	{
		this.title = title;
	}
	public String getTitle()
	{

		return title;
	}
	public void setPrice(double price)
	{
		this.price = price;
	}
	public double getPrice()
	{
		return price;
	}
	public void print()
	{
		System.out.println("I am printing the book");
	}
	public void displayInfo()
	{
		System.out.println("Book Title: " + title);
		System.out.println("ISBN of book: " + isbn);
		System.out.printf("Price of book: $%.2f ", price);
	}
	@Override
	public String toString()
	{
		return "title=" + title + ", price=" + price + ", publisher=" + publisher + ",";
	}

}