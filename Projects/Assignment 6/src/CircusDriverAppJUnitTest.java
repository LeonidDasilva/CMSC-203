import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CircusDriverAppJUnitTest {
	private Circus circus;

	@BeforeEach
	void setUp() {
		circus = new Circus();
	}

	@Test
	void testAddDog() {
		Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
		circus.addAnimal(dog);
		List<Animal> animals = circus.getAnimals();
		assertEquals(1, animals.size());
		assertTrue(animals.get(0) instanceof Dog);
		assertEquals("Shila", animals.get(0).getName());
	}

	@Test
	void testAddBird() {
		Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

		circus.addAnimal(bird);

		List<Animal> animals = circus.getAnimals();

		assertEquals(1, animals.size());
		assertTrue(animals.get(0) instanceof Bird);
		assertEquals("Tweety", animals.get(0).getName());
		assertEquals(2, animals.get(0).getAge());
	}

	@Test
	void testDisplayAnimals() {
		Dog dog = new Dog("Buddy", 5, "Golden Retriever", "Brown");
		Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

		circus.addAnimal(dog);
		circus.addAnimal(bird);

		assertEquals(2, circus.getAnimals().size());

		java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();

		System.setOut(new java.io.PrintStream(output));

		circus.displayAllAnimals();

		System.setOut(new java.io.PrintStream(new java.io.FileOutputStream(java.io.FileDescriptor.out)));

		String result = output.toString();

		assertTrue(result.contains("Buddy"));
		assertTrue(result.contains("Tweety"));
		assertTrue(result.contains("Golden Retriever"));
		assertTrue(result.contains("Canary"));
	}

	@Test
	void testSortAnimalsByAge() {
		Dog dog = new Dog("Buddy", 5, "Golden Retriever", "Brown");
		Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
		Lion lion = new Lion("Simba", 6, "African Lion", "Golden");

		circus.addAnimal(dog);
		circus.addAnimal(bird);
		circus.addAnimal(lion);

		circus.sortAnimalsByAge();

		List<Animal> animals = circus.getAnimals();

		assertEquals("Tweety", animals.get(0).getName());
		assertEquals("Buddy", animals.get(1).getName());
		assertEquals("Simba", animals.get(2).getName());
	}

	@Test
	void testSortAnimalsByName() {
		Dog dog = new Dog("Buddy", 5, "Golden Retriever", "Brown");
		Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
		Lion lion = new Lion("Simba", 6, "African Lion", "Golden");

		circus.addAnimal(dog);
		circus.addAnimal(bird);
		circus.addAnimal(lion);

		circus.sortAnimalsByName();

		List<Animal> animals = circus.getAnimals();

		assertEquals("Buddy", animals.get(0).getName());
		assertEquals("Simba", animals.get(1).getName());
		assertEquals("Tweety", animals.get(2).getName());
	}

	@Test
	void testSearchAnimalByName() {
		Dog dog = new Dog("Buddy", 5, "Golden Retriever", "Brown");
		Lion lion = new Lion("Simba", 6, "African Lion", "Golden");

		circus.addAnimal(dog);
		circus.addAnimal(lion);

		java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();

		System.setOut(new java.io.PrintStream(output));

		circus.searchAnimalByName("Simba");

		System.setOut(new java.io.PrintStream(new java.io.FileOutputStream(java.io.FileDescriptor.out)));

		String result = output.toString();

		assertTrue(result.contains("Animal found"));
		assertTrue(result.contains("Simba"));
		assertTrue(result.contains("African Lion"));
	}

	@Test
	void testAddAndDisplayTickets() {
		double basePrice = 20.00;
		double dayDiscount = DayOfWeek.MONDAY.getDiscount();
		double customerDiscount = 0.10;
		double seatDiscount = 0.05;
		double seatMultiplier = 1.0;
		int numberOfTickets = 2;

		double combinedDiscount = dayDiscount + customerDiscount + seatDiscount;

		double ticketPrice = basePrice * (1 - combinedDiscount) * seatMultiplier;

		double totalAmount = ticketPrice * numberOfTickets;

		assertEquals(15.00, ticketPrice, 0.001);
		assertEquals(30.00, totalAmount, 0.001);
	}

}



