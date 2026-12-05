package designpatterns.structural.decorator.pizza;

public class ThinBase implements Pizza{
	private Pizza pizza;
	
	// base over base is allowed
	public ThinBase(Pizza pizza) throws Exception {
		if(pizza.getFlavour().contains("magherita") || pizza.getFlavour().contains("onion") || pizza.getFlavour().contains("capsicum")) {
				throw new Exception("Sandwich pizza is not allowed");
		}
		this.pizza = pizza;
	}
	
	//single base 
	public ThinBase() {}
	
	@Override
	public int getPrice() {
		if(pizza != null) {
			return pizza.getPrice() + 5;
		}
		return 5;
	}

	@Override
	public String getFlavour() {
		if(pizza != null) {
			return pizza.getFlavour() + " " + "Fine flour";
		}
		return "Fine Flour";
	}
}
		
