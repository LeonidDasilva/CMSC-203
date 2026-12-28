public class Book implements Comparable<Book> {

	private String title;
	private double price;

	public Book(String title, double price) {
		this.title = title;
		this.price = price;
	}

	public String getTitle() {
		return title;
	}

	public double getPrice() {
		return price;
	}

	public void publish() {
		System.out.println(title + ", " + price + " is being published");
	}

	public void marketPlace() {
		System.out.println("A book can be sold to Amazon.");
	}

	@Override
	public int compareTo(Book other) {
		int titleComparison = this.title.compareTo(other.title);

		if (titleComparison != 0) {
			return titleComparison;
		}

		return Double.compare(this.price, other.price);
	}

	@Override
	public String toString() {
		return "Title: " + title + ", Price: $" + price;
	}
}