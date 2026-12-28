
public class BookDriver {

	public static void main(String[] args) {


		Book book = new Book(30.30);

		book.setISBN(1234);
		book.setTitle("Floor Man");

		book.displayInfo();

		System.out.println();
		System.out.println();

		Handbook handbook = new Handbook(45.50, "John");

		handbook.setISBN(5678);
		handbook.setTitle("Java Programming");

		handbook.displayInfo();
	}
}
