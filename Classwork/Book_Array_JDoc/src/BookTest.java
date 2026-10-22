import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BookTest {
	
	static Book firstBook;
	static Book secondBook;
	static Book thirdBook;

	@BeforeEach
	static void setUpBeforeClass() throws Exception {
		firstBook = new Book();
		secondBook = new Book("The count of monte carlo", 12.99);
		thirdBook = new Book("house of leaves", 10.99, 123143212);
	}

	@AfterEach
	static void tearDownAfterClass() throws Exception {
		firstBook = secondBook = thirdBook = null;
	}

	
	// testing setters
	@Test
	void testSetters() {
		assertEquals(0, firstBook.getISBN());
		assertEquals(0, secondBook.getISBN());
		assertEquals(1234143212, thirdBook.getISBN());
		
		assertEquals(null, firstBook.getTitle());
		assertEquals("The count of monte carlo", secondBook.getTitle());
		assertEquals("house of leaves", thirdBook.getTitle());
		
		assertEquals(15.99, firstBook.getISBN());
		assertEquals(12.99, secondBook.getISBN());
		assertEquals(10.99, thirdBook.getISBN());
	}
	
	
	
	//Testing getters
	@Test
	void testGetters() {
		firstBook.setISBN(33);
		firstBook.setPrice(2.99);
		firstBook.setTitle("goob");
		assertEquals(33, firstBook.getISBN());
		assertEquals(2.99, firstBook.getPrice());
		assertEquals("goob", firstBook.getTitle());
		
		
		secondBook.setISBN(33);
		secondBook.setPrice(2.99);
		secondBook.setTitle("goob");
		assertEquals(33, secondBook.getISBN());
		assertEquals(2.99, secondBook.getPrice());
		assertEquals("goob", secondBook.getTitle());
		
		thirdBook.setISBN(33);
		thirdBook.setPrice(2.99);
		thirdBook.setTitle("goob");
		assertEquals(33, thirdBook.getISBN());
		assertEquals(2.99, thirdBook.getPrice());
		assertEquals("goob", thirdBook.getTitle());
	}

}
