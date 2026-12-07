import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ArenaJUnitTest {

	private Arena arena;

	@BeforeEach
	void setUp() {
		arena = new Arena("Blue", 100.0, 50.0);
	}

	@Test
	void testConstructorAndInitialValues() {
		assertEquals("Blue", arena.getColor());
		assertEquals(100.0, arena.getLength(), 0.001);
		assertEquals(50.0, arena.getWidth(), 0.001);
		assertEquals("Arena", arena.getBuildingType());
	}

	@Test
	void testSetSize() {
		arena.setSize(200.0, 75.0);

		assertEquals(200.0, arena.getLength(), 0.001);
		assertEquals(75.0, arena.getWidth(), 0.001);
	}

	@Test
	void testSetColor() {
		arena.setColor("Red");

		assertEquals("Red", arena.getColor());
	}

	@Test
	void testSetBuildingType() {
		arena.setBuildingType("Sports Center");

		assertEquals("Sports Center", arena.getBuildingType());
	}

	@Test
	void testToString() {
		String expected = "Building Type: Arena, Color: Blue, Length: 100.0, Width: 50.0";

		assertEquals(expected, arena.toString());
	}

}