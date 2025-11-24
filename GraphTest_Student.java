import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;


public class GraphTest_Student {
	private GraphInterface<Town,Road> graph;
	private Town[] town_stu;

	@Before
	public void setUp() throws Exception {
		 graph = new Graph();
		  town_stu = new Town[11];
		  
		  for (int i = 1; i < 11; i++) {
			  town_stu[i] = new Town("Town_" + i);
			  graph.addVertex(town_stu[i]);
		  }
		  
		  graph.addEdge(town_stu[3], town_stu[5], 7, "Road_1");
		  graph.addEdge(town_stu[4], town_stu[3], 2, "Road_2");
		  graph.addEdge(town_stu[6], town_stu[1], 5, "Road_3");
		  graph.addEdge(town_stu[2], town_stu[3], 1, "Road_4");
		  graph.addEdge(town_stu[6], town_stu[3], 4, "Road_5");
		  graph.addEdge(town_stu[5], town_stu[3], 7, "Road_6");
		  graph.addEdge(town_stu[3], town_stu[7], 8, "Road_7");
		  graph.addEdge(town_stu[7], town_stu[10], 2, "Road_8");
		  graph.addEdge(town_stu[9], town_stu[4], 6, "Road_9");
		  graph.addEdge(town_stu[1], town_stu[6], 8, "Road_10");
		  graph.addEdge(town_stu[10], town_stu[7], 2, "Road_11");
	}

	@After
	public void tearDown() throws Exception {
		graph = null;
	}

	@Test
	public void testGetEdge() {
		assertEquals(new Road(town_stu[10], town_stu[7],2, "Road_11"), graph.getEdge(town_stu[10], town_stu[7]));
		assertEquals(new Road(town_stu[9], town_stu[4],6, "Road_9"), graph.getEdge(town_stu[9], town_stu[4]));
	}

	@Test
	public void testAddEdge() {
		assertEquals(false, graph.containsEdge(town_stu[7], town_stu[9]));
		graph.addEdge(town_stu[7], town_stu[9], 8, "Road_12");
		assertEquals(true, graph.containsEdge(town_stu[7], town_stu[9]));
	}

	@Test
	public void testAddVertex() {
		Town new_Town = new Town("Town_12");
		assertEquals(false, graph.containsVertex(new_Town));
		graph.addVertex(new_Town);
		assertEquals(true, graph.containsVertex(new_Town));
	}

	@Test
	public void testContainsEdge() {
		assertEquals(true, graph.containsEdge(town_stu[6], town_stu[1]));
		assertEquals(false, graph.containsEdge(town_stu[7], town_stu[9]));
		assertEquals(true, graph.containsEdge(town_stu[3], town_stu[7]));
	}

	@Test
	public void testContainsVertex() {
		assertEquals(true, graph.containsVertex(new Town("Town_2")));
		assertEquals(false, graph.containsVertex(new Town("Town_189")));
		assertEquals(true, graph.containsVertex(new Town("Town_8")));
		assertEquals(false, graph.containsVertex(new Town("Town_10000")));
		assertEquals(true, graph.containsVertex(new Town("Town_1")));
		assertEquals(false, graph.containsVertex(new Town("Town_12")));
		
	}

	@Test
	public void testEdgeSet() {
		Set<Road> roads = graph.edgeSet();
		ArrayList<String> roadArrayList = new ArrayList<String>();
		for(Road road : roads)
			roadArrayList.add(road.getName());
		Collections.sort(roadArrayList);
		assertEquals("Road_1", roadArrayList.get(0));
		assertEquals("Road_10", roadArrayList.get(1));
		assertEquals("Road_11", roadArrayList.get(2));
		assertEquals("Road_2", roadArrayList.get(3));
		assertEquals("Road_3", roadArrayList.get(4));
		assertEquals("Road_6", roadArrayList.get(7));
		assertEquals("Road_8", roadArrayList.get(9));
		assertEquals("Road_9", roadArrayList.get(10));
	}

	@Test
	public void testEdgesOf() {
		Set<Road> roads_student = graph.edgesOf(town_stu[3]);
		ArrayList<String> roadArrayList = new ArrayList<String>();
		for(Road road : roads_student)
			roadArrayList.add(road.getName());
		Collections.sort(roadArrayList);
		assertEquals("Road_1", roadArrayList.get(0));
		assertEquals("Road_2", roadArrayList.get(1));
		assertEquals("Road_4", roadArrayList.get(2));
		assertEquals("Road_5", roadArrayList.get(3));
		assertEquals("Road_7", roadArrayList.get(5));


	}
	
