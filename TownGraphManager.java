//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.Iterator;
//import java.util.Set;
//
//public class TownGraphManager implements TownGraphManagerInterface {
//	Graph graph = new Graph();
//
//	@Override
//	public boolean addRoad(String town1, String town2, int weight, String roadName) {
//		Town t1 = new Town(town1);
//		Town t2 = new Town(town2);
//
//		graph.addVertex(t1);
//		graph.addVertex(t2);
//		Road result = graph.addEdge(t1, t2, weight, roadName);
//		if (result == null)
//			return false;
//		return true;
//	}
//
//	@Override
//	public String getRoad(String town1, String town2) {
//		Road road = graph.getEdge(new Town(town1), new Town(town2));
//		if (road == null)
//			return null;
//		return road.getName();
//	}
//
//	@Override
//	public boolean addTown(String v) {
//
//		return graph.addVertex(new Town(v));
//	}
//
//	@Override
//	public Town getTown(String name) {
//		Town town = null;
//		Set<Town> towns = graph.vertexSet();
//		Iterator<Town> travers = towns.iterator();
//
//		while (travers.hasNext()) {
//			town = travers.next();
//
//			if (town.getName().equals(name)) {
//				return town;
//			}
//		}
//
//		return null;
//	}
//
//	@Override
//	public boolean containsTown(String v) {
//
//		return graph.containsVertex(new Town(v));
//	}
//
//	@Override
//	public boolean containsRoadConnection(String town1, String town2) {
//		Town t1 = new Town(town1);
//		Town t2 = new Town(town2);
//
//		return graph.containsEdge(t1, t2);
//	}
//
//	@Override
//	public ArrayList<String> allRoads() {
//  ArrayList<String> roads = new ArrayList<String>();
//	        Set<Road> rSet = graph.edgeSet();
//
//	        Iterator<Road> iter = rSet.iterator();
//
//	        while (iter.hasNext()) {
//	            Road r = iter.next();
//
//	            roads.add(r.getName());
//	        }
//
//	        Collections.sort(roads);
//
//	        return roads;
//	}
//
//	@Override
//	public boolean deleteRoadConnection(String town1, String town2, String road) {
//		Town town_1 = new Town(town1);
//		Town town_2 = new Town(town2);
//
//		Road r1 = graph.getEdge(town_1, town_2);
//
//		Road r2 = graph.removeEdge(town_1, town_2, r1.getWeight(), road);
//		if (r2 != null) {
//			return true;
//		}
//
//		return false;
//	}
//
//	@Override
//	public boolean deleteTown(String v) {
//
//		return graph.removeVertex(new Town(v));
//
//	}
//
//	@Override
//	public ArrayList<String> allTowns() {
//		ArrayList<String> towns = new ArrayList<>();
//		Set<Town> t = graph.vertexSet();
//		Iterator<Town> itr = t.iterator();
//		while (itr.hasNext()) {
//			Town t1 = itr.next();
//
//			towns.add(t1.getName());
//
//		}
//		Collections.sort(towns);
//		return towns;
//	}
//
//	@Override
//	public ArrayList<String> getPath(String town1, String town2) {
//		return graph.shortestPath(new Town(town1), new Town(town2));
//	}
//
//}
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class TownGraphManager implements TownGraphManagerInterface {
    Graph graph = new Graph();

    @Override
    public boolean addRoad(String town1, String town2, int weight, String roadName) {
        Town t1 = new Town(town1);
        Town t2 = new Town(town2);

        graph.addVertex(t1);
        graph.addVertex(t2);
        Road result = graph.addEdge(t1, t2, weight, roadName);
        if (result == null)
            return false;
        return true;
    }

    @Override
    public String getRoad(String town1, String town2) {
        Road road = graph.getEdge(new Town(town1), new Town(town2));
        if (road == null) {
        	 return null;
        }
           
        return road.getName();
    }

    @Override
    public boolean addTown(String v) {
        return graph.addVertex(new Town(v));
    }

    @Override
    public Town getTown(String name) {
        Town town = null;
        Set<Town> towns = graph.vertexSet();
        Iterator<Town> travers = towns.iterator();

        while (travers.hasNext()) {
            town = travers.next();

            if (town.getName().equals(name)) {
                return town;
            }
        }

        return null;
    }

    @Override
    public boolean containsTown(String v) {
        return graph.containsVertex(new Town(v));
    }

    @Override
    public boolean containsRoadConnection(String town1, String town2) {
        Town t1 = new Town(town1);
        Town t2 = new Town(town2);

        return graph.containsEdge(t1, t2);
    }

    @Override
    public ArrayList<String> allRoads() {
        ArrayList<String> roads = new ArrayList<String>();
        Set<Road> rSet = graph.edgeSet();

        Iterator<Road> iter = rSet.iterator();

        while (iter.hasNext()) {
            Road r = iter.next();

            roads.add(r.getName());
        }

        Collections.sort(roads);

        return roads;
    }

    @Override
    public boolean deleteRoadConnection(String town1, String town2, String road) {
        Town town_1 = new Town(town1);
        Town town_2 = new Town(town2);

        Road r1 = graph.getEdge(town_1, town_2);

        Road r2 = graph.removeEdge(town_1, town_2, r1.getWeight(), road);
        if (r2 != null) {
            return true;
        }

        return false;
    }

    @Override
    public boolean deleteTown(String v) {
        return graph.removeVertex(new Town(v));
    }

    @Override
    public ArrayList<String> allTowns() {
        ArrayList<String> towns = new ArrayList<>();
        Set<Town> t = graph.vertexSet();
        Iterator<Town> itr = t.iterator();
        while (itr.hasNext()) {
            Town t1 = itr.next();

            towns.add(t1.getName());

        }
        Collections.sort(towns);
        return towns;
    }

    @Override
    public ArrayList<String> getPath(String town1, String town2) {
        return graph.shortestPath(new Town(town1), new Town(town2));
    }
    public void TownGraphFile(File selectedFile) throws FileNotFoundException,IOException{
		String[] t;
		String str;

		Scanner fileScanner = new Scanner(selectedFile);

		while (fileScanner.hasNextLine()) {
			str = fileScanner.nextLine();
			t = str.split(",|;");
			graph.addVertex(new Town(t[2]));
			graph.addVertex(new Town(t[3]));
			graph.addEdge(new Town(t[2]), new Town(t[3]), Integer.parseInt(t[1]), t[0]);
		}
		fileScanner.close();
	
	}
}