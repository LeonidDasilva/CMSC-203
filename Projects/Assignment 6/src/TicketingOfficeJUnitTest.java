import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

	private TicketingOffice office;

	@BeforeEach
	void setUp() {
		office = new TicketingOffice("White", 40.0, 20.0);
	}

	@Test
	void testConstructor() {
		assertEquals("White", office.getColor());
		assertEquals(40.0, office.getLength(), 0.001);
		assertEquals(20.0, office.getWidth(), 0.001);
		assertEquals("Ticketing Office", office.getBuildingType());
	}

	@Test
	void testSetSize() {
		office.setSize(60.0, 30.0);

		assertEquals(60.0, office.getLength(), 0.001);
		assertEquals(30.0, office.getWidth(), 0.001);
	}

	@Test
	void testSetColor() {
		office.setColor("Gray");

		assertEquals("Gray", office.getColor());
	}

	@Test
	void testSetBuildingType() {
		office.setBuildingType("Main Office");

		assertEquals("Main Office", office.getBuildingType());
	}

	@Test
	void testToString() {
		String expected = "Building Type: Ticketing Office, Color: White, Length: 40.0, Width: 20.0";

		assertEquals(expected, office.toString());
	}
}
