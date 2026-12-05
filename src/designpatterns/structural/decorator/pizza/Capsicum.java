package designpatterns.structural.decorator.pizza;

public class Capsicum implements Pizza{
	private Pizza pizza;
	
	public Capsicum(Pizza pizza) {
		this.pizza = pizza;
	}

	@Override
	public int getPrice() {
		return pizza.getPrice() + 20;
	}

	@Override
	public String getFlavour() {
		return pizza.getFlavour() + " " + "capsicum";
	}
	
}
