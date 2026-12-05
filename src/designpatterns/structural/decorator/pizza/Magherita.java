package designpatterns.structural.decorator.pizza;

public class Magherita implements Pizza{
		private Pizza pizza;
		
		public Magherita(Pizza pizza) {
			this.pizza = pizza;
		}
		
		@Override
		public int getPrice() {
			return pizza.getPrice() + 25;
		}

		@Override
		public String getFlavour() {
			return pizza.getFlavour() + " " + "magherita";
		}
		
		
}
