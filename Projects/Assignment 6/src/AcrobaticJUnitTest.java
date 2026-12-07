import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AcrobaticJUnitTest {

	@Test
	public void testConstructorAndInheritedGetters() {
		// Create an instance of Acrobatic
		Acrobatic acrobatic = new Acrobatic("Mike Bell", 30, 8, "Artist");

		// Test inherited fields and getters
		//Student Code
		assertEquals("Mike Bell", acrobatic.getName());
		assertEquals(30, acrobatic.getAge());
		assertEquals(8, acrobatic.getYearsWorked());
		assertEquals("Artist", acrobatic.getJob());

	}


	@Test
	public void testToString() {
		Acrobatic acrobatic = new Acrobatic("Alice Brown", 35, 12, "Fire Breather");
		// Expected output 
		String expected = "Name: Alice Brown, Age: 35, Years Worked: 12, Job: Fire Breather";
		assertEquals(expected, acrobatic.toString());
	}

}
