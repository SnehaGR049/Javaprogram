package propertiesofoops;

public class Encapsulation {
	private String name;
	private int id;
	private String getName;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getGetName() {
		return getName();
	}
	public void setGetName(String getName) {
		this.getName = getName;
	}

}
