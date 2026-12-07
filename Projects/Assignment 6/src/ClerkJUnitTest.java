import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ClerkJUnitTest {

	@Test
	public void testConstructorAndInheritedGetters() {
		// Create an instance of Acrobatic
		Clerk clerk = new Clerk("John Brown", 35, 10, "Office Manager");

		// Test inherited fields and getters
		// Student Code
		assertEquals("John Brown", clerk.getName());
		assertEquals(35, clerk.getAge());
		assertEquals(10, clerk.getYearsWorked());
		assertEquals("Office Manager", clerk.getJob());

	}

	@Test
	public void testToString() {
		Clerk clerk = new Clerk("John Brown", 35, 10, "Office Manager");
		// Student Code

		String expected = "Name: John Brown, Age: 35, Years Worked: 10, Job: Office Manager";

		assertEquals(expected, clerk.toString());
	}

}
