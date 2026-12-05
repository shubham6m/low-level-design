package designpatterns.structural.decorator.pizza;

public class NormalBase implements Pizza{
	private Pizza pizza;
	
	public NormalBase(Pizza pizza) throws Exception {
		if(pizza.getFlavour().contains("magherita") || pizza.getFlavour().contains("onion") || pizza.getFlavour().contains("capsicum")) {
			throw new Exception("Sandwich pizza is not allowed");
	}
		this.pizza = pizza;
	}
	
	public NormalBase() {}

	@Override
	public int getPrice() {
		if(pizza != null) {
			return pizza.getPrice() + 10;
		}
		return 10;
	}

	@Override
	public String getFlavour() {
		if(pizza != null) {
			return pizza.getFlavour() +" " +  "wheat flour";
		}
		return "wheat flour";
	}

}
