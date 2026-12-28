
public class BookUtility {

	// Reference copy
	public static Book[] referenceCopy(Book[] books) {
		return books;
	}

	// Shallow copy
	public static Book[] shallowCopy(Book[] books) {
		return books.clone();
	}

	// Deep copy
	public static Book[] deepCopy(Book[] books) {
		Book[] copy = new Book[books.length];
		for (int i = 0; i < books.length; i++) {
			copy[i] = new Book(books[i], true);
		}

		return copy;
	}
}
