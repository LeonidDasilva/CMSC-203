
public class BookDriver {

	public static void main(String[] args)
	{

		Book book = new Book();

		book.setISBN(1234);
		book.setPrice(30.30);
		book.setTitle("Floor Man");

		book.displayInfo();

		System.out.println();
		System.out.println();

		Textbook textbook = new Textbook();
		textbook.setISBN(12345);
		textbook.setTitle("Java Programming");
		textbook.setTopic("Computer Science");
		textbook.setPrice(59.99);

		textbook.displayInfo();

	}
}
