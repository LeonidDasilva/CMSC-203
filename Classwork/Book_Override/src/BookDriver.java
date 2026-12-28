import java.util.ArrayList;
import java.util.Collections;

public class BookDriver {

	public static void main(String[] args) {

		ArrayList<Book> books = new ArrayList<>();

		Book book1 = new Book("Floor Man", 30.30);
		Book book2 = new Book("Java Programming", 40.00);

		Handbook handbook1 = new Handbook("Java Programming", 45.50, "John");
		Handbook handbook2 = new Handbook("Data Structures", 35.00, "Mary");

		Textbook textbook1 = new Textbook("Physics Fundamentals", 65.99, "Physics");
		Textbook textbook2 = new Textbook("Calculus", 55.50, "Math");

		books.add(book1);
		books.add(book2);
		books.add(handbook1);
		books.add(handbook2);
		books.add(textbook1);
		books.add(textbook2);

		Collections.sort(books);


		for (Book b : books) {
			System.out.println(b);
		}
	}
}