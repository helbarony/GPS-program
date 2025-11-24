
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Graph implements GraphInterface<Town, Road> {
	private Set<Road> roads;
	private Set<Town> towns;
	private Map<Town, Integer> weight1;
	private Map<Town, Town> townMap;

	public Graph() {
		roads = new HashSet<Road>();
		towns = new HashSet<Town>();
		weight1 = new HashMap<Town, Integer>();
		townMap = new HashMap<Town, Town>();
	}
	 /**
     * Returns an edge connecting source vertex to target vertex if such
     * vertices and such edge exist in this graph. Otherwise returns
     * null. If any of the specified vertices is null
     * returns null
     *
     * In undirected graphs, the returned edge may have its source and target
     * vertices in the opposite order.
     *
     * @param sourceVertex source vertex of the edge.
     * @param destinationVertex target vertex of the edge.
     *
     * @return an edge connecting source vertex to target vertex.
     */
	@Override
	public Road getEdge(Town sourceVertex, Town destinationVertex) {
		if (sourceVertex == null || destinationVertex == null) {
			return null;
		}

		else
	       {
	           Iterator<Road> iterator = roads.iterator();
	           Road current=null;
	           while(iterator.hasNext()) 
	           {
	               current = iterator.next();
	               if(current.contains(sourceVertex) && current.contains(destinationVertex))
	                   return current;
	           }
	       }
		return null;

		}
	

	@Override
	public Road addEdge(Town sourceVertex, Town destinationVertex, int weight, String description)
			throws NullPointerException, IllegalArgumentException {
		if (sourceVertex == null || destinationVertex == null) {
			throw new NullPointerException();
		}

		if ((towns.contains(sourceVertex) == false || towns.contains(destinationVertex) == false)) {
			throw new IllegalArgumentException();
		}

		Road r = new Road(sourceVertex, destinationVertex, weight, description);

		try {
			roads.add(r);
		} catch (Exception e) {
			return null;
		}

		return r;
	}

	@Override
	public boolean addVertex(Town v) throws NullPointerException {
		if (v == null) {
			throw new NullPointerException();
		}
		if (towns.contains(v) == false) {
			towns.add(v);
			return true;
		}
		return false;
	}

	@Override
	public boolean containsEdge(Town sourceVertex, Town destinationVertex) {
		if (sourceVertex == null || destinationVertex == null) {
			return false;
		}
		if (towns.contains(sourceVertex) == false || towns.contains(destinationVertex) == false) {
			return false;
		}
		for (Road r : roads) {
			if (r.contains(sourceVertex) && r.contains(destinationVertex)) {
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean containsVertex(Town v) {

		if (v == null) {
			return false;
		}
		for (Town t : towns) {
			if (t.equals(v)) {
				return true;
			}
		}
		return false;
	}

	@Override
	public Set<Road> edgeSet() {
		return roads;
	}

	@Override
	public Set<Road> edgesOf(Town vertex) {
		Set<Road> r = new HashSet<Road>();
		for (Road road : roads) {
			if (road.contains(vertex)) {
				r.add(road);
			}
		}
		return r;
	}


	@Override
    public Road removeEdge(Town sourceVertex, Town destinationVertex, int weight, String description) {
        for (Road road : roads) {
            if (road.contains(sourceVertex) && road.contains(destinationVertex) && road.getWeight() == weight
                    && road.getName().equals(description)) {
                roads.remove(road);
                return road;
            }
        }
        return null;
    }

	@Override
	public boolean removeVertex(Town v) {
		return towns.remove(v);
	}

	@Override
	public Set<Town> vertexSet() {
		return towns;
	}

	@Override
	public ArrayList<String> shortestPath(Town sourceVertex, Town destinationVertex) {
		ArrayList<String> shortestPath = new ArrayList<String>();

		dijkstraShortestPath(sourceVertex);

		if (!townMap.containsKey(destinationVertex)) {
			return shortestPath; //if theres no path
		}

		while (!sourceVertex.equals(destinationVertex)) {
			for (Road roadIterator : roads) {
				if (roadIterator.contains(destinationVertex) && roadIterator.contains(townMap.get(destinationVertex))) {
					shortestPath.add(0, townMap.get(destinationVertex).getName() + " via " + roadIterator.getName()
							+ " to " + destinationVertex.getName() + " " + roadIterator.getWeight() + " mi");
				}
			}
			destinationVertex = townMap.get(destinationVertex);
		}
		return shortestPath;
	}

	@Override
	public void dijkstraShortestPath(Town sourceVertex) {
		Set<Town> dijkstraShortestPath = new HashSet<>(towns);

		for (Town tempTown : towns) {
			weight1.put(tempTown, Integer.MAX_VALUE);
		}
		weight1.put(sourceVertex, 0); 

		while (!dijkstraShortestPath.isEmpty()) {
			int min = Integer.MAX_VALUE;
			Town minVertex = null;

			for (Town tempTown : weight1.keySet()) {
				if (min > weight1.get(tempTown) && dijkstraShortestPath.contains(tempTown)) {
					min = weight1.get(tempTown);
					minVertex = tempTown;
				}
			}

			if (minVertex == null) {
				break;
			}

			sourceVertex = minVertex;

			for (Road rNode : roads) {
				if (rNode.contains(sourceVertex)) {
					if (!rNode.getDestination().equals(sourceVertex)
							&& dijkstraShortestPath.contains(rNode.getDestination())) {
						if (weight1.get(sourceVertex) + rNode.getWeight() < weight1.get(rNode.getDestination())) {
							townMap.put(rNode.getDestination(), sourceVertex);
							weight1.put(rNode.getDestination(), rNode.getWeight() + weight1.get(sourceVertex));
						}
					}
					if (!rNode.getSource().equals(sourceVertex) && dijkstraShortestPath.contains(rNode.getSource())) {
						if (weight1.get(sourceVertex) + rNode.getWeight() < weight1.get(rNode.getSource())) {
							townMap.put(rNode.getSource(), sourceVertex);
							weight1.put(rNode.getSource(), rNode.getWeight() + weight1.get(sourceVertex));
						}
					}
				}
			}

			dijkstraShortestPath.remove(sourceVertex);
		}
	}
}
