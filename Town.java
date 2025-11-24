import java.util.Objects;

public class Town implements Comparable<Town> {

	private String name;

	// constructor
	public Town(String n) {
		this.name = n;
	}

	// copy constructor
	public Town(Town templateTown) {
		this.name = templateTown.getName();// string copy
	}

	@Override
	public int hashCode() {
		return name.hashCode();
	}

	@Override
	public String toString() {
		return this.getName();
	}

	@Override
	public boolean equals(Object obj) {

		Town other = (Town) obj;
		return this.name.equals(other.name);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public int compareTo(Town o) {
		return name.compareTo(name);// cuz its string we can do that
	}
}
