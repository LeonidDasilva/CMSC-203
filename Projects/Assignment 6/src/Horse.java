import java.util.Objects;

public class Horse implements Animal {

	// Instance variables
	private String name;
	private int age;
	private String species;
	private String color;

	// Constructor
	public Horse(String name, int age, String species, String color) {
		this.name = name;
		this.age = age;
		this.species = species;
		this.color = color;
	}

	@Override
	public void move() {
		System.out.println(name + " is galloping.");
	}

	@Override
	public void makeSound() {
		System.out.println("Neigh!");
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
	public boolean equals(Object obj) {

		if (this == obj) {
			return true;
		}

		if ((obj == null) || (getClass() != obj.getClass())) {
			return false;
		}

		Horse other = (Horse) obj;

		return (age == other.age) && Objects.equals(name, other.name) 
				&& Objects.equals(species, other.species)
				&& Objects.equals(color, other.color);
	}

	@Override
	public String toString() {
		return "Name: " + name + ", Age: " + age + ", Species:" + species + ", Color: " + color;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, age, species, color);
	}


}

