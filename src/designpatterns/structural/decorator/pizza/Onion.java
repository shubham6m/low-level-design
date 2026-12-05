package designpatterns.structural.decorator.pizza;

public class Onion implements Pizza{
		private Pizza pizza;
		
		public Onion(Pizza pizza) {
			this.pizza = pizza;
		}

		@Override
		public int getPrice() {
			return pizza.getPrice() + 30;
		}

		@Override
		public String getFlavour() {
			return pizza.getFlavour() + " " + "onion";
		}
		
		
}