	@Test
	public void testRemoveEdge() {
		assertEquals(true, graph.containsEdge(town_stu[2], town_stu[3]));
		graph.removeEdge(town_stu[2], town_stu[3], 1, "Road_4");
		assertEquals(false, graph.containsEdge(town_stu[2], town_stu[3]));
	}
	
	@Test
	public void testRemoveVertex() {
		assertEquals(true, graph.containsVertex(town_stu[6]));
		graph.removeVertex(town_stu[6]);
		assertEquals(false, graph.containsVertex(town_stu[6]));
	}

	@Test
	public void testVertexSet() {
		Set<Town> roads = graph.vertexSet();
		assertEquals(true,roads.contains(town_stu[1]));
		assertEquals(true, roads.contains(town_stu[6]));
		assertEquals(true, roads.contains(town_stu[10]));
		assertEquals(true, roads.contains(town_stu[8]));
		assertEquals(true, roads.contains(town_stu[5]));
	}

	 @Test
	  public void testTown_1ToTown_10() {
		  String beginTown = "Town_1", endTown = "Town_10";
		  Town beginIndex=null, endIndex=null;
		  Set<Town> towns = graph.vertexSet();
		  Iterator<Town> iterator = towns.iterator();
		  while(iterator.hasNext())
		  {    	
			  Town town = iterator.next();
			  if(town.getName().equals(beginTown))
				  beginIndex = town;
			  if(town.getName().equals(endTown))
				  endIndex = town;		
		  }
		  if(beginIndex != null && endIndex != null)
		  {

			  ArrayList<String> path = graph.shortestPath(beginIndex,endIndex);
			  assertNotNull(path);
			  assertTrue(path.size() > 0);
			  assertEquals("Town_1 via Road_3 to Town_6 5 mi",path.get(0).trim());
			  assertEquals("Town_1 via Road_10 to Town_6 8 mi",path.get(1).trim());
		  }
		  else
			  fail("Town names are not valid");

	  }
	  
	  
	  @Test
	  public void testTown1ToTown_9() {
		  String beginTown = "Town_1", endTown = "Town_10";
		  Town beginIndex=null, endIndex=null;
		  Set<Town> towns = graph.vertexSet();
		  Iterator<Town> iterator = towns.iterator();
		  while(iterator.hasNext())
		  {    	
			  Town town = iterator.next();
			  if(town.getName().equals(beginTown))
				  beginIndex = town;
			  if(town.getName().equals(endTown))
				  endIndex = town;		
		  }
		  if(beginIndex != null && endIndex != null)
		  {

			  ArrayList<String> path = graph.shortestPath(beginIndex,endIndex);
			  assertNotNull(path);
			  assertTrue(path.size() > 0);
			  assertEquals("Town_1 via Road_10 to Town_6 8 mi",path.get(0).trim());
			  assertEquals("Town_1 via Road_3 to Town_6 5 mi",path.get(1).trim());
			  assertEquals("Town_6 via Road_5 to Town_3 4 mi",path.get(2).trim());
		  }
		  else
			  fail("Town names are not valid");
		  

	  }
	  
	  @Test
	  public void testTown_5ToTown_10() {
		  String beginTown = "Town_5", endTown = "Town_10";
		  Town beginIndex=null, endIndex=null;
		  Set<Town> towns = graph.vertexSet();
		  Iterator<Town> iterator = towns.iterator();
		  while(iterator.hasNext())
		  {    	
			  Town town = iterator.next();
			  if(town.getName().equals(beginTown))
				  beginIndex = town;
			  if(town.getName().equals(endTown))
				  endIndex = town;		
		  }
		  if(beginIndex != null && endIndex != null)
		  {

			  ArrayList<String> path = graph.shortestPath(beginIndex,endIndex);
			  assertNotNull(path);
			  assertTrue(path.size() > 0);

			  assertEquals("Town_5 via Road_6 to Town_3 7 mi",path.get(0).trim());
			  assertEquals("Town_5 via Road_1 to Town_3 7 mi",path.get(1).trim());
			  assertEquals("Town_3 via Road_7 to Town_7 8 mi",path.get(2).trim());
		  }
		  else
			  fail("Town names are not valid");

	  }
}