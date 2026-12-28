import java.util.Scanner;

public class BookArray {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("How many books do you have? ");
		int numBooks = sc.nextInt();
		sc.nextLine();

		// Array of books
		Book[] books = new Book[numBooks];

		// get book information
		for (int i = 0; i < books.length; i++) {

			System.out.print("Enter name of book " + (i + 1));
			String title = sc.nextLine();

			System.out.print("Enter price: ");
			double price = sc.nextDouble();

			sc.nextLine();

			books[i] = new Book(title, price);
		}

		System.out.println("Your Books are: ");
		displayBooks(books);

		System.out.println("Your total price: " + totalPrice(books) + "\n");
		System.out.println("Your average sales: " + averagePrice(books));
		System.out.println("Your highest price: " + highestPrice(books));

		System.out.println("Your lowest price: " + lowestPrice(books));

		System.out.print("Enter a price to search for books higher than: ");
		double searchPrice = 120.99;

		isPriceGreater(books, searchPrice);

		sc.close();
	}

	// display all books
	public static void displayBooks(Book[] books) {

		for (int i = 0; i < books.length; i++) {
			System.out.println(books[i]);
		}
	}

	public static double totalPrice(Book[] books) {

		double total = 0;

		for (int i = 0; i < books.length; i++) {
			total += books[i].getPrice();
		}

		return total;
	}

	// find average price
	public static double averagePrice(Book[] books) {

		return totalPrice(books) / books.length;
	}

	// find the highest price
	public static double highestPrice(Book[] books) {

		double highest = books[0].getPrice();

		for (int i = 1; i < books.length; i++) {

			if (books[i].getPrice() > highest) {
				highest = books[i].getPrice();
			}
		}

		return highest;
	}

	// find the lowest price
	public static double lowestPrice(Book[] books) {

		double lowest = books[0].getPrice();

		for (int i = 1; i < books.length; i++) {

			if (books[i].getPrice() < lowest) {
				lowest = books[i].getPrice();
			}
		}

		return lowest;
	}

	// copy the array
	public static Book[] copyBooks(Book[] books) {

		Book[] copiedBooks = new Book[books.length];

		for (int i = 0; i < books.length; i++) {
			copiedBooks[i] = books[i];
		}

		return copiedBooks;
	}

	// Get user input to find if there is a book greater than the input
	public static String isPriceGreater(Book[] bookArray, double price) {
		String titleOfHigher = null;

		for (int i = 0; i < bookArray.length; i++) {
			if (price < bookArray[i].getPrice()) {
				titleOfHigher = bookArray[i].getTitle();
				break;
			}
		}
		return "The book " + titleOfHigher + " has a price greater than " + price;

	}

}
