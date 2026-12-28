
public class Handbook extends Book {

	private String Owner;

	public Handbook() {
		System.out.println("I am inside HandBook no-arg constructor");
	}

	public Handbook(double price, String owner) {
		super(price);
		this.Owner = owner;

		System.out.println("I am in the parameterized constructor of a hand book");
	}
}
