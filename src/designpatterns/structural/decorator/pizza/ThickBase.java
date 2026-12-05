package designpatterns.structural.decorator.pizza;

public class ThickBase implements Pizza{
	private Pizza pizza;
	
	public ThickBase(Pizza pizza) throws Exception {
		if(pizza.getFlavour().contains("magherita") || pizza.getFlavour().contains("onion") || pizza.getFlavour().contains("capsicum")) {
			throw new Exception("Sandwich pizza is not allowed");
	}
		this.pizza = pizza;
	}
	
	public ThickBase() {}
	
	@Override
	public int getPrice() {
		if(pizza !=null) {
			return pizza.getPrice() + 15;
		}
		return 15;
	}

	@Override
	public String getFlavour() {
		if(pizza !=null) {
			return pizza.getFlavour() + " " + "corn flour";
		}
		return "Corn flour";
	}

}
