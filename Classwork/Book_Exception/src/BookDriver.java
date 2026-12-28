
public class BookDriver {

	public static void main(String[] args) {

		try {

			Book[] books = new Book[4];

			books[0] = new Book();
			books[0].setISBN(1234);
			books[0].setTitle("Floor Man");
			books[0].setPrice(30.30);

			books[1] = new Handbook();
			books[1].setISBN(1235);
			books[1].setTitle("Java Handbook");
			books[1].setPrice(45.00);

			Textbook t1 = new Textbook();
			t1.setISBN(1236);
			t1.setTitle("Physics");
			t1.setPrice(59.99);
			t1.setTopic("Science");
			books[2] = t1;

			for (int i = 0; i < books.length; i++) {

				if (books[i] == null) {

					throw new NotPublishedException("No book was found");

				}

				System.out.println(books[i]);
				System.out.println();

			}

		} catch (NotPublishedException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("Exception: " + e.getMessage());
		} finally {
			System.out.println("Reading books is always fun!");
		}

	}
}
