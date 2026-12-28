public class Textbook extends Book {

	private String topic;

	public Textbook(String title, double price, String topic) {
		super(title, price);
		this.topic = topic;
	}

	@Override
	public void publish() {
		System.out.println(getTitle() + " with price: $" + getPrice()
		+ ", and topic: \"" + topic + "\" is being published");
	}

	@Override
	public void marketPlace() {
		System.out.println("A Textbook can be sold to schools.");
	}
}