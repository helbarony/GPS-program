import java.util.Objects;

public class Road implements Comparable<Road> {
	private Town source= null;
	private Town destination=null;

	private String name="";
	private int weight =0;

	// CONSRTUCTOR//edge
	public Road(Town source, Town destination, int degrees, String name) {
		this.destination = destination;
		this.weight = degrees;
		this.name = name;
		this.source = source;

	}

	// CONSTRUCTOR
	public Road(Town source, Town destination, String name) {
		this.weight = 1;
		this.source = source;
		this.destination = destination;
		this.name = name;

	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	@Override
	public int compareTo(Road o) {

		return this.name.compareTo(o.getName());
	}

	public Town getSource() {
		return this.source;
	}

	public void setSource(Town source) {
		this.source = source;
	}

	public Town getDestination() {
		return destination;
	}

	public void setDestination(Town destination) {
		this.destination = destination;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean contains(Town town) {
		
		return (this.source.equals(town) || this.destination.equals(town));

	}

	@Override
	public String toString() {
		return source + " to " + destination + " via " + getName();
				
	}

	public boolean equals(Object o) {
		Road r= (Road)o;

		return ((source.equals(r.getSource())) && (destination.equals(r.getDestination())))
				|| ((source.equals(r.getDestination())) && (destination.equals(r.getSource())));

	}
}
