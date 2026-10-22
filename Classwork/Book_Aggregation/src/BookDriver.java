
import java.util.ArrayList;

public class BookDriver {

	public static void main(String[] args) {

		ArrayList<Book> books = new ArrayList<>();


		Author author1 = new Author("Alexandre", "Dumas");
		Author author2 = new Author("Aleksandr", "Solzhenitsyn");
		Author author3 = new Author("Nico", "Walker");


		Book book1 = new Book("The Count of Monte Cristo", 54.99, 1234, author1);
		Book book2 = new Book("Gulag Archipelago", 124.99, 5678, author2);
		Book book3 = new Book("Cherry", 75.54, 9012, author3);


		books.add(book1);
		books.add(book2);
		books.add(book3);


		Book book4 = new Book("The Count of Monte Cristo", 54.99, 1234, new Author("Alexandre", "Dumas"));

		books.add(book4);


		for (int i = 0; i < books.size(); i++) {
			Book book = books.get(i);
			displayBook(book);
		}


		boolean foundEqualBooks = false;

		for (int i = 0; i < books.size(); i++) {
			for (int j = i + 1; j < books.size(); j++) {

				if (books.get(i).equals(books.get(j))) {

					System.out.println("\nThe " + BookUtility.getPosition(i + 1) +
							" and " + BookUtility.getPosition(j + 1) + " books are equal.");

					foundEqualBooks = true;
				}
			}
		}
		if (!foundEqualBooks) {
			System.out.println("\nNo equal books were found.");
		}



		System.out.println("\nAuthor of the last book:");
		System.out.println(books.get(books.size() - 1).getAuthor());
	}

	public static void displayBook(Book book) {
		System.out.println(book);
	}
}
