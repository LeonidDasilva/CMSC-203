
public class BookDriver {

	public static void main(String[] args) {

		Book[] books = new Book[3];

		books[0] = new Book("Cherry", 54.99, 1234, new Author("Nico", "Walker"));
		books[1] = new Book("Gulag archiplago", 124.99, 5678, new Author("Tom", "Smith"));
		books[2] = new Book("Halo", 75.54, 9012, new Author("Chief", "Master"));

		// Reference copy
		Book[] referenceCopy = BookUtility.referenceCopy(books);
		System.out.println("********** referenceCopy **********");
		displayBooks(referenceCopy);

		// Shallow copy
		Book[] shallowCopy = BookUtility.shallowCopy(books);
		shallowCopy[1].setAuthor(new Author("Mary", "Jones"));
		System.out.println("\n********** shallowCopy **********");
		displayBooks(shallowCopy);

		// Deep copy
		Book[] deepCopy = BookUtility.deepCopy(books);
		deepCopy[2].setAuthor(new Author("Mary", "Jones"));
		System.out.println("\n********** deepCopy **********");
		displayBooks(deepCopy);
	}

	public static void displayBooks(Book[] books) {
		for (Book book : books) {
			System.out.println(
					"title=" + book.getTitle() + ", price=" + book.getPrice() + ", and Author: " + book.getAuthor());
		}
	}
}
