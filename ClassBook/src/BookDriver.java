
public class BookDriver {

	public static void main(String[] args) {

		Book first = new Book();
		first.setISBN(19213231);
		first.setTitle("The Gulag Archipelago");
		System.out.println(first);
		discount(first);
		System.out.printf("Price after discount: %.2f", first.getPrice());
		
		System.out.println("\n");
		
		Book second = new Book("The count of monte carlo", 12.99);
		second.setISBN(1231323213);
		System.out.println(second);
		discount(second);
		System.out.printf("Price after discount: %.2f", second.getPrice());
		
		System.out.println("\n");
		
		
		Book third = new Book("house of leave", 10.99, 123143212);
		System.out.println(third);
		discount(third);
		System.out.printf("Price after discount: %.2f", third.getPrice());
		
	}
	
	public static void discount(Book bookName) {
		bookName.setPrice(bookName.getPrice() - (bookName.getPrice() * 0.20));
	}

	
}
