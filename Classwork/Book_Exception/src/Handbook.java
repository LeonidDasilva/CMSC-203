
public class Handbook extends Book {

	private String owner;

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getOwner() {
		return owner;
	}

	@Override
	public String toString() {
		return super.toString() + "\nHandbook Owner: " + owner;
	}
}
