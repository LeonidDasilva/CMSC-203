public class Handbook extends Book {

	private String owner;

	public Handbook(String title, double price, String owner) {
		super(title, price);
		this.owner = owner;
	}

	@Override
	public void publish() {
		System.out.println(getTitle() + " with price: $" + getPrice()
		+ ", and owner: \"" + owner + "\" is being published");
	}

	@Override
	public void marketPlace() {
		System.out.println("A Handbook can be sold to organization.");
	}
}