/**
 * This class creates a book object
 * 
 * @author Leonid Dasilva
 * @version 26
 */
public class Book {

	private int isbn;
	private String title;
	private double price;
	
	
	/**
	 *  The toString method returns all formatted data
	 */
	@Override
	public String toString() {
		
		return "Title: " + title + ", ISBN:" + isbn + ", Price: $" + price;
	}
	
	/**
	 * This constructor creates a book and sets the price  to 15.99
	 */
	public Book() {
		price = 15.99;
	}
	
	/**
	 * This constructor takes a given title and price
	 * 
	 * @param _title The title of the book object
	 * @param _price The price of the book object
	 */
	public Book(String _title, double _price) {
		title = _title;
		price = _price;
	}
	
	/**
	 * This constructor takes a given title, price and ISBN
	 * 
	 * @param _title The title of the book object
	 * @param _price The price of the book object
	 * @param _isbn The ISBN of the book object
	 */
	public Book(String _title, double _price, int _isbn) {
		title = _title;
		price = _price;
		isbn = _isbn;
	}
	
	/**
	 * This method sets the ISBN of a book object
	 * 
	 * @param _isbn
	 */
	public void setISBN(int _isbn) {
		 isbn = _isbn;
		
	}
	
	/**
	 * This method sets the title of a book object
	 * 
	 * @param _title
	 */
	public void setTitle(String _title) {
		 title = _title;
		
	}
	
	/**
	 * This method sets the price of a book object
	 * @param _price
	 */
	public void setPrice(double _price) {
				 price = _price;
		
	}
	
	
	/**
	 * This method returns the value of ISBN variable
	 * @return
	 */
	public int getISBN() {
		return isbn;
		
	}
	
	/**
	 * This method returns the title
	 * @return
	 */
	public String getTitle() {
		return title;
		
	}
	/**
	 * This method returns the value of price
	 * @return
	 */
	public double getPrice() {
		return price;
		
	}
	

}
