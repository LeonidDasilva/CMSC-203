import java.util.Objects;

public class Dog implements Animal, Cloneable {

	// Instance variables
	private String name;
	private int age;
	protected String species;
	protected String color;

	// Constructor
	public Dog(String name, int age, String species, String color) {
		this.name = name;
		this.age = age;
		this.species = species;
		this.color = color;
	}

	@Override
	public void move() {
		System.out.println(name + " is running.");
	}

	@Override
	public void makeSound() {
		System.out.println("Woof! Woof!");
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public int getAge() {
		return age;
	}

	@Override
	public Dog clone() {

		try {
			return (Dog) super.clone();
		} catch (CloneNotSupportedException e) {
			throw new AssertionError(e);
		}

	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj) {
			return true;
		}

		if ((obj == null) || (getClass() != obj.getClass())) {
			return false;
		}

		Dog other = (Dog) obj;

		return (age == other.age) &&
				Objects.equals(name, other.name) &&
				Objects.equals(species, other.species) &&
				Objects.equals(color, other.color);
	}

	@Override
	public String toString() {
		return "Name: " + name + ", Age: " + age + ", Species: " + species + ", Color: " + color;
	}


}

