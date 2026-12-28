
public class BookDriver {

	public static void main(String[] args)
	{

		Book[] arrayList = new Book[5];


		Book book1 = new Book("Harry Potter", 54.99, 1234);

		Book book2 = new Book("Java Tutorial", 124.99, 5678);

		Book book3 = new Book("Cooking with Masterchef", 75.54);

		arrayList[0] = book1;
		arrayList[1] = book2;
		arrayList[2] = book3;		


		Book newBook = createBookWithGivenEuroAmount(50.0);

		arrayList[3] = newBook;

		for (int i = 0; i < (arrayList.length - 2); i++)
		{
			displayBook(arrayList[i]);
			System.out.println("with price in euro: " + BookUtility.convertDollarToEuro(arrayList[i].getPrice()));
		}
		displayBook(arrayList[3]);

		if ((arrayList[0].getTitle() == arrayList[3].getTitle()) && (arrayList[0].getPrice() == arrayList[0].getPrice()))
		{
			System.out.println(arrayList[0].getTitle() + "IS the same as" + arrayList[3].getTitle());
		}
		else
		{
			System.out.println();
			System.out.println(arrayList[0].getTitle() + " is NOT same as " + arrayList[3].getTitle());
		}

		Book book5 = new Book(arrayList[1]);

		arrayList[4] = book5;
		System.out.println();
		System.out.println("The copies book is " + arrayList[4]);
	}

	public static void discount(Book book)
	{
		book.setPrice(book.getPrice() - (book.getPrice() * .20));
		System.out.printf("After discount -> $%.2f\n" , book.getPrice());

	}

	public static void displayBook(Book book)
	{
		System.out.println();
		System.out.println(book);
	}
	public static Book createBookWithGivenEuroAmount(double price)
	{
		Book newBook = new Book();

		newBook.setTitle("Some European Book");
		newBook.setPrice(BookUtility.convertDollarToEuro(price));



		return newBook;
	}
}