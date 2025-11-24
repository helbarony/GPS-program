import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;


public class TownGraphManager_Student_test {
	private TownGraphManagerInterface graph;
	private String[] town_stu;
	  
	@Before
	public void setUp() throws Exception {
		  graph = new TownGraphManager();
		  town_stu = new String[11];
		  
		  for (int i = 1; i < 11; i++) {
			  town_stu[i] = "Town_" + i;
			  graph.addTown(town_stu[i]);
		  }
		  
		  graph.addRoad(town_stu[3], town_stu[5], 7, "Road_1");
		  graph.addRoad(town_stu[4], town_stu[3], 2, "Road_2");
		  graph.addRoad(town_stu[6], town_stu[1], 5, "Road_3");
		  graph.addRoad(town_stu[2], town_stu[3], 1, "Road_4");
		  graph.addRoad(town_stu[6], town_stu[3], 4, "Road_5");
		  graph.addRoad(town_stu[5], town_stu[3], 7, "Road_6");
		  graph.addRoad(town_stu[3], town_stu[7], 8, "Road_7");
		  graph.addRoad(town_stu[7], town_stu[10], 2, "Road_8");
		  graph.addRoad(town_stu[9], town_stu[4], 6, "Road_9");
		  graph.addRoad(town_stu[1], town_stu[6], 8, "Road_10");
		  graph.addRoad(town_stu[10], town_stu[7], 2, "Road_11");
	}

	@After
	public void tearDown() throws Exception {
		graph = null;
	}

	@Test
	public void testAddRoad() {
		ArrayList<String> roads = graph.allRoads();
		assertEquals("Road_1", roads.get(0));
		assertEquals("Road_10", roads.get(1));
		assertEquals("Road_11", roads.get(2));
		assertEquals("Road_2", roads.get(3));
		graph.addRoad(town_stu[4], town_stu[10], 1,"Road_12");
		roads = graph.allRoads();
		assertEquals("Road_1", roads.get(0));
		assertEquals("Road_10", roads.get(1));
		assertEquals("Road_11", roads.get(2));
		assertEquals("Road_12", roads.get(3));
		assertEquals("Road_2", roads.get(4));
		
	}

	@Test
	public void testGetRoad() {
		assertEquals("Road_2", graph.getRoad(town_stu[4], town_stu[3]));
		assertEquals("Road_4", graph.getRoad(town_stu[2], town_stu[3]));
	}

	@Test
	public void testAddTown() {
		assertEquals(false, graph.containsTown("Town_12"));
		graph.addTown("Town_12");
		assertEquals(true, graph.containsTown("Town_12"));
	}
	
	@Test
	public void testDisjointGraph() {
		assertEquals(false, graph.containsTown("Town_14"));
		graph.addTown("Town_14");
		ArrayList<String> path = graph.getPath(town_stu[1],"Town_14");
		assertFalse(path.size() > 0);
	}

	@Test
	public void testContainsTown() {
		assertEquals(true, graph.containsTown("Town_3"));
		assertEquals(false, graph.containsTown("Town_14"));
	}

	@Test
	public void testContainsRoadConnection() {
		assertEquals(true, graph.containsRoadConnection(town_stu[3], town_stu[7]));
		assertEquals(false, graph.containsRoadConnection(town_stu[1], town_stu[5]));
	}

	@Test
	public void testAllRoads() {
		ArrayList<String> roads = graph.allRoads();
		assertEquals("Road_1", roads.get(0));
		assertEquals("Road_10", roads.get(1));
		assertEquals("Road_11", roads.get(2));
		assertEquals("Road_8", roads.get(9));
		assertEquals("Road_7", roads.get(8));
	}

	@Test
	public void testDeleteRoadConnection() {
		assertEquals(true, graph.containsRoadConnection(town_stu[6], town_stu[3]));
		graph.deleteRoadConnection(town_stu[6], town_stu[3], "Road_5");
		assertEquals(false, graph.containsRoadConnection(town_stu[6], town_stu[3]));
	}

	@Test
	public void testDeleteTown() {
		assertEquals(true, graph.containsTown("Town_2"));
		graph.deleteTown(town_stu[2]);
		assertEquals(false, graph.containsTown("Town_2"));
	}
	
	@Test
	public void testAllTowns() {
		ArrayList<String> roads = graph.allTowns();
		assertEquals("Town_1", roads.get(0));
		assertEquals("Town_10", roads.get(1));
		assertEquals("Town_2", roads.get(2));
		assertEquals("Town_3", roads.get(3));
		assertEquals("Town_9", roads.get(9));
	}

	@Test
	public void testGetPath() {
		ArrayList<String> path = graph.getPath(town_stu[1],town_stu[10]);
		  assertNotNull(path);
		  assertTrue(path.size() > 0);
		  assertEquals("Town_1 via Road_3 to Town_6 5 mi",path.get(0).trim());
		  assertEquals("Town_1 via Road_10 to Town_6 8 mi",path.get(1).trim());

	}
	
	@Test
	public void testGetPathA() {
		ArrayList<String> path = graph.getPath(town_stu[1],town_stu[10]);
		  assertNotNull(path);
		  assertTrue(path.size() > 0);
		  assertEquals("Town_1 via Road_3 to Town_6 5 mi",path.get(0).trim());
		  assertEquals("Town_1 via Road_10 to Town_6 8 mi",path.get(1).trim());
		  assertEquals("Town_6 via Road_5 to Town_3 4 mi",path.get(2).trim());
	}
	
	@Test
	public void testGetPathB() {
		ArrayList<String> path = graph.getPath(town_stu[2],town_stu[7]);
		  assertNotNull(path);
		  assertTrue(path.size() > 0);
		  assertEquals("Town_2 via Road_4 to Town_3 1 mi",path.get(0).trim());
		  assertEquals("Town_3 via Road_7 to Town_7 8 mi",path.get(1).trim());
		

	}

}