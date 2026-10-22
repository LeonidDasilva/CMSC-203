
public final class Author {

	private final String firstName;
	private final String lastName;


	public Author(String first, String last) {
		lastName = last;
		firstName = first;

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

		if ((obj == null) || (this.getClass() != obj.getClass())) {
			return false;
		}

		Author other = (Author) obj;

		return this.firstName.equals(other.firstName) && this.lastName.equals(other.lastName);
	}

}
