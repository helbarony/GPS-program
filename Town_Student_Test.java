import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Town_Student_Test{

	private Town t1;
	private Town t2;
	private Town t3;
	private Town t4;

	

	
	
	@BeforeEach
	void setUp() throws Exception {
		    t1 = new Town("Gaithersburg");
		    t2= new Town("Rockville");
		    t3 = new Town("Baltimore");
		    t4 = new Town("Shakoosh");
		    
	
	}

	@AfterEach
	void tearDown() throws Exception {
		t1 = t2 = t3 = t4= null;
	}

	@Test
	public void testgetName() {
		assertEquals("Gaithersburg", t1.getName());
		assertEquals("Shakoosh", t4.getName());
		assertEquals("Baltimore", t3.getName());
	}
	
	@Test
	public void testequals() {
		Town t5 = new Town("Shakoosh");
		assertTrue(t4.equals(t5));
		assertFalse(t1.equals(t5));
		assertFalse(t2.equals(t3));
	}
	
	@Test
	public void testComparTo() {
		Town t5 = new Town("Shakoosh");
		assertTrue(t4.compareTo(t5)== 0);
		assertTrue(t3.compareTo(t1) < 1);
		assertTrue(t2.compareTo(t1) < 1);
	}
	
	@Test
	public void testHashcode() {
		Town t5 = new Town("Shakoosh");
		assertEquals(t4.hashCode(), t5.hashCode());
		assertNotEquals(t2.hashCode(), t1.hashCode());
		assertNotEquals(t3.hashCode(), t4.hashCode());
	}
	
	@Test
	public void testtoString() {
		assertEquals("Gaithersburg", t1.toString());
		//assertEquals("Town: Baltimore", t3.toString());
	}
}
