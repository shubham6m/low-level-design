package designpatterns.prototype;

public class Bird implements Cloneable<Bird>{
	private String name;
	private String color;
	private int weight;
	
	// when create object first time
	public Bird() {}
	
	// to implement the prototype we used constructor
	public Bird(Bird old) {
		this.name = old.name;
		this.color = old.color;
		this.weight = old.weight;
	}
	
	@Override
	public Bird clone() {
		return new Bird(this);
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}
}
