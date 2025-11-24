import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Road_Student_Test{
	private Town t1;
	private Town t2;
	private Town t3;
	private Town t4;
	
	private Road r1;
	private Road r2;
	private Road r3;
	private Road r4;
	

	@BeforeEach
	void setUp() throws Exception {
		 	t1 = new Town("Gaithersburg");
		    t2= new Town("Rockville");
		    t3 = new Town("Baltimore");
		    t4 = new Town("Shakoosh");
		    
	    
	    r1 = new Road(t1, t2, 4, "Road1");
	    r2 = new Road(t1, t4, 6, "Road2");
	    r3 = new Road(t2, t3, 3, "Road3");
	    r4 = new Road(t1, t2, 4, "Road1");

	}

	@AfterEach
	void tearDown() throws Exception {
		t1 = t2 = t3 = t4 = null;
		r1 = r2 = r3 = r4 = null;
	}

	@Test
	public void testgetWeight() {
		assertEquals(4, r1.getWeight());
		assertEquals(6, r2.getWeight());

	}

	@Test
	public void testGetName() {
		assertEquals("Road1", r1.getName());
		assertEquals("Road2", r2.getName());
		assertEquals("Road3", r3.getName());
		assertEquals("Road1", r4.getName());

	}

	
	@Test
	public void testgetSource() {
		assertTrue(r1.getSource().getName().equals("Gaithersburg"));
		assertTrue(r2.getSource().getName().equals("Gaithersburg"));
		assertTrue(r3.getSource().getName().equals("Rockville"));
		assertTrue(r4.getSource().getName().equals("Gaithersburg"));

	}
	
	
	@Test
	public void testgetDestination() {
		assertTrue(r1.getDestination().getName().equals("Rockville"));
		assertTrue(r2.getDestination().getName().equals("Shakoosh"));
		assertTrue(r3.getDestination().getName().equals("Baltimore"));
		assertTrue(r4.getDestination().getName().equals("Rockville"));
	}
	
	@Test
	public void testcontain() {
		assertTrue(r1.contains(t1));
		assertTrue(r2.contains(t4));
		assertFalse(r3.contains(t1));
		assertFalse(r4.contains(t4));


	}
	
	@Test
	public void testcompareTo() {
		

		assertTrue(r1.compareTo(r4) == 0);
		assertTrue(r2.compareTo(r3) < 1);
		assertTrue(r3.compareTo(r1) > 1);
	}
	
	

	@Test
	public void testequals() {
		assertTrue(r1.equals(r4));
		assertFalse(r2.equals(r4));
	}
	
	@Test
	public void testtoString() {
		
		assertEquals("Gaithersburg to Shakoosh via Road2", r2.toString());
		//assertEquals("Road [source=\" + source + \", destination=\" + destination + \" name=\" + name + \", weight=\" + weight + \"]\"", r2.toString());
	}

}
