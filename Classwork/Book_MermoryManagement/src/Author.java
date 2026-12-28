
public class Author {

	private String firstName;
	private String lastName;

	public Author(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}

	// Copy constructor
	public Author(Author author) {
		this.firstName = author.firstName;
		this.lastName = author.lastName;
	}

	@Override
	public String toString() {
		return "First Name: " + firstName + ", Last Name: " + lastName;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if ((obj == null) || (getClass() != obj.getClass())) {
			return false;
		}

		Author other = (Author) obj;

		return firstName.equals(other.firstName) && lastName.equals(other.lastName);
	}
}
